package com.example.springkadaiform.controller;

import org.springframework.core.Conventions;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.springkadaiform.form.ContactForm;

@Controller
public class ContactFormController {
	
	@GetMapping("/form")
	public String showView(Model model) {
		
		if(!model.containsAttribute("contactForm")) {
			model.addAttribute("contactForm", new ContactForm());
		}
		
		return "contactFormView";
	}
	
	@PostMapping("/form")
	public String formData(@Validated ContactForm form, BindingResult result, RedirectAttributes redirectAttributes) {
				
		if(result.hasErrors()) {
			redirectAttributes.addFlashAttribute(BindingResult.MODEL_KEY_PREFIX + Conventions.getVariableName(form), result);
			
			redirectAttributes.addFlashAttribute("contactForm", form);
			
			return "redirect:/form";
		}
		
		redirectAttributes.addFlashAttribute("contactForm", form);
		
		return "redirect:/confirm";
		
	}
	
	@GetMapping("/confirm")
	public String successView(Model model, ContactForm form) {
		model.addAttribute("name", form.getName());
		model.addAttribute("email", form.getEmail());
		model.addAttribute("message", form.getMessage());
		
		return "confirmView";
	}
}
