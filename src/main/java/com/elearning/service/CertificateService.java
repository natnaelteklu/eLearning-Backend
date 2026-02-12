package com.elearning.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.dao.CertificateDao;
import com.elearning.entity.Certificate;
import com.elearning.entity.Enrol;
import com.elearning.model.CertificateModel;
import com.elearning.model.EnrolModel;
@Service
public class CertificateService {
	@Autowired
	CertificateDao certificateDao;

	public Certificate getByCertificateId(String unqueId) {
		Certificate certificate = certificateDao.findBycertificateId(unqueId);
		return certificate;
	}

	public void addCertificate(Certificate certificate) {
		certificateDao.save(certificate);
		
	}
	public List<CertificateModel> getCertificateByUserName(String userName) {
		List<Certificate> certificates = certificateDao.getCertificateByuserName(userName);
		return certificates.stream().map(CertificateModel::new).toList();

	}
	
	public CertificateModel getCertificateBycertificateId(String certificateId) {
		Certificate certificate = certificateDao.getCertificateBycertificateId(certificateId);
		CertificateModel model = new CertificateModel(certificate);
		return model;
	}

	public List<CertificateModel> getCertificate() {
		List<Certificate> certificates  = certificateDao.findAll();
		return certificates.stream().map(CertificateModel::new).toList();
	}
	
	
	public List<CertificateModel> getByRange(String date) {
		String formattedDate = date.replace("-", "/");
		List<Certificate> certificates = certificateDao.getByRange(formattedDate);
		return certificates.stream().map(CertificateModel::new).toList();
	}

	public List<CertificateModel> getCertificateByDate(String date) {
		String formattedDate = date.replace("-", "/");
		List<Certificate> certificates = certificateDao.getByDateAdded(formattedDate);
		return certificates.stream().map(CertificateModel::new).toList();
	}
	
	public List<CertificateModel> getCertificateBetweenDate(String startDate, String endDate) {
		String formattedStartDate = startDate.replace("-", "/");
		String formattedEndDate = endDate.replace("-", "/");
		List<Certificate> certificates = certificateDao.getBetweenDateRange(formattedStartDate, formattedEndDate);
		return certificates.stream().map(CertificateModel::new).toList();
	}

	
	
}

