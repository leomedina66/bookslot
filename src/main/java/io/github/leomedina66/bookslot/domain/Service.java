package io.github.leomedina66.bookslot.domain;

import java.math.BigDecimal;
import java.time.Duration;

public class Service {
    private static final Duration MIN_DURATION = Duration.ofMinutes(30);

    private final String name;
    private final Duration duration;
    private final BigDecimal price;

    public Service(String name, Duration duration, BigDecimal price) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name cannot be null or blank");
        }

        if (duration == null || duration.compareTo(MIN_DURATION) < 0) {
            throw new IllegalArgumentException("Service duration must be at least " + MIN_DURATION.toMinutes()
                    + " minutes");
        }

        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Service price must be greater than zero");
        }

        this.name = name.strip();
        this.duration = duration;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public Duration getDuration() {
        return duration;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
