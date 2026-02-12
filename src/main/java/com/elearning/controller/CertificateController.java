package com.elearning.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.elearning.entity.Certificate;
import com.elearning.model.CertificateModel;
import com.elearning.service.CertificateService;

@RestController
@CrossOrigin()
public class CertificateController {

	@Autowired
	private CertificateService certificateService;

	// Certificate Controller
	@GetMapping("/getCertificateByUserName/{userName}")
	public List<CertificateModel> getCertificateByUserName(@PathVariable("userName") String userName) {
		return certificateService.getCertificateByUserName(userName);
	}

	@GetMapping("/getCertificate")
	public List<CertificateModel> getCertificate() {
		return certificateService.getCertificate();
	}

	@GetMapping("/getCertificateBycertificateId/{certificateId}")
	public CertificateModel getCertificateBycertificateId(@PathVariable("certificateId") String certificateId) {
		return certificateService.getCertificateBycertificateId(certificateId);
	}

	@GetMapping("/getCertificateByDateRange/{date}")
	public List<CertificateModel> getCertificateByDateRange(@PathVariable("date") String date) {
		return certificateService.getByRange(date);
	}

	@GetMapping("/getCertificateByDate/{date}")
	public List<CertificateModel> getCertificateByDate(@PathVariable("date") String date) {
		return certificateService.getCertificateByDate(date);
	}

	@GetMapping("/getCertificateBetweenDate/{startDate}/{endDate}")
	public List<CertificateModel> getCertificateBetweenDate(@PathVariable(name = "startDate") String startDate,
			@PathVariable(name = "endDate") String endDate) {
		return certificateService.getCertificateBetweenDate(startDate, endDate);
	}

}
