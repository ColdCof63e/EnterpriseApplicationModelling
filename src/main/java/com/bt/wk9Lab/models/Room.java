package com.bt.wk9Lab.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Room {

	@Id
	@GeneratedValue
	private int room_id;
	private int no_of_beds, rent;
	private float room_size;
	private String condition;
	
	@ManyToOne
	@JoinColumn(name = "guest_id")
	private Guest guest;
	
	public int getRoom_id() {
		return room_id;
	}

	public int getNo_of_beds() {
		return no_of_beds;
	}

	public int getRent() {
		return rent;
	}

	public float getRoom_size() {
		return room_size;
	}

	public String getCondition() {
		return condition;
	}

	public void setRoom_id(int room_id) {
		this.room_id = room_id;
	}

	public void setNo_of_beds(int no_of_beds) {
		this.no_of_beds = no_of_beds;
	}

	public void setRent(int rent) {
		this.rent = rent;
	}

	public void setRoom_size(float room_size) {
		this.room_size = room_size;
	}

	public void setCondition(String condition) {
		this.condition = condition;
	}

	public Room(int room_id, int no_of_beds, int rent, float room_size, String condition) {
		super();
		this.room_id = room_id;
		this.no_of_beds = no_of_beds;
		this.rent = rent;
		this.room_size = room_size;
		this.condition = condition;
	}

	public Room() {
		super();
	}
	
	@Override
	public String toString() {
	    return "Room [id=" + room_id + ", beds=" + no_of_beds + ", rent=" + rent + 
	           ", size=" + room_size + ", condition=" + condition + "]";
	}

	public Guest getGuest() {
		return guest;
	}

	public void setGuest(Guest guest) {
		this.guest = guest;
	}

}
