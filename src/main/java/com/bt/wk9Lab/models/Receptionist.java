package com.bt.wk9Lab.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Receptionist {

	@Id
	@GeneratedValue
	private int rec_id;
	private String email, phone;

	public int getRec_id() {
		return rec_id;
	}

	public String getEmail() {
		return email;
	}

	public String getPhone() {
		return phone;
	}

	public void setRec_id(int rec_id) {
		this.rec_id = rec_id;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public Receptionist(int rec_id, String email, String phone) {
		super();
		this.rec_id = rec_id;
		this.email = email;
		this.phone = phone;
	}

	public Receptionist() {
		super();
	}

}
