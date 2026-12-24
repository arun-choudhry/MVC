package com.cdac.controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.cdac.model.User;

@Controller
@RequestMapping("/Student")
public class StudentController {
	private boolean isStudent(HttpSession session) {
		User user = (User)session.getAttribute("loggedUser");
		return user != null && ("ROLE_STUDENT".equals(user.getRole()));
	}
	@GetMapping("/Dashboard")
	public String dashboard(HttpSession session, RedirectAttributes redirectAttributes) {
		if (isStudent(session)) {
			return "student/dashboard";
		}
		else {
			redirectAttributes.addFlashAttribute(
		            "error", "Please login first!"
		        );
		        return "redirect:/Login";
		}
	}
}
