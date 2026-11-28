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
@Table(name = "educations")
public class Education {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "resume_id", nullable = false)
	private Resume resume;

	@NotBlank
	@Size(max = 200)
	@Column(nullable = false, length = 200)
	private String institution;

	@Size(max = 150)
	@Column(length = 150)
	private String degree;

	@Size(max = 150)
	@Column(length = 150)
	private String fieldOfStudy;

	@Size(max = 20)
	@Column(length = 20)
	private String startYear;

	@Size(max = 20)
	@Column(length = 20)
	private String endYear;

	@Size(max = 50)
	@Column(length = 50)
	private String grade;

	public String getPeriod() {
		return TextUtils.period(startYear, endYear);
	}

	public String getDegreeLine() {
		boolean d = TextUtils.hasText(degree);
		boolean f = TextUtils.hasText(fieldOfStudy);
		if (d && f) return degree + ", " + fieldOfStudy;
		if (d) return degree;
		if (f) return fieldOfStudy;
		return "";
	}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public Resume getResume() { return resume; }
	public void setResume(Resume resume) { this.resume = resume; }
	public String getInstitution() { return institution; }
	public void setInstitution(String institution) { this.institution = institution; }
	public String getDegree() { return degree; }
	public void setDegree(String degree) { this.degree = degree; }
	public String getFieldOfStudy() { return fieldOfStudy; }
	public void setFieldOfStudy(String fieldOfStudy) { this.fieldOfStudy = fieldOfStudy; }
	public String getStartYear() { return startYear; }
	public void setStartYear(String startYear) { this.startYear = startYear; }
	public String getEndYear() { return endYear; }
	public void setEndYear(String endYear) { this.endYear = endYear; }
	public String getGrade() { return grade; }
	public void setGrade(String grade) { this.grade = grade; }
}
