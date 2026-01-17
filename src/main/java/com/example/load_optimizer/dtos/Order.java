package com.example.load_optimizer.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Order {
    @JsonProperty("id")
    @NotBlank
    private String id;
    @JsonProperty("payout_cents")
    @Min(value = 1, message = "payout_cents must be positive")
    private long payoutCents;
    @JsonProperty("weight_lbs")
    @Min(value = 1, message = "weight_lbs must be positive")
    private Integer weightLbs;
    @JsonProperty("volume_cuft")
    @Min(value = 1, message = "volume_cuft must be positive")
    private Integer volumeCuft;
    @JsonProperty("origin")
    @NotBlank
    private String origin;
    @JsonProperty("destination")
    @NotBlank
    private String destination;
    @JsonProperty("pickup_date")
    @NotNull
    private LocalDate pickupDate;
    @JsonProperty("delivery_date")
    @NotNull
    private LocalDate deliveryDate;
    @JsonProperty("is_hazmat")
    private boolean isHazmat;
}
