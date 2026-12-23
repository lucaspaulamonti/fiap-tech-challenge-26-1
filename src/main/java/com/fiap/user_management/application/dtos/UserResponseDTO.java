package com.fiap.user_management.application.dtos;

import com.fiap.user_management.domain.UserType;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponseDTO {
    @JsonProperty(required = true)
    private Long id;

    @JsonProperty(required = true)
    private String name;

    @JsonProperty(required = true)
    private String username;

    @JsonProperty(required = true)
    private String email;

    @JsonProperty(required = true)
    private UserType userType;

    @JsonProperty(required = true)
    private Instant createdAt;

    @JsonProperty(required = true)
    private Instant updatedAt;
}
