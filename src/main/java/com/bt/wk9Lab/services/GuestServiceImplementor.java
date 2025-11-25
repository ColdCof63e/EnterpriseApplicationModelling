package com.bt.wk9Lab.services;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bt.wk9Lab.models.Guest;
import com.bt.wk9Lab.repositories.GuestRepo;
import com.bt.wk9Lab.serviceInterface.GuestService;

@Service
public class GuestServiceImplementor implements GuestService {

	@Autowired
	private final GuestRepo guestRepo;

	public GuestServiceImplementor(GuestRepo guestRepo) {
		this.guestRepo = guestRepo;
	}

	@Override
	public void addGuest(Guest gst) {
		// TODO Auto-generated method stub
		guestRepo.save(gst);
		System.out.println("Guest Added successfully!");

	}

	@Override
	public void removeGuest(int id) {
		// TODO Auto-generated method stub
		if (guestRepo.existsById(id)) {
			guestRepo.deleteById(id);
			System.out.println("Guest ID: " + id + " removed successfully!");
		} else {
			System.out.println("Guest ID: " + id + " not found!");
		}
		
	}
	
	public void viewGuests() {
			List<Guest> allGuests = guestRepo.findAll();

			if (allGuests.isEmpty()) {
				System.out.println("No guests found in the database.");
			} else {
				// 3. Loop and print
				System.out.println("--- Guest List ---");
				for (Guest guest : allGuests) {
					System.out.println(guest.toString());
				}
				System.out.println("------------------");
			}
	}

}
