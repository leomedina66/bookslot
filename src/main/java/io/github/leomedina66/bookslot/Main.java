package io.github.leomedina66.bookslot;

import io.github.leomedina66.bookslot.domain.Appointment;
import io.github.leomedina66.bookslot.domain.AppointmentBook;
import io.github.leomedina66.bookslot.domain.Customer;
import io.github.leomedina66.bookslot.domain.Professional;
import io.github.leomedina66.bookslot.domain.Service;
import io.github.leomedina66.bookslot.domain.exception.OverlappingAppointmentException;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer("Ana Test", "11999990000", "ana@example.com", 1);
        Professional barber = new Professional("Bruno Test", "11988880000", "bruno@example.com", 1);
        Service haircut = new Service("Haircut", Duration.ofMinutes(30), new BigDecimal("40.00"));

        AppointmentBook book = new AppointmentBook();
        LocalDateTime ten = LocalDateTime.of(2026, 12, 28, 10, 0);

        book.addAppointment(new Appointment(customer, barber, haircut, ten));
        System.out.println("10:00 booked");

        try {
            book.addAppointment(new Appointment(customer, barber, haircut, ten));
            System.out.println("Problem: the clash was accepted");
        } catch (OverlappingAppointmentException e) {
            System.out.println("Refused: " + e.getMessage());
        }
        try {
            book.addAppointment(new Appointment(customer, barber, haircut, ten.plusMinutes(30)));
            System.out.println("10:30 booked");
        } catch (OverlappingAppointmentException e) {
            System.out.println("Refused: " + e.getMessage());
        }
    }
}