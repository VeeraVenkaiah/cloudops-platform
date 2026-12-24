
package com.cloudops.platform.repository;

import com.cloudops.platform.model.Contact;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class ContactRepositoryTest {

    @Autowired
    private ContactRepository contactRepository;

    @Test
    void shouldSaveAndRetrieveContact() {

        Contact contact = new Contact();

        contact.setName("Veera");
        contact.setEmail("veera@gmail.com");
        contact.setMessage("Testing contact repository successfully");

        Contact savedContact = contactRepository.save(contact);

        assertNotNull(savedContact.getId());

        Contact retrievedContact =
                contactRepository.findById(savedContact.getId())
                        .orElseThrow();

        assertEquals("Veera", retrievedContact.getName());
        assertEquals("veera@gmail.com", retrievedContact.getEmail());
    }

    @Test
    void shouldFindAllContacts() {

        Contact contact = new Contact();

        contact.setName("Veera");
        contact.setEmail("test@gmail.com");
        contact.setMessage("Testing database retrieval successfully");

        contactRepository.save(contact);

        assertEquals(1, contactRepository.findAll().size());
    }
}

