package com.airline.reservations.controller;

import com.airline.reservations.functional.ReservationFilters;
import com.airline.reservations.model.ReservationEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    @GetMapping("/stream")
    public Flux<ReservationEvent> streamReservations() {
        return Flux.just(
                        new ReservationEvent(
                                "R001",
                                "Eduardo Sánchez",
                                250.0,
                                List.of("eduardo.sanchez@email.com")
                        ),
                        new ReservationEvent(
                                "R002",
                                "Katherine Vargas",
                                320.0,
                                List.of("katherine.vargas@email.com")
                        ),
                        new ReservationEvent(
                                "R003",
                                "Luis Torres",
                                0.0,
                                List.of("luis.torres@email.com")
                        ),
                        new ReservationEvent(
                                "R004",
                                "Maria Lopez",
                                180.0,
                                List.of()
                        ),
                        new ReservationEvent(
                                "R005",
                                "Pedro Diaz",
                                450.0,
                                List.of("pedro.diaz@email.com")
                        )
                )
                .delayElements(Duration.ofSeconds(1))
                .filter(ReservationFilters.IS_VALID_RESERVATION)
                .doOnNext(ReservationFilters.PRINT_PROCESSED_EVENT)
                .defaultIfEmpty(new ReservationEvent(
                        "DEFAULT",
                        "Generic Passenger",
                        0.0,
                        List.of("default@email.com")
                ));
    }
}