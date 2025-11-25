package com.bt.wk9Lab.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.bt.wk9Lab.models.Room;
import com.bt.wk9Lab.repositories.RoomRepo;
import com.bt.wk9Lab.serviceInterface.ReceptionistServiceInterface;

import jakarta.transaction.Transactional;

@Service
@Component
@Transactional
public class ReceptionistServiceImplementor implements ReceptionistServiceInterface {
	
//	HashSet<Receptionist> reception = new HashSet<Receptionist>();
	@Autowired
	RoomServiceImplementor roomService;
	
	@Autowired
	RoomRepo roomRepo;
	
	@Autowired
	GuestServiceImplementor guestService;
	
	public ReceptionistServiceImplementor(RoomServiceImplementor roomService, GuestServiceImplementor guestService) {
		this.roomService = roomService;
		this.guestService = guestService;
	}

	@Override
	public void addRecord() {
		// TODO Auto-generated method stub

	}

	@Override
	public void bookRoom(Room r) {
		// TODO Auto-generated method stub	
		roomRepo.save(r);
		System.out.println("Room Successfully added");
	}

	@Override
	public void generateBill() {
		// TODO Auto-generated method stub

	}
}
