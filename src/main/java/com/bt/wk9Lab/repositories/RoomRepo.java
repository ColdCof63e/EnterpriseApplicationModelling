package com.bt.wk9Lab.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bt.wk9Lab.models.Room;

@Repository
public interface RoomRepo extends JpaRepository<Room, Integer> {

}
