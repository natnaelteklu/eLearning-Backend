package com.elearning.model;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

import org.springframework.core.io.ClassPathResource;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

/**
 * RestTemplate configured per-instance (no JVM-global SSL bypass) enforcing TLS 1.2 and TLS 1.3 only,
 * validating certificates against the JVM truststore and the internal server certificate (tomcat.crt).
 */
public class CustomRestTemplate extends RestTemplate {

    private static final String[] ALLOWED_TLS_PROTOCOLS = { "TLSv1.3", "TLSv1.2" };

    public CustomRestTemplate() throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext sslContext = SSLContext.getInstance("TLSv1.3");
        sslContext.init(null, new TrustManager[] { buildCompositeTrustManager() }, null);
        SSLSocketFactory tlsRestrictedFactory = new TlsRestrictedSSLSocketFactory(sslContext.getSocketFactory());

        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory() {
            @Override
            protected void prepareConnection(HttpURLConnection connection, String httpMethod) throws IOException {
                super.prepareConnection(connection, httpMethod);
                if (connection instanceof HttpsURLConnection httpsConnection) {
                    httpsConnection.setSSLSocketFactory(tlsRestrictedFactory);
                }
            }
        };
        setRequestFactory(factory);
    }

    private static X509TrustManager buildCompositeTrustManager() {
        List<X509TrustManager> managers = new ArrayList<>();
        try {
            TrustManagerFactory defaultTmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            defaultTmf.init((KeyStore) null);
            addX509Managers(defaultTmf, managers);

            ClassPathResource certResource = new ClassPathResource("tomcat.crt");
            if (certResource.exists()) {
                KeyStore customKeyStore = KeyStore.getInstance(KeyStore.getDefaultType());
                customKeyStore.load(null, null);
                try (InputStream is = certResource.getInputStream()) {
                    Certificate cert = CertificateFactory.getInstance("X.509").generateCertificate(is);
                    customKeyStore.setCertificateEntry("tomcat", cert);
                }
                TrustManagerFactory customTmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                customTmf.init(customKeyStore);
                addX509Managers(customTmf, managers);
            }
        } catch (Exception e) {
            throw new IllegalStateException("Failed to initialize TLS trust managers", e);
        }

        return new X509TrustManager() {
            @Override
            public void checkClientTrusted(X509Certificate[] chain, String authType) throws CertificateException {
                for (X509TrustManager tm : managers) {
                    try {
                        tm.checkClientTrusted(chain, authType);
                        return;
                    } catch (CertificateException ignored) {
                    }
                }
                throw new CertificateException("Client certificate not trusted by configured truststores");
            }

            @Override
            public void checkServerTrusted(X509Certificate[] chain, String authType) throws CertificateException {
                for (X509TrustManager tm : managers) {
                    try {
                        tm.checkServerTrusted(chain, authType);
                        return;
                    } catch (CertificateException ignored) {
                    }
                }
                throw new CertificateException("Server certificate not trusted by configured truststores");
            }

            @Override
            public X509Certificate[] getAcceptedIssuers() {
                List<X509Certificate> issuers = new ArrayList<>();
                for (X509TrustManager tm : managers) {
                    issuers.addAll(Arrays.asList(tm.getAcceptedIssuers()));
                }
                return issuers.toArray(new X509Certificate[0]);
            }
        };
    }

    private static void addX509Managers(TrustManagerFactory tmf, List<X509TrustManager> target) {
        for (TrustManager tm : tmf.getTrustManagers()) {
            if (tm instanceof X509TrustManager x509) {
                target.add(x509);
            }
        }
    }

    private static final class TlsRestrictedSSLSocketFactory extends SSLSocketFactory {
        private final SSLSocketFactory delegate;

        private TlsRestrictedSSLSocketFactory(SSLSocketFactory delegate) {
            this.delegate = delegate;
        }

        @Override
        public String[] getDefaultCipherSuites() {
            return delegate.getDefaultCipherSuites();
        }

        @Override
        public String[] getSupportedCipherSuites() {
            return delegate.getSupportedCipherSuites();
        }

        @Override
        public Socket createSocket() throws IOException {
            return restrictProtocols(delegate.createSocket());
        }

        @Override
        public Socket createSocket(Socket s, String host, int port, boolean autoClose) throws IOException {
            return restrictProtocols(delegate.createSocket(s, host, port, autoClose));
        }

        @Override
        public Socket createSocket(String host, int port) throws IOException {
            return restrictProtocols(delegate.createSocket(host, port));
        }

        @Override
        public Socket createSocket(String host, int port, InetAddress localHost, int localPort) throws IOException {
            return restrictProtocols(delegate.createSocket(host, port, localHost, localPort));
        }

        @Override
        public Socket createSocket(InetAddress host, int port) throws IOException {
            return restrictProtocols(delegate.createSocket(host, port));
        }

        @Override
        public Socket createSocket(InetAddress address, int port, InetAddress localAddress, int localPort)
                throws IOException {
            return restrictProtocols(delegate.createSocket(address, port, localAddress, localPort));
        }

        private Socket restrictProtocols(Socket socket) {
            if (socket instanceof SSLSocket sslSocket) {
                List<String> supported = Arrays.asList(sslSocket.getSupportedProtocols());
                String[] enabled = Arrays.stream(ALLOWED_TLS_PROTOCOLS)
                        .filter(supported::contains)
                        .toArray(String[]::new);
                if (enabled.length > 0) {
                    sslSocket.setEnabledProtocols(enabled);
                }
            }
            return socket;
        }
    }
}
