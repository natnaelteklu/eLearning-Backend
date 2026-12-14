package com.elearning.entity;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;

import org.hibernate.annotations.ColumnDefault;
import org.springframework.beans.BeanUtils;

import com.elearning.model.CourseModel;
import com.fasterxml.jackson.annotation.JsonIgnore;



/**
 * The persistent class for the COURSE database table.
 * 
 */
@Entity
@NamedQuery(name="Course.findAll", query="SELECT c FROM Course c")
public class Course implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name="COURSE_PROVIDER_OPTION")
	private String courseProviderOption;

	@Column(name="DATE_ADDED")
	private String dateAdded;

	@Lob
	private String description;

	@Column(name="END_DATE")
	private String endDate;

	@Column(name="IS_FREE_COURSE")
	private String isFreeCourse;

	@Column(name="LANGUAGE")
	private String language;
	
	@Column(name="GRADING_VISIBILITY")
	private String gradingVisibility;
	
	@Column(name="LAST_MODIFIED")
	private String lastModified;

	@Column(name="LEVELS")
	private String level;

	@Lob
	@Column(name="META_KEYWORDS")
	private String metaKeywords;

	@Lob
	private String outcomes;

	@Column(name="PRE_COURSE")
	private String preCourse;

	@Lob
	private String requirements;

	@Lob
	@Column(name="SHORT_DESCRIPTION")
	private String shortDescription;

	@Column(name="START_DATE")
	private String startDate;

	private String status;

	@Lob
	@Column(name="TARGET_GROUP")
	private String targetGroup;

	private String thumbnail;

	private String title;

	private String venue;

	@Column(name="VIDEO_URL")
	private String videoUrl;

	//bi-directional many-to-one association to Category
	@ManyToOne
	private CourseCategory category;

	//bi-directional many-to-one association to User
	@ManyToOne
	@JoinColumn(name="USER_ID")
	private User user;

	//bi-directional many-to-one association to Enrol
	@JsonIgnore
	@OneToMany(mappedBy="course",cascade = {CascadeType.REMOVE})
	private List<Enrol> enrols;

	//bi-directional many-to-one association to ExamResult
	@JsonIgnore
	@OneToMany(mappedBy="course",cascade = {CascadeType.REMOVE})
	private List<ExamResult> examResults;

	//bi-directional many-to-one association to FeedbackResponse
//	@JsonIgnore
//	@OneToMany(mappedBy="course",cascade = {CascadeType.REMOVE})
//	private List<FeedbackSurveyResponse> feedbackResponses;
	
