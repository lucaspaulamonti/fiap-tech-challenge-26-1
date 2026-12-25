package io.github.lucaspaulamonti.restaurantmanagement.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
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
