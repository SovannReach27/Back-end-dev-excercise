package kh.edu.restfulapi.dto;

import java.util.UUID;

public record CategoryCreateRequest(
        String icon,
        String name,
        UUID id
) {
}
