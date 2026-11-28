package com.resumebuilder.dto;

import com.resumebuilder.entity.Resume;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ResumeForm {

	@NotBlank(message = "Give your resume a title")
	@Size(max = 100, message = "Max 100 characters")
	private String title;

	@Pattern(regexp = "CLASSIC|MODERN", message = "Invalid template")
	private String template = "CLASSIC";

	@NotBlank(message = "Full name is required")
	@Size(max = 100, message = "Max 100 characters")
	private String fullName;

	@Size(max = 100, message = "Max 100 characters")
	private String jobTitle;

	@Email(message = "Enter a valid email")
	@Size(max = 150, message = "Max 150 characters")
	private String email;

	@Size(max = 30, message = "Max 30 characters")
	private String phone;

	@Size(max = 120, message = "Max 120 characters")
	private String location;

	@Size(max = 200, message = "Max 200 characters")
	private String website;

	@Size(max = 200, message = "Max 200 characters")
	private String linkedin;

	@Size(max = 200, message = "Max 200 characters")
	private String github;

	@Size(max = 3000, message = "Max 3000 characters")
	private String summary;

	public static ResumeForm from(Resume r) {
		ResumeForm f = new ResumeForm();
		f.title = r.getTitle();
		f.template = r.getTemplate();
		f.fullName = r.getFullName();
		f.jobTitle = r.getJobTitle();
		f.email = r.getEmail();
		f.phone = r.getPhone();
		f.location = r.getLocation();
		f.website = r.getWebsite();
		f.linkedin = r.getLinkedin();
		f.github = r.getGithub();
		f.summary = r.getSummary();
		return f;
	}

	public void applyTo(Resume r) {
		r.setTitle(title.trim());
		r.setTemplate(template);
		r.setFullName(fullName.trim());
		r.setJobTitle(jobTitle);
		r.setEmail(email);
		r.setPhone(phone);
		r.setLocation(location);
		r.setWebsite(website);
		r.setLinkedin(linkedin);
		r.setGithub(github);
		r.setSummary(summary);
	}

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
}
