package com.elearning.test;

import org.jasypt.util.text.AES256TextEncryptor;

public class TestCertificate {
    public static void main(String[] args) {
        String encryptedPassword = "ENC(KI0iri5QdROgITpRsG7Kx2A2lOhv+CIq+Fuq/jCPx8QjKtpoQSX+jmNrHfrH+a5J)";
        
        // remove ENC(...) wrapper
        if (encryptedPassword.startsWith("ENC(") && encryptedPassword.endsWith(")")) {
            encryptedPassword = encryptedPassword.substring(4, encryptedPassword.length() - 1);
        }

        AES256TextEncryptor textEncryptor = new AES256TextEncryptor();
        textEncryptor.setPassword("ELEARNINGkey"); // your secret key

        String decrypted = textEncryptor.decrypt(encryptedPassword);
        System.out.println("Decrypted password: " + decrypted);
    }
}
