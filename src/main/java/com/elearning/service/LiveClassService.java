package com.elearning.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.elearning.dao.LiveClassAttendanceDao;
import com.elearning.dao.LiveClassDao;
import com.elearning.dao.UserLogDao;
import com.elearning.entity.Attendance;
import com.elearning.entity.LiveClass;
import com.elearning.entity.User;
import com.elearning.entity.UserLog;
import com.elearning.model.AttendanceModel;
import com.elearning.model.LiveClassModel;

@Service
public class LiveClassService {

	@Autowired
	private LiveClassDao liveClassDao;
	@Autowired
	private UserLogDao userLogDao;
	@Autowired
	private LiveClassAttendanceDao attendanceDao;

	public LiveClass addLiveClass(LiveClass liveClass) {
		return liveClassDao.save(liveClass);
	}

	public List<LiveClassModel> getLiveClassByCourseId(long id) {
		List<LiveClass> classes = liveClassDao.findBycourseId(id);
		List<LiveClassModel> models = new ArrayList<>();
		for (LiveClass classe : classes) {
			LiveClassModel model = new LiveClassModel(classe);
			models.add(model);
		}
		return models;

	}

	public LiveClassModel getLiveClassById(Long id) {
		LiveClass clas = liveClassDao.findById(id).orElse(null);
		if (clas != null) {
			LiveClassModel model = new LiveClassModel(clas);
			return model;
		}
		return null;

	}

	public ResponseEntity<String> updateLiveClassById(LiveClassModel liveClass, Long id) {
		LiveClass existingLiveClass = liveClassDao.findByid(id).orElse(null);
		if (existingLiveClass != null) {
			existingLiveClass.setDateAdded(liveClass.getDateAdded());
			existingLiveClass.setLiveClassDate(liveClass.getLiveClassDate());
			existingLiveClass.setLiveClassNote(liveClass.getLiveClassNote());
			existingLiveClass.setLiveClassTitle(liveClass.getLiveClassTitle());
			existingLiveClass.setLiveClassTime(liveClass.getLiveClassTime());
			existingLiveClass.setMeetingId(liveClass.getMeetingId());
			existingLiveClass.setMettingPassword(liveClass.getMettingPassword());
			liveClassDao.save(existingLiveClass);
			return new ResponseEntity<>(HttpStatus.OK);

		}
		return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
	}

	public ResponseEntity<String> deleteLiveClassById(Long id, String userName) {
		liveClassDao.deleteById(id);

		String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aa").format(new java.util.Date());

		UserLog userLog = new UserLog();
		userLog.setAction("Deleted LiveClass With Id " + id);
		userLog.setDateTime(timeStamp);
		User user = new User();
		user.setUserName(userName);
		userLog.setUser(user);
		userLogDao.save(userLog);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	public ResponseEntity<String> deleteAttendanceById(Long id) {
		attendanceDao.deleteById(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	public void submitAttendance(List<Attendance> attendance) {
		attendanceDao.saveAll(attendance);

	}

	public LiveClass getByClassId(Long classId) {
		return liveClassDao.findById(classId).orElse(null);
	}

	public List<AttendanceModel> getAttendanceByClassId(Long id) {
		List<Attendance> attend = attendanceDao.findByclassId(id);
		List<AttendanceModel> models = new ArrayList<>();

		for (Attendance data : attend) {
			AttendanceModel model = new AttendanceModel(data);
			models.add(model);
		}
		return models;
	}

	public List<AttendanceModel> getAttendance() {
		List<Attendance> attend = attendanceDao.findAll();
		List<AttendanceModel> models = new ArrayList<>();

		for (Attendance data : attend) {
			AttendanceModel model = new AttendanceModel(data);
			models.add(model);
		}
		return models;
	}

	public List<LiveClassModel> getAllLiveClass() {
		List<LiveClass> classes = liveClassDao.findAll();
		List<LiveClassModel> models = new ArrayList<>();
		for (LiveClass classe : classes) {
			LiveClassModel model = new LiveClassModel(classe);
			models.add(model);
		}
		return models;

	}

	public List<AttendanceModel> attendanceListByUserName(String userName) {
		// TODO Auto-generated method stub
		List<Attendance> attend =  attendanceDao.findByuserId(userName);
		List<AttendanceModel> models = new ArrayList<>();
		for (Attendance data : attend) {
			AttendanceModel model = new AttendanceModel(data);
			models.add(model);
		}
		return models;
	}
}
