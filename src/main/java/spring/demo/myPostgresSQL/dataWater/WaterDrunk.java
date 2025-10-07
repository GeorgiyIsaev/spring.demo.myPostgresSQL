package spring.demo.myPostgresSQL.dataWater;

import java.time.LocalDateTime;

public record WaterDrunk(LocalDateTime date,
                         int countWaterMl) {
}
