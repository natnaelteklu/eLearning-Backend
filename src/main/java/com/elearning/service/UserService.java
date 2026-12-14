package com.elearning.service;

import java.io.UnsupportedEncodingException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import jakarta.mail.MessagingException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.elearning.dao.RoleDao;
import com.elearning.dao.UserDao;
import com.elearning.entity.Notification;
import com.elearning.entity.Role;
import com.elearning.entity.User;
import com.elearning.model.CustomRestTemplate;
import com.elearning.model.SecurityUtils;
import com.elearning.model.SendEmailModel;
import com.elearning.model.UserModel;

import com.elearning.util.TokenGenerator;

@Service
public class UserService {

	@Autowired
	private UserDao userDao;

	@Autowired
	private RoleDao roleDao;

	@Autowired
	private MailService mailService;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public User registerNewUser(User userData) {
		Role role = roleDao.findById("USER").get();
		Set<Role> userRoles = new HashSet<>();
		userRoles.add(role);
		userData.setRole(userRoles);
		userData.setUserPassword(getEncodedPassword(userData.getUserPassword()));

		return userDao.save(userData);
	}

	public User addRoleForUser(String username, long type, String roleId) throws Exception {
		User userData = userDao.findByuserNameIgnoreCase(username);
		Role role = roleDao.findById(roleId).get();
		Set<Role> userRoles = userData.getRole();
		if (type == 1) {
			if (userData.getTrainerType() != null && !userData.getTrainerType().equalsIgnoreCase("Internal")) {
				throw new Exception("Extrnal user Can not be assigned additional role");
			}
			if (roleId.equalsIgnoreCase("TRAINER")) {
				userData.setTrainerType("Internal");
			}
			userRoles.add(role);
			userData.setRole(userRoles);
		}
		if (type == 2 && userData.getRole().size() > 1) {
			userRoles.remove(role);
			userData.setRole(userRoles);
		} else if (type == 2 && userData.getRole().size() == 1) {
			throw new Exception("User must have at least one role");
		}
		return userDao.save(userData);
	}

	public User saveForgotUser(User userData) {
		return userDao.save(userData);
	}

	public User getByusername(String username) {
		User user = userDao.findByuserNameIgnoreCase(username);
		return user;
	}

	public ResponseEntity<String> sendStudentEmail(String username) {
		User user = userDao.findByuserNameIgnoreCase(username);
		String password = TokenGenerator.make(6);
		try {
			user.setUserPassword(password);
			mailService.sendStudentEmail(user);
		} catch (UnsupportedEncodingException | MessagingException e) {
			e.printStackTrace();
		}
		user.setUserPassword(getEncodedPassword(password));
		userDao.save(user);

		return new ResponseEntity<>(HttpStatus.OK);
	}

	public User getByusernameAndEnabled(String username) {
		User user = userDao.findByUserNameAndUserStatus(username, 1);
		return user;
	}

	public String getEncodedPassword(String password) {
		return passwordEncoder.encode(password);
	}

	public List<User> getStudents(String userRole) {
		return userDao.findByuserRole(userRole);
	}

	public boolean verify(String code) {
		User user = userDao.findByVerifcationCodeIgnoreCase(code);

		if (user == null) {
			return false;
		} else {
			user.setVerifcationCode(null);
			user.setUserStatus(1);
			userDao.save(user);
			return true;
		}
	}

	public boolean verifyCode(String code, String userName, String password) {
		User user = userDao.findByUserNameIgnoreCaseAndVerifcationCodeIgnoreCase(userName, code);
		if (user == null) {
			return false;
		} else {
			user.setVerifcationCode(null);
			user.setUserStatus(1);
			user.setUserPassword(getEncodedPassword(password));
			userDao.save(user);
			return true;
		}

	}

	public Long countStudent() {
		return userDao.countByroleId("USER");
	}

	public List<User> getUsers() {
		return userDao.findAll();
	}

