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
@Table(name = "skills")
public class Skill {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "resume_id", nullable = false)
	private Resume resume;

	@NotBlank
	@Size(max = 80)
	@Column(nullable = false, length = 80)
	private String name;

	@Size(max = 30)
	@Column(length = 30)
	private String level;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public Resume getResume() { return resume; }
	public void setResume(Resume resume) { this.resume = resume; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getLevel() { return level; }
	public void setLevel(String level) { this.level = level; }
}
