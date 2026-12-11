package kh.edu.restfulapi.service.impl;


import kh.edu.restfulapi.dto.UserCreateRequest;
import kh.edu.restfulapi.dto.UserResponse;
import kh.edu.restfulapi.dto.UserUpdateRequest;
import kh.edu.restfulapi.mapper.UserMapper;
import kh.edu.restfulapi.model.User;
import kh.edu.restfulapi.repository.UserRepository;
import kh.edu.restfulapi.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;



    public UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest){
        User user = userRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException
                        (HttpStatus.NOT_FOUND, "Resource not found"));
        log.info("Before mapping: {} " ,user);
        userMapper.mapUserUpdateRequestToUser(userUpdateRequest, user);
        log.info("After mapping: {}",user);


        userRepository.save(user);
        return userMapper.mapUserToUserResponce(user);
    }

    @Override
    public void deleteById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException
                        (HttpStatus.NOT_FOUND,"Resource not found"));

    }

    @Override
    public UserResponse create(UserCreateRequest userCreateRequest){

//    if(userRepository.existsByUsername(UserCreateRequest.username())){
//        throw new ResponseStatusException(
//                HttpStatus.CONFLICT,
//                "Username ready exits"
//        );
//    }
    userRepository.findByUsername(userCreateRequest.username())
            .ifPresent((user )-> {
                        throw new ResponseStatusException(
                                HttpStatus.CONFLICT,
                                "Username ready exits");
            });


        User user = new User();
        user.setFullname(userCreateRequest.fullname());
        user.setUsername(userCreateRequest.username());
        user.setPassword(userCreateRequest.password());
        user.setIsActive(true);

        User savedUser = userRepository.save(user);
        log.info("After saving user: {}", user.getId());

        return UserResponse.builder()
                .id(savedUser.getId())
                .fullname(savedUser.getFullname())
                .isActive(savedUser.getIsActive())
                .build();
    }


    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(user -> UserResponse.builder()
                        .id(user.getId())
                        .fullname(user.getFullname())
                        .isActive(user.getIsActive())
                        .build())
                .toList();
    }

    @Override
    public User getByid(UUID id) {
        return null;
    }


    @Override
    public UserResponse getById(UUID id) {
        return userRepository.findById(id)
                .map(user -> UserResponse.builder()
                        .id(user.getId())
                        .fullname(user.getFullname())
                        .isActive(user.getIsActive())
                        .build())
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Resource not found"));
    }
}
