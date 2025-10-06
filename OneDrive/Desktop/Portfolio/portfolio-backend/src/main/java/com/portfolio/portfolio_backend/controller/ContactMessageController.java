package com.portfolio.portfolio_backend.controller;

import com.portfolio.portfolio_backend.model.ContactMessage;
import com.portfolio.portfolio_backend.service.ContactMessageService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")
public class ContactMessageController {

    private final ContactMessageService contactMessageService;

    public ContactMessageController(ContactMessageService contactMessageService) {
        this.contactMessageService = contactMessageService;
    }

    // Get all contact messages
    @GetMapping
    public List<ContactMessage> getAllMessages() {
        return contactMessageService.getAllMessages();
    }

    // Get a single contact message by ID
    @GetMapping("/{id}")
    public ContactMessage getMessageById(@PathVariable Long id) {
        return contactMessageService.getMessageById(id)
                .orElseThrow(() -> new RuntimeException("Message not found with id " + id));
    }

    // Create a new contact message
    @PostMapping
    public ContactMessage createMessage(@RequestBody ContactMessage message) {
        return contactMessageService.createMessage(message);
    }

    // Delete a contact message
    @DeleteMapping("/{id}")
    public String deleteMessage(@PathVariable Long id) {
        contactMessageService.deleteMessage(id);
        return "Contact message with id " + id + " deleted successfully!";
    }
}
