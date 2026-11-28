package com.resumebuilder.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.resumebuilder.dto.ResumeForm;
import com.resumebuilder.entity.Education;
import com.resumebuilder.entity.Experience;
import com.resumebuilder.entity.Project;
import com.resumebuilder.entity.Resume;
import com.resumebuilder.entity.Skill;
import com.resumebuilder.entity.User;
import com.resumebuilder.exception.ResourceNotFoundException;
import com.resumebuilder.repository.ResumeRepository;

@Service
@Transactional
public class ResumeService {

	private final ResumeRepository resumeRepository;

	public ResumeService(ResumeRepository resumeRepository) {
		this.resumeRepository = resumeRepository;
	}

	@Transactional(readOnly = true)
	public List<Resume> findAll(User user) {
		return resumeRepository.findByUserIdOrderByUpdatedAtDesc(user.getId());
	}

	/** Loads a resume and makes sure it belongs to the given user. */
	@Transactional(readOnly = true)
	public Resume getOwned(Long id, User user) {
		return resumeRepository.findById(id).filter(r -> r.getUser().getId().equals(user.getId()))
				.orElseThrow(() -> new ResourceNotFoundException("Resume not found"));
	}

	public Resume create(User user, ResumeForm form) {
		Resume resume = new Resume();
		resume.setUser(user);
		form.applyTo(resume);
		return resumeRepository.save(resume);
	}

	public void update(Long id, User user, ResumeForm form) {
		Resume resume = getOwned(id, user);
		form.applyTo(resume);
		resume.touch();
		resumeRepository.save(resume);
	}

	public void delete(Long id, User user) {
		resumeRepository.delete(getOwned(id, user));
	}

	// ---------- Education ----------
	public void addEducation(Long id, User user, Education e) {
		Resume r = getOwned(id, user);
		r.addEducation(e);
		r.touch();
	}

	public void removeEducation(Long id, User user, Long itemId) {
		Resume r = getOwned(id, user);
		r.getEducations().removeIf(x -> x.getId().equals(itemId));
		r.touch();
	}

	// ---------- Experience ----------
	public void addExperience(Long id, User user, Experience e) {
		Resume r = getOwned(id, user);
		r.addExperience(e);
		r.touch();
	}

	public void removeExperience(Long id, User user, Long itemId) {
		Resume r = getOwned(id, user);
		r.getExperiences().removeIf(x -> x.getId().equals(itemId));
		r.touch();
	}

	// ---------- Skills ----------
	public void addSkill(Long id, User user, Skill s) {
		Resume r = getOwned(id, user);
		r.addSkill(s);
		r.touch();
	}

	public void removeSkill(Long id, User user, Long itemId) {
		Resume r = getOwned(id, user);
		r.getSkills().removeIf(x -> x.getId().equals(itemId));
		r.touch();
	}

	// ---------- Projects ----------
	public void addProject(Long id, User user, Project p) {
		Resume r = getOwned(id, user);
		r.addProject(p);
		r.touch();
	}

	public void removeProject(Long id, User user, Long itemId) {
		Resume r = getOwned(id, user);
		r.getProjects().removeIf(x -> x.getId().equals(itemId));
		r.touch();
	}
}
