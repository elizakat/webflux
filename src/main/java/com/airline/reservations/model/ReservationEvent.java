package com.airline.reservations.model;

import java.util.List;
import java.util.Objects;

public final class ReservationEvent {

    private final String id;
    private final String passengerName;
    private final Double price;
    private final List<String> emails;

    public ReservationEvent(String id, String passengerName, Double price, List<String> emails) {
        this.id = Objects.requireNonNull(id, "id no puede ser null");
        this.passengerName = Objects.requireNonNull(passengerName, "El nombre del pasajero no puede ser null");
        this.price = Objects.requireNonNull(price, "El precio no puede ser null");
        this.emails = List.copyOf(Objects.requireNonNull(emails, "Los correos electrónicos no pueden ser null"));
    }

    public String getId() {
        return id;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public Double getPrice() {
        return price;
    }

    public List<String> getEmails() {
        return List.copyOf(emails);
    }

    @Override
    public String toString() {
        return "ReservationEvent{" +
                "id='" + id + '\'' +
                ", passengerName='" + passengerName + '\'' +
                ", price=" + price +
                ", emails=" + emails +
                '}';
    }
}