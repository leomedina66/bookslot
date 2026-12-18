package io.github.leomedina66.bookslot.domain;

import java.time.LocalDateTime;

public class Appointment {
    private final Customer customer;
    private final Professional professional;
    private final Service service;
    private final LocalDateTime start;
    private final LocalDateTime end;

    public Appointment(Customer customer, Professional professional, Service service, LocalDateTime start) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }
        if (professional == null) {
            throw new IllegalArgumentException("Professional cannot be null");
        }
        if (service == null) {
            throw new IllegalArgumentException("Service cannot be null");
        }
        if (start == null) {
            throw new IllegalArgumentException("Start date cannot be null");
        }

        this.customer = customer;
        this.professional = professional;
        this.service = service;
        this.start = start;
        this.end = start.plus(service.getDuration());
    }

    public Customer getCustomer() {
        return customer;
    }

    public Professional getProfessional() {
        return professional;
    }

    public Service getService() {
        return service;
    }

    public LocalDateTime getStart() {
        return start;
    }

    public LocalDateTime getEnd() {
        return end;
    }
}
