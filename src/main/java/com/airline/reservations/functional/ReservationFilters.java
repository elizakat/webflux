package com.airline.reservations.functional;

import com.airline.reservations.model.ReservationEvent;

import java.util.function.Consumer;
import java.util.function.Predicate;

public final class ReservationFilters {

    private ReservationFilters() {
    }

    public static final Predicate<ReservationEvent> IS_VALID_RESERVATION =
            reservation -> reservation.getPrice() > 0 &&
                    !reservation.getEmails().isEmpty();

    public static final Consumer<ReservationEvent> PRINT_PROCESSED_EVENT =
            reservation -> System.out.println("Reserva procesada: " + reservation);
}