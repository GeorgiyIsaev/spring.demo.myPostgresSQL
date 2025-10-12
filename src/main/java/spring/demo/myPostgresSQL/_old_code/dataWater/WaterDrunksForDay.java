package spring.demo.myPostgresSQL._old_code.dataWater;

import java.time.LocalDate;
import java.util.List;


public record WaterDrunksForDay(LocalDate date,
                                List<WaterDrunk> waterDunks) {
}
