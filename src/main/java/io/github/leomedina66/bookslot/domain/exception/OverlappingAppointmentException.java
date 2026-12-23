package io.github.leomedina66.bookslot.domain.exception;

public class OverlappingAppointmentException extends RuntimeException {
    public OverlappingAppointmentException(String message) {
        super(message);
    }
}
