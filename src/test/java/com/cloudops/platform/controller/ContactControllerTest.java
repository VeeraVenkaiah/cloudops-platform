
package com.cloudops.platform.controller;

import com.cloudops.platform.model.Contact;
import com.cloudops.platform.repository.ContactRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ContactController.class)
class ContactControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ContactRepository contactRepository;

    @Test
    void shouldDisplayContactForm() throws Exception {

        mockMvc.perform(get("/contact"))
                .andExpect(status().isOk())
                .andExpect(view().name("contact"))
                .andExpect(model().attributeExists("contact"));
    }

    @Test
    void shouldSaveValidContact() throws Exception {

        mockMvc.perform(post("/contact")
                .param("name", "Veera")
                .param("email", "veera@gmail.com")
                .param("message", "Testing controller successfully"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/contact"))
                .andExpect(flash().attributeExists("successMessage"));

        verify(contactRepository, times(1)).save(any(Contact.class));
    }

    @Test
    void shouldRejectInvalidContact() throws Exception {

        mockMvc.perform(post("/contact")
                .param("name", "")
                .param("email", "invalid-email")
                .param("message", "Hi"))
                .andExpect(status().isOk())
                .andExpect(view().name("contact"))
                .andExpect(model().attributeHasFieldErrors(
                        "contact", "name", "email", "message"));

        verify(contactRepository, never()).save(any(Contact.class));
    }
}

