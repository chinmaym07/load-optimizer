package com.example.load_optimizer.util;

import lombok.experimental.UtilityClass;

import java.math.BigDecimal;
import java.math.RoundingMode;

@UtilityClass
public class LoadUtil {
    public static BigDecimal percentUtilization(long used, long capacity) {
        if (capacity == 0) return BigDecimal.ZERO;

        return BigDecimal.valueOf(used)
                .multiply(BigDecimal.valueOf(100))
                .divide(
                        BigDecimal.valueOf(capacity),
                        2,
                        RoundingMode.HALF_UP
                );
    }

}
