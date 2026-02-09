package com.taskmanager.application.dto.mapper;

import com.taskmanager.application.dto.request.CreateUserRequest;
import com.taskmanager.application.dto.request.UpdateUserRequest;
import com.taskmanager.application.dto.response.UserResponse;
import com.taskmanager.domain.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {

    //CreateUser -> User (Para crear)

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    User toEntity(CreateUserRequest request);

    // UpdateUserRequest → User existente (para actualizar)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(UpdateUserRequest request, @MappingTarget User user); //El MappingTarget actualiza el objeto existente
    //es void porque @MappingTarget modifica el objeto existente directamente (mutación), no crea uno nuevo. Por lo tanto, no necesita devolver nada.

    // User → UserResponse (para devolver al cliente)
    UserResponse toResponse(User user);
}
