package com.yash.portfolio.portfolio_backend.controller;

import com.yash.portfolio.portfolio_backend.Contact;
import com.yash.portfolio.portfolio_backend.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")   // allows frontend (HTML/JS) to call this
public class ContactController {

    @Autowired
    private ContactRepository contactRepository;

    // POST /api/contact
    @PostMapping
    public Contact saveContact(@RequestBody Contact contact) {
        return contactRepository.save(contact);
    }
}