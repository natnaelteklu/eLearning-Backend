package com.elearning.entity;

import java.io.Serializable;
import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import com.elearning.model.UserModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;


/**
 * The persistent class for the USERS database table.
 * 
 */
@Entity
@Table(name="USERS")
@NamedQuery(name="User.findAll", query="SELECT u FROM User u")
public class User implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="USER_NAME")
	private String userName;

	@Column(name="EMPLOYEE_ID")
	private String employeeId;

	@Column(name="EMPLOYEEMENT_DATE")
	private String employeementDate;

	@Column(name="LAST_MODIFIED")
	private String lastModified;

	@Column(name="TRAINER_TYPE")
	private String trainerType;

	@Column(name="USER_ADRESS")
	private String userAdress;

	@Lob
	@Column(name="USER_BIOGRAPHY")
	private String userBiography;

	@Column(name="USER_BIRTHDATE")
	private String userBirthdate;

	@Column(name="USER_BRANCH")
	private String userBranch;

	@Column(name="USER_DISTRICT")
	private String userDistrict;

	@Column(name="USER_FIRST_NAME")
	private String userFirstName;

	@Column(name="USER_GENDER")
	private String userGender;

	@Column(name="USER_IMAGE")
	private String userImage;

	@Column(name="USER_LAST_NAME")
	private String userLastName;

	@Column(name="USER_MIDDLE_NAME")
	private String userMiddleName;

	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	@Column(name="USER_PASSWORD")
	private String userPassword;

	@Column(name="USER_PHONE")
	private String userPhone;

	@Column(name="USER_PROFESSION")
	private String userProfession;

	@Column(name="USER_SOCIAL_LINKS")
	private String userSocialLinks;

	@Column(name="USER_STATUS")
	private int userStatus;

	@Column(name="VERIFCATION_CODE")
	private String verifcationCode;
	
	@Column(name="MANAGER_EMAIL")
	private String managerEmail;

	//bi-directional many-to-one association to Course
	@JsonIgnore
	@OneToMany(mappedBy="user",cascade = {CascadeType.REMOVE})
	private List<Course> courses;

	//bi-directional many-to-one association to Enrol
	@JsonIgnore
	@OneToMany(mappedBy="user",cascade = {CascadeType.REMOVE})
	private List<Enrol> enrols;

	@JsonIgnore
	@OneToMany(mappedBy="user",cascade = {CascadeType.REMOVE})
	private List<Certificate> certificates;
	
	//bi-directional many-to-one association to ExamResult
	@JsonIgnore
	@OneToMany(mappedBy="user",cascade = {CascadeType.REMOVE})
	private List<ExamResult> examResults;

	//bi-directional many-to-one association to MessageGroup
	@JsonIgnore
	@OneToMany(mappedBy="user",cascade = {CascadeType.REMOVE})
	private List<MessageGroup> messageGroups;

	//bi-directional many-to-one association to UserChatgroup
	@JsonIgnore
	@OneToMany(mappedBy="user",cascade = {CascadeType.REMOVE})
	private List<UserChatgroup> userChatgroups;

	//bi-directional many-to-one association to UserLog
	@JsonIgnore
	@OneToMany(mappedBy="user",cascade = {CascadeType.REMOVE})
	private List<UserLog> userLogs;

	//bi-directional many-to-many association to Role
	@ManyToMany(cascade = { CascadeType.MERGE, CascadeType.PERSIST },fetch = FetchType.EAGER)
	@JoinTable(
		name="USER_ROLE"
		, joinColumns={
			@JoinColumn(name="USER_ID")
			}
		, inverseJoinColumns={
			@JoinColumn(name="ROLE_ID")
			}
		)
	private Set<Role> role;

	
	public User() {
	}

	public User(String userName) {
		this.userName = userName;
	}

	public String getUserName() {
		return this.userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmployeeId() {
		return this.employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeementDate() {
		return this.employeementDate;
	}

	public void setEmployeementDate(String employeementDate) {
		this.employeementDate = employeementDate;
	}

	public String getLastModified() {
		return this.lastModified;
	}

	public void setLastModified(String lastModified) {
		this.lastModified = lastModified;
	}

	public String getTrainerType() {
		return this.trainerType;
	}

	public void setTrainerType(String trainerType) {
		this.trainerType = trainerType;
	}

	public String getUserAdress() {
		return this.userAdress;
	}

	public void setUserAdress(String userAdress) {
		this.userAdress = userAdress;
	}

	public String getUserBiography() {
		return this.userBiography;
	}

	public void setUserBiography(String userBiography) {
		this.userBiography = userBiography;
	}

	public String getUserBirthdate() {
		return this.userBirthdate;
	}

	public void setUserBirthdate(String userBirthdate) {
		this.userBirthdate = userBirthdate;
	}

	public String getUserBranch() {
		return this.userBranch;
	}

	public void setUserBranch(String userBranch) {
		this.userBranch = userBranch;
	}

	public String getUserDistrict() {
		return this.userDistrict;
	}

	public void setUserDistrict(String userDistrict) {
		this.userDistrict = userDistrict;
	}

	public String getUserFirstName() {
		return this.userFirstName;
	}

	public void setUserFirstName(String userFirstName) {
		this.userFirstName = userFirstName;
	}

	public String getUserGender() {
		return this.userGender;
	}

	public void setUserGender(String userGender) {
		this.userGender = userGender;
	}

	public String getUserImage() {
		return this.userImage;
	}

	public void setUserImage(String userImage) {
		this.userImage = userImage;
	}

	public String getUserLastName() {
		return this.userLastName;
	}

	public void setUserLastName(String userLastName) {
		this.userLastName = userLastName;
	}

	public String getUserMiddleName() {
		return this.userMiddleName;
	}

	public void setUserMiddleName(String userMiddleName) {
		this.userMiddleName = userMiddleName;
	}

	public String getUserPassword() {
		return this.userPassword;
	}

	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}

	public String getUserPhone() {
		return this.userPhone;
	}

	public void setUserPhone(String userPhone) {
		this.userPhone = userPhone;
	}

	public String getUserProfession() {
		return this.userProfession;
	}

	public void setUserProfession(String userProfession) {
		this.userProfession = userProfession;
	}

	public String getUserSocialLinks() {
		return this.userSocialLinks;
	}

	public void setUserSocialLinks(String userSocialLinks) {
		this.userSocialLinks = userSocialLinks;
	}

	public int getUserStatus() {
		return this.userStatus;
	}

	public void setUserStatus(int userStatus) {
		this.userStatus = userStatus;
	}

	public String getVerifcationCode() {
		return this.verifcationCode;
	}

	public void setVerifcationCode(String verifcationCode) {
		this.verifcationCode = verifcationCode;
	}

	public List<Course> getCourses() {
		return this.courses;
	}

	public void setCourses(List<Course> courses) {
		this.courses = courses;
	}

	public Course addCours(Course cours) {
		getCourses().add(cours);
		cours.setUser(this);

		return cours;
	}

	public Course removeCours(Course cours) {
		getCourses().remove(cours);
		cours.setUser(null);

		return cours;
	}

	public int getEnrolCount() {
        return (enrols != null) ? enrols.size() : 0;
    }
	
	public int getCourseCount() {
        return (courses != null) ? courses.size() : 0;
    }
	
	public List<Enrol> getEnrols() {
		return this.enrols;
	}

	public void setEnrols(List<Enrol> enrols) {
		this.enrols = enrols;
	}

	public Enrol addEnrol(Enrol enrol) {
		getEnrols().add(enrol);
		enrol.setUser(this);

		return enrol;
	}

	public Enrol removeEnrol(Enrol enrol) {
		getEnrols().remove(enrol);
		enrol.setUser(null);

		return enrol;
	}

	public List<ExamResult> getExamResults() {
		return this.examResults;
	}

	public void setExamResults(List<ExamResult> examResults) {
		this.examResults = examResults;
	}

	public ExamResult addExamResult(ExamResult examResult) {
		getExamResults().add(examResult);
		examResult.setUser(this);

		return examResult;
	}

	public ExamResult removeExamResult(ExamResult examResult) {
		getExamResults().remove(examResult);
		examResult.setUser(null);

		return examResult;
	}

	public List<MessageGroup> getMessageGroups() {
		return this.messageGroups;
	}

	public void setMessageGroups(List<MessageGroup> messageGroups) {
		this.messageGroups = messageGroups;
	}

	public MessageGroup addMessageGroup(MessageGroup messageGroup) {
		getMessageGroups().add(messageGroup);
		messageGroup.setUser(this);

		return messageGroup;
	}

	public MessageGroup removeMessageGroup(MessageGroup messageGroup) {
		getMessageGroups().remove(messageGroup);
		messageGroup.setUser(null);

		return messageGroup;
	}

	public List<UserChatgroup> getUserChatgroups() {
		return this.userChatgroups;
	}

	public void setUserChatgroups(List<UserChatgroup> userChatgroups) {
		this.userChatgroups = userChatgroups;
	}

	public UserChatgroup addUserChatgroup(UserChatgroup userChatgroup) {
		getUserChatgroups().add(userChatgroup);
		userChatgroup.setUser(this);

		return userChatgroup;
	}

	public UserChatgroup removeUserChatgroup(UserChatgroup userChatgroup) {
		getUserChatgroups().remove(userChatgroup);
		userChatgroup.setUser(null);

		return userChatgroup;
	}

	public List<UserLog> getUserLogs() {
		return this.userLogs;
	}

	public void setUserLogs(List<UserLog> userLogs) {
		this.userLogs = userLogs;
	}

	public UserLog addUserLog(UserLog userLog) {
		getUserLogs().add(userLog);
		userLog.setUser(this);

		return userLog;
	}

	public UserLog removeUserLog(UserLog userLog) {
		getUserLogs().remove(userLog);
		userLog.setUser(null);

		return userLog;
	}

	public User copyModel(UserModel model) {
		if(model != null) {
    		this.setUserFirstName(model.getFname());
	    	this.setUserMiddleName(model.getMname());
	    	this.setUserLastName(model.getLname());
	    	this.setUserGender(model.getGender().toString());
	    	this.setEmployeeId(model.getEmployeeId());
	    	this.setUserProfession(model.getJobTitle());
	    	this.setUserBranch(model.getEntityCode()+" "+model.getEntityName());
	    	this.setUserDistrict(model.getDistrict());
	    	this.setUserAdress(model.getCity());
	    	this.setEmployeementDate(model.getHireDate());
	    	this.setUserBirthdate(model.getDateOfBirth());
	    	this.setUserPhone(model.getMobile());
	    	return this;
    	}
    	return null;
		
	}

	public Set<Role> getRole() {
		return role;
	}

	public void setRole(Set<Role> role) {
		this.role = role;
	}

	public String getManagerEmail() {
		return managerEmail;
	}

	public void setManagerEmail(String managerEmail) {
		this.managerEmail = managerEmail;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}