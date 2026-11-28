package com.resumebuilder.entity;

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
@Table(name = "projects")
public class Project {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "resume_id", nullable = false)
	private Resume resume;

	@NotBlank
	@Size(max = 150)
	@Column(nullable = false, length = 150)
	private String name;

	@Size(max = 300)
	@Column(length = 300)
	private String link;

	@Size(max = 300)
	@Column(length = 300)
	private String techStack;

	@Size(max = 3000)
	@Column(columnDefinition = "TEXT")
	private String description;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public Resume getResume() { return resume; }
	public void setResume(Resume resume) { this.resume = resume; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getLink() { return link; }
	public void setLink(String link) { this.link = link; }
	public String getTechStack() { return techStack; }
	public void setTechStack(String techStack) { this.techStack = techStack; }
	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }
}
