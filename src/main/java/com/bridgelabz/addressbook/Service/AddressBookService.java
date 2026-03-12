package com.bridgelabz.addressbook.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bridgelabz.addressbook.DTO.ContactDTO;
import com.bridgelabz.addressbook.Entity.Contact;

@Service
public class AddressBookService {
	
	List<Contact> contacts= new ArrayList<>();
	 
	public Contact addContact(ContactDTO contactDTO) {
		Contact newContact= new Contact(
				contactDTO.getFirstName(),
				contactDTO.getLastName(),
				contactDTO.getAddress(),
				contactDTO.getCity(),
				contactDTO.getState(),
				contactDTO.getZip(),
				contactDTO.getPhoneNumber(),
				contactDTO.getEmail()
		);
 
		newContact.setId(contacts.size()+1);
		contacts.add(newContact);
		return newContact;
	}
 
	public List<Contact> getAllContacts() {
		return contacts;
	}
	
}
