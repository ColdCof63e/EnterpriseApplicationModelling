package com.bt.wk9Lab.serviceInterface;

import com.bt.wk9Lab.models.Room;

public interface ReceptionistServiceInterface {
	
	public void addRecord();
	public void bookRoom(Room r);
	public void generateBill();
}