//    @JsonIgnore
//	@OneToMany(mappedBy="course",cascade = {CascadeType.REMOVE})
//	private List<FeedbackResponse> feedbackResponse;

	//bi-directional many-to-one association to Lesson
	@JsonIgnore
	@OneToMany(mappedBy="course",cascade = {CascadeType.REMOVE})
	private List<Lesson> lessons;

	//bi-directional many-to-one association to Liveclass
	@JsonIgnore
	@OneToMany(mappedBy="course",cascade = {CascadeType.REMOVE})
	private List<LiveClass> liveclasses;

	//bi-directional many-to-one association to Section
	@JsonIgnore
	@OneToMany(mappedBy="course")
	private List<Section> sections;
	
	private long timelineInDays;

	public Course() {
		super();
	}	
	public Course(CourseModel courseModel) {
		BeanUtils.copyProperties(courseModel, this);
		CourseCategory category = new CourseCategory();
		category.setId(courseModel.getCategoryId());
		this.setCategory(category);
		User user = new User();
		user.setUserName(courseModel.getUserId());
		this.setUser(user);
	}
	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getCourseProviderOption() {
		return this.courseProviderOption;
	}

	public void setCourseProviderOption(String courseProviderOption) {
		this.courseProviderOption = courseProviderOption;
	}

	public String getDateAdded() {
		return this.dateAdded;
	}

	public void setDateAdded(String dateAdded) {
		this.dateAdded = dateAdded;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getEndDate() {
		return this.endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getIsFreeCourse() {
		return this.isFreeCourse;
	}

	public void setIsFreeCourse(String isFreeCourse) {
		this.isFreeCourse = isFreeCourse;
	}

	public String getLanguage() {
		return this.language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getLastModified() {
		return this.lastModified;
	}

	public void setLastModified(String lastModified) {
		this.lastModified = lastModified;
	}

	public String getLevel() {
		return this.level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	public String getMetaKeywords() {
		return this.metaKeywords;
	}

	public void setMetaKeywords(String metaKeywords) {
		this.metaKeywords = metaKeywords;
	}

	public String getOutcomes() {
		return this.outcomes;
	}

	public void setOutcomes(String outcomes) {
		this.outcomes = outcomes;
	}

	public String getPreCourse() {
		return this.preCourse;
	}

	public void setPreCourse(String preCourse) {
		this.preCourse = preCourse;
	}

	public String getRequirements() {
		return this.requirements;
	}

	public void setRequirements(String requirements) {
		this.requirements = requirements;
	}

	public String getShortDescription() {
		return this.shortDescription;
	}

	public void setShortDescription(String shortDescription) {
		this.shortDescription = shortDescription;
	}

	public String getStartDate() {
		return this.startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getTargetGroup() {
		return this.targetGroup;
	}

	public void setTargetGroup(String targetGroup) {
		this.targetGroup = targetGroup;
	}

	public String getThumbnail() {
		return this.thumbnail;
	}

	public void setThumbnail(String thumbnail) {
		this.thumbnail = thumbnail;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getVenue() {
		return this.venue;
	}

	public void setVenue(String venue) {
		this.venue = venue;
	}

	public String getVideoUrl() {
		return this.videoUrl;
	}

	public void setVideoUrl(String videoUrl) {
		this.videoUrl = videoUrl;
	}

	public CourseCategory getCategory() {
		return this.category;
	}

	public void setCategory(CourseCategory category) {
		this.category = category;
	}

	public User getUser() {
		return this.user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<Enrol> getEnrols() {
		return this.enrols;
	}

	public void setEnrols(List<Enrol> enrols) {
		this.enrols = enrols;
	}

	public Enrol addEnrol(Enrol enrol) {
		getEnrols().add(enrol);
		enrol.setCourse(this);

		return enrol;
	}

	public Enrol removeEnrol(Enrol enrol) {
		getEnrols().remove(enrol);
		enrol.setCourse(null);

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
		examResult.setCourse(this);

		return examResult;
	}

	public ExamResult removeExamResult(ExamResult examResult) {
		getExamResults().remove(examResult);
		examResult.setCourse(null);

		return examResult;
	}


	public List<Lesson> getLessons() {
		return this.lessons;
	}

	public void setLessons(List<Lesson> lessons) {
		this.lessons = lessons;
	}

	public Lesson addLesson(Lesson lesson) {
		getLessons().add(lesson);
		lesson.setCourse(this);

		return lesson;
	}

	public Lesson removeLesson(Lesson lesson) {
		getLessons().remove(lesson);
		lesson.setCourse(null);

		return lesson;
	}

	public List<LiveClass> getLiveclasses() {
		return this.liveclasses;
	}

	public void setLiveclasses(List<LiveClass> liveclasses) {
		this.liveclasses = liveclasses;
	}

	public LiveClass addLiveclass(LiveClass liveclass) {
		getLiveclasses().add(liveclass);
		liveclass.setCourse(this);

		return liveclass;
	}

	public LiveClass removeLiveclass(LiveClass liveclass) {
		getLiveclasses().remove(liveclass);
		liveclass.setCourse(null);

		return liveclass;
	}

	public List<Section> getSections() {
		return this.sections;
	}

	public void setSections(List<Section> sections) {
		this.sections = sections;
	}

	public Section addSection(Section section) {
		getSections().add(section);
		section.setCourse(this);

		return section;
	}

	public Section removeSection(Section section) {
		getSections().remove(section);
		section.setCourse(null);

		return section;
	}
	public long getTimelineInDays() {
		return timelineInDays;
	}
	public void setTimelineInDays(long timelineInDays) {
		this.timelineInDays = timelineInDays;
	}
	public String getGradingVisibility() {
		return gradingVisibility;
	}
	public void setGradingVisibility(String gradingVisibility) {
		this.gradingVisibility = gradingVisibility;
	}
	

}