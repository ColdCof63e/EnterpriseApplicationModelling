package com.bt.wk9Lab.serviceInterface;

import com.bt.wk9Lab.models.Room;

public interface RoomServiceInterface {
	
	public void updateCondition(int id, Room updatedCondition);
	public void updateRent(int id, Room updatedRent);
	public void viewDetails();

}
