package com.example.load_optimizer.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Builder
public class OptimizationResult {
    @JsonProperty("truck_id")
    private String truckId;
    @JsonProperty("total_payout_cents")
    private Long totalPayoutCents;
    @JsonProperty("total_weight_lbs")
    private Integer totalWeightLbs;
    @JsonProperty("total_volume_cuft")
    private Integer totalVolumeCuft;
    @JsonProperty("selected_order_ids")
    private List<String> selectedOrderIds;
    @JsonProperty("utilization_weight_percent")
    private BigDecimal utilizationWeightPercent;
    @JsonProperty("utilization_volume_percent")
    private BigDecimal utilizationVolumePercent;

    public static OptimizationResult empty() {
        return new OptimizationResult("", 0L, 0, 0, List.of(), BigDecimal.ZERO, BigDecimal.ZERO);
    }
}
