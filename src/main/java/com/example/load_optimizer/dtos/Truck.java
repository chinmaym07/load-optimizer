package com.example.load_optimizer.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Truck {
    @JsonProperty("id")
    @NotBlank
    private String id;
    @JsonProperty("max_weight_lbs")
    @Min(value = 1, message = "max_weight_lbs must be > 0")
    private Integer maxWeightLbs;
    @JsonProperty("max_volume_cuft")
    @Min(value = 1, message = "max_volume_cuft must be > 0")
    private Integer maxVolumeCuft;
}
