package spring.demo.myPostgresSQL._old_code.dataWater;

import java.time.Instant;
import java.time.LocalDateTime;

public record WaterDrunk(Instant date,
                         int countWaterMl) {
}
