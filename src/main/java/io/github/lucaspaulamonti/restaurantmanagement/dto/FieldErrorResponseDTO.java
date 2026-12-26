package io.github.lucaspaulamonti.restaurantmanagement.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FieldErrorResponseDTO {
    @JsonProperty(required = true)
    private String field;

    @JsonProperty(required = true)
    private String message;
}
