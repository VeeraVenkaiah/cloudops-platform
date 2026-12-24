
package com.cloudops.platform.model;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContactTest {

    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void setup() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void cleanup() {
        factory.close();
    }

    @Test
    void shouldRejectEmptyName() {

        Contact contact = new Contact();
        contact.setName("");
        contact.setEmail("test@gmail.com");
        contact.setMessage("Hello, this is a test message");

        assertFalse(validator.validate(contact).isEmpty());
    }

    @Test
    void shouldRejectInvalidEmail() {

        Contact contact = new Contact();
        contact.setName("Veera");
        contact.setEmail("invalid-email");
        contact.setMessage("Hello, this is a test message");

        assertFalse(validator.validate(contact).isEmpty());
    }

    @Test
    void shouldRejectShortMessage() {

        Contact contact = new Contact();
        contact.setName("Veera");
        contact.setEmail("test@gmail.com");
        contact.setMessage("Hi");

        assertFalse(validator.validate(contact).isEmpty());
    }

    @Test
    void shouldAcceptValidContact() {

        Contact contact = new Contact();
        contact.setName("Veera");
        contact.setEmail("test@gmail.com");
        contact.setMessage("Hello, this is a valid test message");

        assertTrue(validator.validate(contact).isEmpty());
    }
}

