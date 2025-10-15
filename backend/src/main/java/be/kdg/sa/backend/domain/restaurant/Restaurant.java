package be.kdg.sa.backend.domain.restaurant;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@AllArgsConstructor
@Getter
public class Restaurant {
//    private int id;
    private String name;
    private List<OpeningHour> openingHours;
}
