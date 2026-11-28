package com.resumebuilder.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.resumebuilder.entity.Education;
import com.resumebuilder.entity.Experience;
import com.resumebuilder.entity.Project;
import com.resumebuilder.entity.Skill;
import com.resumebuilder.service.ResumeService;
import com.resumebuilder.service.UserService;

import jakarta.validation.Valid;

/** Add / remove handlers for the repeating resume sections. */
@Controller
public class ResumeSectionController {

	private final UserService userService;
	private final ResumeService resumeService;

	public ResumeSectionController(UserService userService, ResumeService resumeService) {
		this.userService = userService;
		this.resumeService = resumeService;
	}

	/** Never let a form post set the id or the parent resume of a section item. */
	@InitBinder({ "education", "experience", "skill", "project" })
	void initBinder(WebDataBinder binder) {
		binder.setDisallowedFields("id", "resume");
	}

	private String back(Long id, String anchor) {
		return "redirect:/resumes/" + id + "/edit#" + anchor;
	}

	private String invalid(RedirectAttributes ra, Long id, String anchor) {
		ra.addFlashAttribute("error", "Please fill in the required fields (and keep text within the limits).");
		return back(id, anchor);
	}

	// ---------- Education ----------
	@PostMapping("/resumes/{id}/education")
	public String addEducation(@AuthenticationPrincipal OidcUser p, @PathVariable Long id,
			@Valid @ModelAttribute("education") Education education, BindingResult br, RedirectAttributes ra) {
		if (br.hasErrors()) return invalid(ra, id, "education");
		resumeService.addEducation(id, userService.getCurrentUser(p), education);
		ra.addFlashAttribute("success", "Education added.");
		return back(id, "education");
	}

	@PostMapping("/resumes/{id}/education/{itemId}/delete")
	public String removeEducation(@AuthenticationPrincipal OidcUser p, @PathVariable Long id,
			@PathVariable Long itemId) {
		resumeService.removeEducation(id, userService.getCurrentUser(p), itemId);
		return back(id, "education");
	}

	// ---------- Experience ----------
	@PostMapping("/resumes/{id}/experience")
	public String addExperience(@AuthenticationPrincipal OidcUser p, @PathVariable Long id,
			@Valid @ModelAttribute("experience") Experience experience, BindingResult br, RedirectAttributes ra) {
		if (br.hasErrors()) return invalid(ra, id, "experience");
		resumeService.addExperience(id, userService.getCurrentUser(p), experience);
		ra.addFlashAttribute("success", "Experience added.");
		return back(id, "experience");
	}

	@PostMapping("/resumes/{id}/experience/{itemId}/delete")
	public String removeExperience(@AuthenticationPrincipal OidcUser p, @PathVariable Long id,
			@PathVariable Long itemId) {
		resumeService.removeExperience(id, userService.getCurrentUser(p), itemId);
		return back(id, "experience");
	}

	// ---------- Skills ----------
	@PostMapping("/resumes/{id}/skills")
	public String addSkill(@AuthenticationPrincipal OidcUser p, @PathVariable Long id,
			@Valid @ModelAttribute("skill") Skill skill, BindingResult br, RedirectAttributes ra) {
		if (br.hasErrors()) return invalid(ra, id, "skills");
		resumeService.addSkill(id, userService.getCurrentUser(p), skill);
		return back(id, "skills");
	}

	@PostMapping("/resumes/{id}/skills/{itemId}/delete")
	public String removeSkill(@AuthenticationPrincipal OidcUser p, @PathVariable Long id, @PathVariable Long itemId) {
		resumeService.removeSkill(id, userService.getCurrentUser(p), itemId);
		return back(id, "skills");
	}

	// ---------- Projects ----------
	@PostMapping("/resumes/{id}/projects")
	public String addProject(@AuthenticationPrincipal OidcUser p, @PathVariable Long id,
			@Valid @ModelAttribute("project") Project project, BindingResult br, RedirectAttributes ra) {
		if (br.hasErrors()) return invalid(ra, id, "projects");
		resumeService.addProject(id, userService.getCurrentUser(p), project);
		ra.addFlashAttribute("success", "Project added.");
		return back(id, "projects");
	}

	@PostMapping("/resumes/{id}/projects/{itemId}/delete")
	public String removeProject(@AuthenticationPrincipal OidcUser p, @PathVariable Long id,
			@PathVariable Long itemId) {
		resumeService.removeProject(id, userService.getCurrentUser(p), itemId);
		return back(id, "projects");
	}
}
