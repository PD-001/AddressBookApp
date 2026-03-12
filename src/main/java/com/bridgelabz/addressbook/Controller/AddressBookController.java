package com.bridgelabz.addressbook.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bridgelabz.addressbook.DTO.ContactDTO;
import com.bridgelabz.addressbook.Entity.Contact;
import com.bridgelabz.addressbook.Service.AddressBookService;

@RestController
public class AddressBookController {

	@Autowired
	AddressBookService addressBookService;
	
	@PostMapping("/addcontact")
	public ResponseEntity<Contact> addContact(@RequestBody ContactDTO contactDTO) {
		Contact newContact= addressBookService.addContact(contactDTO);
		return new ResponseEntity<>(newContact, HttpStatus.CREATED);
	}
 
	@GetMapping("/getcontacts")
	public ResponseEntity<List<ContactDTO>> getAllContacts() {
		List<ContactDTO> contacts= addressBookService.getAllContacts();
		return new ResponseEntity<>(contacts, HttpStatus.OK);
	}
	
	@PostMapping("updatecontact/{firstName}/{lastName}")
	public ResponseEntity<ContactDTO> editContact(@PathVariable String firstName, @PathVariable String lastName, @RequestBody ContactDTO contactDTO){
		Contact updateCon= addressBookService.editContact(firstName, lastName, contactDTO);
		if (updateCon == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);			
		}
		return new ResponseEntity<>(contactDTO, HttpStatus.OK);
	}
	
}
