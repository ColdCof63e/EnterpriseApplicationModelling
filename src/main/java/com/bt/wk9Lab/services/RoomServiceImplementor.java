package com.bt.wk9Lab.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bt.wk9Lab.models.Room;
import com.bt.wk9Lab.repositories.RoomRepo;
import com.bt.wk9Lab.serviceInterface.RoomServiceInterface;

@Service
public class RoomServiceImplementor implements RoomServiceInterface {
	
	@Autowired
	RoomRepo roomRepo;

	@Override
	public void viewDetails() {		
		List<Room> allRooms = roomRepo.findAll();
		if (allRooms.isEmpty())
			System.out.println("No rooms found in database.");
		else {
			System.out.println("Room Details from Database:");
			for(Room room: allRooms) {
				System.out.println(room.toString()); // Ensure your Room class has a toString() method!
			}
			System.out.println("*************************************************");
		}
	}

	@Override
	public void updateCondition(int id, Room updatedCondition) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateRent(int id, Room updatedRent) {
		// TODO Auto-generated method stub
		
	}

}
