package com.resumebuilder.entity;

import com.resumebuilder.util.TextUtils;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "experiences")
public class Experience {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "resume_id", nullable = false)
	private Resume resume;

	@NotBlank
	@Size(max = 150)
	@Column(nullable = false, length = 150)
	private String company;

	@NotBlank
	@Size(max = 150)
	@Column(nullable = false, length = 150)
	private String position;

	@Size(max = 120)
	@Column(length = 120)
	private String location;

	@Size(max = 20)
	@Column(length = 20)
	private String startDate;

	@Size(max = 20)
	@Column(length = 20)
	private String endDate;

	private boolean currentlyWorking;

	@Size(max = 3000)
	@Column(columnDefinition = "TEXT")
	private String description;

	public String getPeriod() {
		return TextUtils.period(startDate, currentlyWorking ? "Present" : endDate);
	}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public Resume getResume() { return resume; }
	public void setResume(Resume resume) { this.resume = resume; }
	public String getCompany() { return company; }
	public void setCompany(String company) { this.company = company; }
	public String getPosition() { return position; }
	public void setPosition(String position) { this.position = position; }
	public String getLocation() { return location; }
	public void setLocation(String location) { this.location = location; }
	public String getStartDate() { return startDate; }
	public void setStartDate(String startDate) { this.startDate = startDate; }
	public String getEndDate() { return endDate; }
	public void setEndDate(String endDate) { this.endDate = endDate; }
	public boolean isCurrentlyWorking() { return currentlyWorking; }
	public void setCurrentlyWorking(boolean currentlyWorking) { this.currentlyWorking = currentlyWorking; }
	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }
}
