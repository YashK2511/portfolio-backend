package com.yash.portfolio.portfolio_backend.repository;

import com.yash.portfolio.portfolio_backend.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}