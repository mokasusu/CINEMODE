package com.cinemode.mobile.mapper;

import com.cinemode.mobile.dto.response.RoomResponse;
import com.cinemode.mobile.entity.Room;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RoomMapper {
    RoomResponse toResponse(Room room);
    List<RoomResponse> toResponseList(List<Room> rooms);
}