	public User getUserByPhoneAndUsername(String userName, String userPhone) {
		return userDao.getUserByPhoneAndUserName(userName, userPhone);
	}

	public void saveUser(User user) {
		userDao.save(user);
	}

	public void updateStudent(User user) {
		Role role = roleDao.findById("USER").get();
		Set<Role> userRoles = new HashSet<>();
		userRoles.add(role);
		user.setRole(userRoles);
		userDao.save(user);
	}

	public void updateTrainer(User user) {
		Role role = roleDao.findById("TRAINER").get();
		Set<Role> userRoles = new HashSet<>();
		userRoles.add(role);
		user.setRole(userRoles);
		userDao.save(user);
	}

	public User updateAccount(User user, String userName) {
		User existing = userDao.findByuserNameIgnoreCase(userName);
		existing.setUserSocialLinks(user.getUserSocialLinks());
		existing.setUserBiography(user.getUserBiography());
		existing.setLastModified(user.getLastModified());
		return userDao.save(existing);

	}

	public User updateImage(User userCheck) {

		return userDao.save(userCheck);

	}

	public User changePassword(String userName, User user) {
		User existing = userDao.findByuserNameIgnoreCase(userName);
		existing.setUserPassword(getEncodedPassword(user.getUserPassword()));
		return userDao.save(existing);
	}

	public Long getAdmins(String userRole) {
		return userDao.countByroleId(userRole);
	}

	public List<User> searchUsers(String userName) {
		return userDao.searchUsers(userName);
	}

	public List<User> getUsersToEnroll(Long courseId) {

		return userDao.findUsersByCourseIdNotAndRole(courseId);
	}

	public List<User> getUserByPreCourseId(Long courseId) {

		return userDao.getUserByPreCourseId(courseId);
	}

	public User addAdmin(User admin) throws UnsupportedEncodingException, MessagingException {
		Role role = roleDao.findById("ADMIN").get();
		Set<Role> userRoles = new HashSet<>();
		userRoles.add(role);
		admin.setRole(userRoles);
		mailService.sendEmail(admin);
		admin.setUserPassword(getEncodedPassword(admin.getUserPassword()));
		userDao.save(admin);
		return userDao.save(admin);
	}

