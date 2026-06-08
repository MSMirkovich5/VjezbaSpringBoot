package hr.java.web.hardwareapp.dto;

import hr.java.web.hardwareapp.domain.Hardware;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class HardwareDTO {
    @NotBlank(message="Ime ne smije biti prazno!")
    private final String name;
    @NotNull(message="Cijena mora postojati!")
    @Positive(message="Cijena mora biti pozitivna!")
    private final BigDecimal price;

    public HardwareDTO(String name, BigDecimal price) {
        this.name = name;
        this.price = price;
    }

    public HardwareDTO(Hardware hardware) {
        this.name = hardware.getName();
        this.price = hardware.getPrice();
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "HardwareDTO{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
