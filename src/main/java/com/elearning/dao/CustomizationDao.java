package com.elearning.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.elearning.entity.Settings;
public interface CustomizationDao extends JpaRepository<Settings, Long> {

	Settings getById(Long settingId);

	


     
}