	public ResponseEntity<String> saveListOfUsers(List<User> tempStudentList, List<Notification> notifications)
			throws UnsupportedEncodingException, MessagingException, InterruptedException {

		Role role = roleDao.findById("USER").get();

		Set<Role> userRoles = new HashSet<>();
		userRoles.add(role);

		System.out.println("I am on saveList On serverice excel");

		int threadPoolSize = 50;
		ExecutorService executor = Executors.newFixedThreadPool(threadPoolSize);
		List<Future<?>> futures = new ArrayList<>();
		try {
			for (int i = 0; i < tempStudentList.size(); i++) {
				final int index = i;
				Future<?> future = executor.submit(() -> {
					User usercheck = userDao
							.findByuserNameIgnoreCase(tempStudentList.get(index).getUserName().toLowerCase());
					if (usercheck == null) {
						UserModel userModel = null;
						int maxRetries = 5;
						int attempt = 0;

						while (attempt < maxRetries) {
							try {
								userModel = getEmployeeDetail(tempStudentList.get(index).getEmployeeId());
								break;
							} catch (Exception e) {
								attempt++;
								if (attempt == maxRetries) {
									Notification notify = new Notification();
									notify.setContent("Error connecting to HR database for employee ID '"
											+ tempStudentList.get(index).getEmployeeId() + "' after " + maxRetries
											+ " attempts at row " + (index + 2));
									notifications.add(notify);
								}
								try {
									Thread.sleep(1000);
								} catch (InterruptedException ignored) {
								}
							}
						}

						if (userModel != null && userModel.getEmail() == null) {
							Notification notify = new Notification();
							notify.setContent("ERP data not found for employee ID '"
									+ tempStudentList.get(index).getEmployeeId() + "' at row " + (index + 2));
							notifications.add(notify);
						}

						if (userModel != null && userModel.getEmail() != null
								&& !userModel.getEmail().equalsIgnoreCase(tempStudentList.get(index).getUserName())) {
							Notification notify = new Notification();
							notify.setContent("ERP data mismatch for email: " + tempStudentList.get(index).getUserName()
									+ "' and " + userModel.getEmail() + " at row " + (index + 2));
							notifications.add(notify);
						}

						if (userModel != null && userModel.getEmail() != null
								&& userModel.getEmail().equalsIgnoreCase(tempStudentList.get(index).getUserName())) {
							tempStudentList.get(index).copyModel(userModel);
							tempStudentList.get(index).setRole(userRoles);
							tempStudentList.get(index)
									.setUserName(tempStudentList.get(index).getUserName().toLowerCase());
							String managerEmail = tempStudentList.get(index).getManagerEmail();
							if (managerEmail != null) {
								tempStudentList.get(index).setManagerEmail(managerEmail.toLowerCase());
							}
						}

					}
//					} else {
//						throw new RuntimeException("Already Registered user exists: "
//								+ tempStudentList.get(index).getUserName() + "' at row " + (index + 2));
//					}
				});

				futures.add(future);
			}

			for (Future<?> future : futures) {
				try {
					future.get();
				} catch (ExecutionException e) {
					executor.shutdownNow();
					throw new RuntimeException("Processing failed: " + e.getCause().getMessage(), e.getCause());
				}
			}
		} finally {
			executor.shutdown();
			executor.awaitTermination(5, TimeUnit.MINUTES);
		}

		Executor saveExecutor = Executors.newFixedThreadPool(threadPoolSize);

		for (User user : tempStudentList) {
			saveExecutor.execute(() -> {
				try {
					mailService.sendStudentEmail(user);
					user.setUserPassword(getEncodedPassword(user.getUserPassword()));
					userDao.save(user);
				} catch (Exception e) {
				}
			});
		}
		int maxRetries = 5;
		int attempt = 0;
		String userName = SecurityUtils.getCurrentUsername();
		while (attempt < maxRetries) {
			try {
				mailService.sendRegistrationSummaryEmail(userName, notifications);
				break;
			} catch (Exception e) {
				attempt++;
			}
		}

		return new ResponseEntity<>(HttpStatus.OK);
	}

	public UserModel getEmployeeDetail(String employeeId) {
		final String uri = "https://propmgt102.hibretbank.com/erpUserDetails/getUserDetail/proxy/" + employeeId
				+ "/Employee_Master_info";

		CustomRestTemplate restTemplate;
		try {
			restTemplate = new CustomRestTemplate();
			UserModel result = restTemplate.getForObject(uri, UserModel.class);
			return result;
		} catch (KeyManagementException | NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return null;

	}

	public void saveERPUpdatedUsers(List<User> usersData) {
		userDao.saveAll(usersData);
	}

	public void submitEmail(List<SendEmailModel> emailList) throws MessagingException, UnsupportedEncodingException {
		mailService.submitEmail(emailList);
	}

	@Scheduled(cron = "0 0 4 * * *") // Executes at 04:00 (4:00 AM) every day
	public void executeAtFourAM() {
		List<User> usersData = getUsers();
		if (usersData != null) {
			for (int i = 0; i < usersData.size(); i++) {
				if (usersData.get(i).getEmployeeId() == null) {
					continue;
				}
				UserModel userModel = getEmployeeDetail(usersData.get(i).getEmployeeId());

				if (userModel.getEmail() == null) {
					continue;
				}
				if (userModel.getEmail() != null) {
					if (!userModel.getEmail().equalsIgnoreCase(usersData.get(i).getUserName())) {
						continue;
					}
					usersData.get(i).copyModel(userModel);
				}
			}

			saveERPUpdatedUsers(usersData);
		}
	}

}
