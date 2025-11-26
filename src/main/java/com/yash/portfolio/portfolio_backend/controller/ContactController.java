package com.yash.portfolio.portfolio_backend.controller;

import com.yash.portfolio.portfolio_backend.Contact;
import com.yash.portfolio.portfolio_backend.repository.ContactRepository;
import com.yash.portfolio.portfolio_backend.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")   // allows frontend (HTML/JS) to call this
public class ContactController {

    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private EmailService emailService;

    // POST /api/contact
    @PostMapping
    public Contact saveContact(@RequestBody Contact contact) {
        // Save to DB
        Contact saved = contactRepository.save(contact);

        // Send email notification
        emailService.sendContactEmail(
                contact.getName(),
                contact.getEmail(),
                contact.getMessage()
        );

        return saved;
    }
}