package com.cinemode.mobile.responsitory;

import com.cinemode.mobile.entity.Cinema;
import com.cinemode.mobile.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CinemaRepository extends JpaRepository<Cinema, Long> {

}
