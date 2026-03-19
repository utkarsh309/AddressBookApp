package com.bridgelabz.addressbook.repository;

import java.util.ArrayList;
//import java.util.Iterator;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.bridgelabz.addressbook.model.Contact;

@Repository
public class AddressBookRepository {

	private List<Contact> contactList=new ArrayList<>();
	
	//Save Contact
	public void save(Contact contact) {
		contactList.add(contact);
	}
	
	//Get All Contact
	public List<Contact> findAll(){
		return contactList;
	}
	
	//Find Contact by id
	public Contact findById(int id) {
		for(Contact contact:contactList) {
			if(contact.getId()==id) {
				return contact;
			}
		}
		return null;
	}
	
	//Delete Contact
	public void deleteById(int id) {
		
//		Iterator<Contact> itr=contactList.iterator();
//		while(itr.hasNext()) {
//			Contact contact=itr.next();
//			if(contact.getId()==id) {
//				itr.remove();
//			}
//		}
		contactList.removeIf(contact -> contact.getId() == id);
	}
	
}
