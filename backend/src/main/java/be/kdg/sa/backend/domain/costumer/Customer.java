package be.kdg.sa.backend.domain.costumer;

import lombok.AllArgsConstructor;
import org.jmolecules.ddd.annotation.Entity;
import org.jmolecules.ddd.annotation.Identity;

@Entity
@AllArgsConstructor
public class Customer {
    @Identity
    private CustomerId Id;
    private String name;
    private String address;
    private String email;
}
