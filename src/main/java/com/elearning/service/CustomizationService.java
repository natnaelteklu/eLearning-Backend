
package com.elearning.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.dao.CustomizationDao;
import com.elearning.entity.Settings;


@Service
public class CustomizationService {
	
	 @Autowired
	    private CustomizationDao customizationDao;
	public List<Settings> getSettings() {
	
		return customizationDao.findAll();
	}
	
    public Settings getSettingById(Long settingId) {
		return customizationDao.getById(settingId);
	}

	public void saveSettings(Settings checkCourse) {
		customizationDao.save(checkCourse);
		
		
	}

	public void updatePageTitle(Settings checkTitle,Settings settingData) {
		checkTitle.setPageTitle(settingData.getPageTitle());
		checkTitle.setLastModified(settingData.getLastModified());
		customizationDao.save(checkTitle);
		
	}
	public void updateSocialLinks(Settings checkTitle,String pageData,String lastModified) {
		checkTitle.setSocialLinks(pageData);
		checkTitle.setLastModified(lastModified);
		customizationDao.save(checkTitle);
		
	}
	public Settings getBySettingId(Long settingId) {
		return customizationDao.getById(settingId);
	}

	public Settings updateSliderImage(Settings settingCheck) {
		
		return customizationDao.save(settingCheck);
		
	}
	public Settings updateLogoImage(Settings settingCheck) {
		
		return customizationDao.save(settingCheck);
		
	}

	public void updateContactUsAddress(Settings checkAddress, Settings settingData) {
		
		checkAddress.setAddress(settingData.getAddress());
		checkAddress.setEmail(settingData.getEmail());
		checkAddress.setPhone(settingData.getPhone());
		customizationDao.save(checkAddress);
	}
	

}
