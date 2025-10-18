package be.kdg.sa.backend.domain.restaurant;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Getter
public class Restaurant {
    private UUID id;
    private String name;
    private List<OpeningHour> openingHours;
}
