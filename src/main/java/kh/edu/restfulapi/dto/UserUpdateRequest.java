package kh.edu.restfulapi.dto;

public record UserUpdateRequest(
        String fullname,
        Boolean isActive

) {
}
