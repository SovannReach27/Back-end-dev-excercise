package kh.edu.restfulapi.mapper;


import kh.edu.restfulapi.dto.UserCreateRequest;
import kh.edu.restfulapi.dto.UserResponse;
import kh.edu.restfulapi.dto.UserUpdateRequest;
import kh.edu.restfulapi.model.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface UserMapper {

    //Write mapping topic
    //Source type = User entity as a parameter
    //Target Type = UserResponse dto as return type
    UserResponse mapUserToUserResponce(User user);
    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);
    User mauUserUpdateRequestToUser(UserUpdateRequest userUpdateRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void mapUserUpdateRequestToUser(UserUpdateRequest userUpdateRequest,@MappingTarget User user);
}
