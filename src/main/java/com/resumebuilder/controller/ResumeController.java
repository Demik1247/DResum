package com.resumebuilder.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.resumebuilder.dto.ResumeForm;
import com.resumebuilder.entity.Resume;
import com.resumebuilder.entity.User;
import com.resumebuilder.service.ResumeService;
import com.resumebuilder.service.UserService;

import jakarta.validation.Valid;

@Controller
public class ResumeController {

	private final UserService userService;
	private final ResumeService resumeService;

	public ResumeController(UserService userService, ResumeService resumeService) {
		this.userService = userService;
		this.resumeService = resumeService;
	}

	@GetMapping("/dashboard")
	public String dashboard(@AuthenticationPrincipal OidcUser principal, Model model) {
		User user = userService.getCurrentUser(principal);
		model.addAttribute("resumes", resumeService.findAll(user));
		return "dashboard";
	}

	@GetMapping("/resumes/new")
	public String newResume(@AuthenticationPrincipal OidcUser principal, Model model) {
		ResumeForm form = new ResumeForm();
		form.setTitle("My Resume");
		form.setFullName(principal.getFullName());
		form.setEmail(principal.getEmail());
		model.addAttribute("form", form);
		return "resume-form";
	}

	@PostMapping("/resumes")
	public String create(@AuthenticationPrincipal OidcUser principal, @Valid @ModelAttribute("form") ResumeForm form,
			BindingResult result, RedirectAttributes ra) {
		if (result.hasErrors()) {
			return "resume-form";
		}
		User user = userService.getCurrentUser(principal);
		Resume resume = resumeService.create(user, form);
		ra.addFlashAttribute("success", "Resume created. Now add your education, experience and skills.");
		return "redirect:/resumes/" + resume.getId() + "/edit";
	}

	@GetMapping("/resumes/{id}/edit")
	public String edit(@AuthenticationPrincipal OidcUser principal, @PathVariable Long id, Model model) {
		Resume resume = resumeService.getOwned(id, userService.getCurrentUser(principal));
		if (!model.containsAttribute("form")) {
			model.addAttribute("form", ResumeForm.from(resume));
		}
		model.addAttribute("resume", resume);
		return "resume-edit";
	}

	@PostMapping("/resumes/{id}")
	public String update(@AuthenticationPrincipal OidcUser principal, @PathVariable Long id,
			@Valid @ModelAttribute("form") ResumeForm form, BindingResult result, Model model,
			RedirectAttributes ra) {
		User user = userService.getCurrentUser(principal);
		if (result.hasErrors()) {
			model.addAttribute("resume", resumeService.getOwned(id, user));
			return "resume-edit";
		}
		resumeService.update(id, user, form);
		ra.addFlashAttribute("success", "Details saved.");
		return "redirect:/resumes/" + id + "/edit";
	}

	@PostMapping("/resumes/{id}/delete")
	public String delete(@AuthenticationPrincipal OidcUser principal, @PathVariable Long id, RedirectAttributes ra) {
		resumeService.delete(id, userService.getCurrentUser(principal));
		ra.addFlashAttribute("success", "Resume deleted.");
		return "redirect:/dashboard";
	}

	@GetMapping("/resumes/{id}/preview")
	public String preview(@AuthenticationPrincipal OidcUser principal, @PathVariable Long id,
			@RequestParam(required = false) String template, @RequestParam(defaultValue = "false") boolean print,
			Model model) {
		Resume resume = resumeService.getOwned(id, userService.getCurrentUser(principal));
		String tpl = (template != null && template.matches("CLASSIC|MODERN")) ? template : resume.getTemplate();
		model.addAttribute("resume", resume);
		model.addAttribute("tpl", tpl);
		model.addAttribute("autoPrint", print);
		return "resume-preview";
	}
}
