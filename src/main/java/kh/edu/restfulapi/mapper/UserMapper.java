package kh.edu.restfulapi.mapper;


import kh.edu.restfulapi.dto.UserCreateRequest;
import kh.edu.restfulapi.dto.UserResponse;
import kh.edu.restfulapi.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    //Write mapping topic
    //Source type = User entity as a parameter
    //Target Type = UserResponse dto as return type
    UserResponse mapUserToUserResponce(User user);
    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);
}
