package com.example.load_optimizer.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Builder
public class OptimalCombinationReqDto {
    @NotNull(message = "truck is required")
    @Valid
    private Truck truck;
    @NotEmpty(message = "orders must not be empty")
    @Size(max = 22, message = "Maximum 22 orders allowed")
    @Valid
    private List<Order> order;
}
