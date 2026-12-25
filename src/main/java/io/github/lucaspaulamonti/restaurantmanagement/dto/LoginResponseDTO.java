package io.github.lucaspaulamonti.restaurantmanagement.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginResponseDTO {
    @JsonProperty(required = true)
    private UserResponseDTO user;
}
