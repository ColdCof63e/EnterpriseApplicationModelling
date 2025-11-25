package com.bt.wk9Lab.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Guest {

	@Id
	@GeneratedValue
	private int guest_id;
	private String guest_name, contact, email, address;

	public int getGuest_id() {
		return guest_id;
	}

	public String getGuest_name() {
		return guest_name;
	}

	public String getContact() {
		return contact;
	}

	public String getEmail() {
		return email;
	}

	public String getAddress() {
		return address;
	}

	public void setGuest_id(int guest_id) {
		this.guest_id = guest_id;
	}

	public void setGuest_name(String guest_name) {
		this.guest_name = guest_name;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Guest(int guest_id, String guest_name, String contact, String email, String address) {
		super();
		this.guest_id = guest_id;
		this.guest_name = guest_name;
		this.contact = contact;
		this.email = email;
		this.address = address;
	}

	public Guest() {
		super();
	}

	@OneToMany(mappedBy = "guest", cascade = CascadeType.ALL)
	@JsonIgnore
	private List<Room> rooms;
	
	public List<Room> getRooms(){
		return rooms;
	}
	
	public void setRooms(List<Room> rooms) {
		this.rooms = rooms;
	}
	
	@Override
    public String toString() {
        return "Guest [ID=" + guest_id + ", Name=" + guest_name + ", Contact: "+ contact +", Email: "+ email +", Address: "+ address +"]";
    }

}
