package io.github.lucaspaulamonti.restaurantmanagement.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDTO {
    @JsonProperty(required = true)
    private String userType;

    @JsonProperty(required = true)
    @NotBlank(message = "is required")
    @Size(max = 255, message = "must be at most 255 characters")
    private String name;

    @JsonProperty(required = true)
    @NotBlank(message = "is required")
    @Size(max = 255, message = "must be at most 255 characters")
    private String username;

    @JsonProperty(required = true)
    @NotBlank(message = "is required")
    @Size(max = 255, message = "must be at most 255 characters")
    private String email;

    @JsonProperty(required = true)
    private String password;

    @JsonProperty(required = true)
    @NotNull(message = "is required")
    @Valid
    private AddressRequestDTO address;
}
