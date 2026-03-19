package com.bridgelabz.addressbook.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bridgelabz.addressbook.model.Contact;
import com.bridgelabz.addressbook.repository.AddressBookRepository;

@Service
public class AddressBookService {

	@Autowired
	private AddressBookRepository repository;
	
	//Add Contact
	public String addContact(Contact contact) {
		repository.save(contact);
		return "Contact Added successfully";
	}
	
	//Get All Contacts
	public List<Contact> getAllContact(){
		return repository.findAll();
	}
	
	//Get Contact By Id
	public Contact getContactById(int id) {
		return repository.findById(id);
	}
	
	//Update contact
	public String updateContact(int id,Contact updatedContact) {
		Contact existingContact=repository.findById(id);
		
		if(existingContact!=null) {
			existingContact.setName(updatedContact.getName());
			existingContact.setCity(updatedContact.getCity());
	        existingContact.setPhone(updatedContact.getPhone());
	        existingContact.setEmail(updatedContact.getEmail());
	        return "Contact updated successfully";
		}
		return "Contact not found";
	}
	
	//Delete Contact
	public String deleteContact(int id) {
		repository.deleteById(id);
		return "Contact deleted successfully";
	}
}
