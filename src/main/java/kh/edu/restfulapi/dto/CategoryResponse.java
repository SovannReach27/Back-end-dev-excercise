package kh.edu.restfulapi.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record CategoryResponse(
        String name,
        String icon,
        Integer id
) {

}
