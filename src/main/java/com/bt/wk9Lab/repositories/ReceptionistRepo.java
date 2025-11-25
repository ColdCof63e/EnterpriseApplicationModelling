package com.bt.wk9Lab.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bt.wk9Lab.models.Receptionist;

@Repository
public interface ReceptionistRepo extends JpaRepository<Receptionist, Integer> {

}
