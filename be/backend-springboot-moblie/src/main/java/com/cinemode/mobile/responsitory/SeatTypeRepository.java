package com.cinemode.mobile.responsitory;

import com.cinemode.mobile.entity.Film;
import com.cinemode.mobile.entity.SeatType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeatTypeRepository extends JpaRepository<SeatType, String> {
}
