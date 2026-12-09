package com.cinemode.mobile.mapper;

import com.cinemode.mobile.dto.response.GenreResponse;
import com.cinemode.mobile.entity.Genre;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GenreMapper {

    GenreResponse toGenreResponse(Genre genre);
    List<GenreResponse> toGenreResponseList(List<Genre> genres);
}
