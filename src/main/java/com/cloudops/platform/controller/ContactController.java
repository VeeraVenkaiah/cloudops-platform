
package com.cloudops.platform.controller;

import com.cloudops.platform.model.Contact;
import com.cloudops.platform.repository.ContactRepository;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ContactController {

    private final ContactRepository contactRepository;

    public ContactController(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @GetMapping("/contact")
    public String showContactForm(Model model) {

        model.addAttribute("contact", new Contact());

        return "contact";
    }

    @PostMapping("/contact")
    public String submitContactForm(
            @Valid @ModelAttribute("contact") Contact contact,
            BindingResult result,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "contact";
        }

        contactRepository.save(contact);

        redirectAttributes.addFlashAttribute(
            "successMessage",
            "Thank you! Your message has been saved successfully."
        );

        return "redirect:/contact";
    }
}

