package io.github.lucaspaulamonti.restaurantmanagement.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AddressRequestDTO {
    @JsonProperty(required = true)
    @NotBlank(message = "is required")
    @Size(max = 255, message = "must be at most 255 characters")
    private String street;

    @JsonProperty(required = true)
    @NotBlank(message = "is required")
    @Size(max = 255, message = "must be at most 255 characters")
    private String number;

    @Size(max = 255, message = "must be at most 255 characters")
    private String complement;

    @Size(max = 255, message = "must be at most 255 characters")
    private String neighborhood;

    @Size(max = 255, message = "must be at most 255 characters")
    private String city;

    @Size(max = 255, message = "must be at most 255 characters")
    private String state;

    @JsonProperty(required = true)
    @NotBlank(message = "is required")
    @Size(max = 255, message = "must be at most 255 characters")
    private String country;

    @Size(max = 255, message = "must be at most 255 characters")
    private String zipCode;
}
