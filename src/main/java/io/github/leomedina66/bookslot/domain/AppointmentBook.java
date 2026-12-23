package io.github.leomedina66.bookslot.domain;

import io.github.leomedina66.bookslot.domain.exception.OverlappingAppointmentException;

import java.util.ArrayList;
import java.util.List;

public class AppointmentBook {
    private final List<Appointment> appointments =  new ArrayList<>();

    public void addAppointment(Appointment appointment) {
        if (appointment == null) {
            throw new IllegalArgumentException("Appointment cannot be null");
        }

        for (Appointment a : this.appointments) {
            boolean sameProfessional = a.getProfessional().getId() == appointment.getProfessional().getId();
            boolean timeOverlap = appointment.getStart().isBefore(a.getEnd())
                    && a.getStart().isBefore(appointment.getEnd());

            if (sameProfessional && timeOverlap) {
                throw new OverlappingAppointmentException("You can't add two appointments at the same time");
            }
        }
        this.appointments.add(appointment);
    }

    public List<Appointment> getAppointments() {
        return List.copyOf(appointments);
    }
}
