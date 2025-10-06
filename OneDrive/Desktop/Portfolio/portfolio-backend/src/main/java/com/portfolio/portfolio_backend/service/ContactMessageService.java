package com.portfolio.portfolio_backend.service;


import com.portfolio.portfolio_backend.model.ContactMessage;
import com.portfolio.portfolio_backend.repository.ContactRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContactMessageService
{
    private final ContactRepository contactRepository;

    public ContactMessageService(ContactRepository contactRepository)
    {
        this.contactRepository=contactRepository;
    }

    public List<ContactMessage> getAllMessages()
    {
        return contactRepository.findAll();
    }

    public Optional<ContactMessage> getMessageById(Long id) {
        return contactRepository.findById(id);
    }

    public ContactMessage createMessage(ContactMessage message) {
        return contactRepository.save(message);
    }

    public void deleteMessage(Long id) {
        contactRepository.deleteById(id);
    }
}
