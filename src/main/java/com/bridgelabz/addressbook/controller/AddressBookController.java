package com.bridgelabz.addressbook.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bridgelabz.addressbook.dto.ContactDTO;
import com.bridgelabz.addressbook.model.Contact;
import com.bridgelabz.addressbook.service.AddressBookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

	@Autowired
	private AddressBookService service;

	// Add Contact
	@PostMapping("/contacts")
	public ResponseEntity<Contact> addContact(@Valid @RequestBody ContactDTO dto) {
		Contact contact= service.addContact(dto);
		return ResponseEntity.status(201).body(contact);
	}

	// Get All contacts
	@GetMapping("/contacts")
	public ResponseEntity<List<Contact>> getAllContacts() {
		return  ResponseEntity.ok(service.getAllContact());
	}

	// Get Contact by id
	@GetMapping("/contacts/{id}")
	public ResponseEntity<Contact> getContactById(@PathVariable Integer id) {
		Contact contact= service.getContactById(id);
		
		if(contact==null) {
			return ResponseEntity.status(404).build();
		}
		return ResponseEntity.ok(contact);
	}

	// Update Contact
	@PutMapping("/contacts/{id}")
	public ResponseEntity<?> updateContact(@PathVariable Integer id, @RequestBody Contact contact) {
		Contact updated= service.updateContact(id, contact);
		
		if(updated!=null) {
			return ResponseEntity.ok(updated);
		}else {
			return ResponseEntity.status(404).body("Contact not found with id:" +id);
		}
	}

	// Delete Contact
	@DeleteMapping("/contacts/{id}")
	public ResponseEntity<String> deleteContact(@PathVariable Integer id) {
		boolean deleted=service.deleteContact(id);
		if(deleted) {
			return ResponseEntity.ok("Deleted Successfully");
		}else {
			return ResponseEntity.status(404).body("Contact not found with id: "+id);
		}
	}

}
