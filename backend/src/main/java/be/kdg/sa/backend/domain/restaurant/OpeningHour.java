package be.kdg.sa.backend.domain.restaurant;

import java.time.DayOfWeek;
import java.time.LocalTime;

public record OpeningHour(DayOfWeek day, LocalTime open, LocalTime close) {

}