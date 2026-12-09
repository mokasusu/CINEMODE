package com.cinemode.mobile.service;

import com.cinemode.mobile.dto.response.CinemaResponse;
import com.cinemode.mobile.dto.response.RoomResponse;
import com.cinemode.mobile.entity.Cinema;
import com.cinemode.mobile.entity.Room;
import com.cinemode.mobile.mapper.CinemaMapper;
import com.cinemode.mobile.mapper.RoomMapper;
import com.cinemode.mobile.responsitory.CinemaRepository;
import com.cinemode.mobile.responsitory.RoomRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CinemaService {

    CinemaRepository cinemaRepository;
    RoomRepository roomRepository;
    CinemaMapper cinemaMapper;
    RoomMapper roomMapper;

    public List<CinemaResponse> getAllCinemas() {
        List<Cinema> cinemas = cinemaRepository.findAll();
        return cinemaMapper.toResponseList(cinemas);
    }

    // Lấy danh sách phòng theo mã rạp
    public List<RoomResponse> getRoomsByCinema(Long maRap) {
        List<Room> rooms = roomRepository.findByCinema_MaRap(maRap);
        return roomMapper.toResponseList(rooms);
    }
}
