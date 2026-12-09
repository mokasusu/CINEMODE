package com.cinemode.mobile.mapper;

import com.cinemode.mobile.dto.request.User.UserCreationRequest;
import com.cinemode.mobile.dto.request.User.UserUpdateRequest;
import com.cinemode.mobile.dto.response.UserResponse;
import com.cinemode.mobile.entity.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toUser(UserCreationRequest request);

    @Mapping(source = "maUser", target = "maUser")
    UserResponse toUserResponse(User user);

    // Chỉ map các field cơ bản, bỏ qua maGenres vì cần xử lý logic riêng trong Service
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "favoriteGenres", ignore = true)
    @Mapping(target = "roles", ignore = true)
    void updateUserFromRequest(UserUpdateRequest request, @MappingTarget User user);

}
