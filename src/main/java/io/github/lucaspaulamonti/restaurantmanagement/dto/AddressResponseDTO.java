package io.github.lucaspaulamonti.restaurantmanagement.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddressResponseDTO {
    @JsonProperty(required = true)
    private String street;

    @JsonProperty(required = true)
    private String number;

    private String complement;

    private String neighborhood;

    private String city;

    private String state;

    @JsonProperty(required = true)
    private String country;

    private String zipCode;
}
