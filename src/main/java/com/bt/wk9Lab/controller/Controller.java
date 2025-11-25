package com.bt.wk9Lab.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bt.wk9Lab.models.Guest;
import com.bt.wk9Lab.models.Room;
import com.bt.wk9Lab.services.GuestServiceImplementor;
import com.bt.wk9Lab.services.ReceptionistServiceImplementor;
import com.bt.wk9Lab.services.RoomServiceImplementor;

@RestController
public class Controller {

	@Autowired
	ReceptionistServiceImplementor receptionService;

	@Autowired
	RoomServiceImplementor roomService;

	@Autowired
	GuestServiceImplementor guestService;

//	Receptionist APIs
	@PostMapping("/bookRoom")
	public void bookRoom(@RequestBody Room rm) {
		System.out.println(rm);
		receptionService.bookRoom(rm);
	}

//	Room APIs
	@GetMapping("/viewRoomDetails")
	public void viewRoomDetails() {
		roomService.viewDetails();
	}

//	Guest APIs
	@PostMapping("/addGuest")
	public void addGuest(@RequestBody Guest gst) {
		System.out.println(gst);
		guestService.addGuest(gst);
	}
	
	@GetMapping("/viewAllGuests")
	public void viewAllGuest() {
		guestService.viewGuests();
	}

	@DeleteMapping("/removeGuestByID/{id}")
	public void removeGuestID(@PathVariable int id) {
		guestService.removeGuest(id);
	}
}
