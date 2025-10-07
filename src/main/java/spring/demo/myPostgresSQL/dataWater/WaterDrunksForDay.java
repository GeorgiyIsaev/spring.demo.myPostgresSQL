package spring.demo.myPostgresSQL.dataWater;

import java.time.LocalDate;
import java.util.List;


public record WaterDrunksForDay(LocalDate date,
                                List<WaterDrunk> waterDunks) {
}
