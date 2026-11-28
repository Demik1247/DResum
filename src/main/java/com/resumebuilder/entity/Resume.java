package com.resumebuilder.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.resumebuilder.util.TextUtils;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "resumes")
public class Resume {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	@Column(nullable = false, length = 100)
	private String title;

	@Column(nullable = false, length = 20)
	private String template = "CLASSIC";

	@Column(length = 100)
	private String fullName;
	@Column(length = 100)
	private String jobTitle;
	@Column(length = 150)
	private String email;
	@Column(length = 30)
	private String phone;
	@Column(length = 120)
	private String location;
	@Column(length = 200)
	private String website;
	@Column(length = 200)
	private String linkedin;
	@Column(length = 200)
	private String github;

	@Column(columnDefinition = "TEXT")
	private String summary;

	@Column(nullable = false, updatable = false)
	private LocalDateTime createdAt;
	@Column(nullable = false)
	private LocalDateTime updatedAt;

	@OneToMany(mappedBy = "resume", cascade = CascadeType.ALL, orphanRemoval = true)
	@OrderBy("id ASC")
	private List<Education> educations = new ArrayList<>();

	@OneToMany(mappedBy = "resume", cascade = CascadeType.ALL, orphanRemoval = true)
	@OrderBy("id ASC")
	private List<Experience> experiences = new ArrayList<>();

	@OneToMany(mappedBy = "resume", cascade = CascadeType.ALL, orphanRemoval = true)
	@OrderBy("id ASC")
	private List<Skill> skills = new ArrayList<>();

	@OneToMany(mappedBy = "resume", cascade = CascadeType.ALL, orphanRemoval = true)
	@OrderBy("id ASC")
	private List<Project> projects = new ArrayList<>();

	@PrePersist
	void onCreate() {
		createdAt = LocalDateTime.now();
		updatedAt = createdAt;
	}

	@PreUpdate
	void onUpdate() {
		updatedAt = LocalDateTime.now();
	}

	public void touch() {
		this.updatedAt = LocalDateTime.now();
	}

	public void addEducation(Education e) { e.setResume(this); educations.add(e); }
	public void addExperience(Experience e) { e.setResume(this); experiences.add(e); }
	public void addSkill(Skill s) { s.setResume(this); skills.add(s); }
	public void addProject(Project p) { p.setResume(this); projects.add(p); }

	/** Rough 0-100 "how complete is this resume" score used by the dashboard. */
	public int getCompleteness() {
		int score = 0;
		if (TextUtils.hasText(fullName)) score += 10;
		if (TextUtils.hasText(jobTitle)) score += 10;
		if (TextUtils.hasText(email)) score += 10;
		if (TextUtils.hasText(phone)) score += 5;
		if (TextUtils.hasText(summary)) score += 15;
		if (!educations.isEmpty()) score += 15;
		if (!experiences.isEmpty()) score += 20;
		if (!skills.isEmpty()) score += 10;
		if (!projects.isEmpty()) score += 5;
		return score;
	}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public User getUser() { return user; }
	public void setUser(User user) { this.user = user; }
	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public String getTemplate() { return template; }
	public void setTemplate(String template) { this.template = template; }
	public String getFullName() { return fullName; }
	public void setFullName(String fullName) { this.fullName = fullName; }
	public String getJobTitle() { return jobTitle; }
	public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public String getPhone() { return phone; }
	public void setPhone(String phone) { this.phone = phone; }
	public String getLocation() { return location; }
	public void setLocation(String location) { this.location = location; }
	public String getWebsite() { return website; }
	public void setWebsite(String website) { this.website = website; }
	public String getLinkedin() { return linkedin; }
	public void setLinkedin(String linkedin) { this.linkedin = linkedin; }
	public String getGithub() { return github; }
	public void setGithub(String github) { this.github = github; }
	public String getSummary() { return summary; }
	public void setSummary(String summary) { this.summary = summary; }
	public LocalDateTime getCreatedAt() { return createdAt; }
	public LocalDateTime getUpdatedAt() { return updatedAt; }
	public List<Education> getEducations() { return educations; }
	public List<Experience> getExperiences() { return experiences; }
	public List<Skill> getSkills() { return skills; }
	public List<Project> getProjects() { return projects; }
}
