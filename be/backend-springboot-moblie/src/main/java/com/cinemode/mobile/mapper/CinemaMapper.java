package com.cinemode.mobile.mapper;

import com.cinemode.mobile.dto.response.CinemaResponse;
import com.cinemode.mobile.entity.Cinema;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CinemaMapper {

    CinemaResponse toResponse(Cinema cinema);

    List<CinemaResponse> toResponseList(List<Cinema> cinemas);
}

