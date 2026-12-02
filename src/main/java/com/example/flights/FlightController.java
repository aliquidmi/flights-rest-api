package com.example.flights;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/flights")
public class FlightController {

    private static final List<Flight> flights = new ArrayList<>(List.of(
            new Flight(1L, "New York", "London",
                    LocalDateTime.of(2026, 12, 10, 8, 0),
                    LocalDateTime.of(2026, 12, 10, 20, 0),
                    new BigDecimal("450.00"), "FL123",
                    LocalDateTime.now()),

            new Flight(2L, "London", "Paris",
                    LocalDateTime.of(2026, 12, 11, 10, 0),
                    LocalDateTime.of(2026, 12, 11, 12, 30),
                    new BigDecimal("150.00"), "FL456",
                    LocalDateTime.now()),

            new Flight(3L, "Paris", "Rome",
                    LocalDateTime.of(2026, 12, 12, 14, 0),
                    LocalDateTime.of(2026, 12, 12, 16, 0),
                    new BigDecimal("180.00"), "FL789",
                    LocalDateTime.now())
    ));

    private static long nextId = 4L;

    @GetMapping
    public ResponseEntity<List<Flight>> getAllFlights() {
        return ResponseEntity.ok(flights);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Flight> getFlight(@PathVariable long id) {
        Optional<Flight> flight = findFlight(id);

        return flight.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Flight> createFlight(@RequestBody Flight flight) {
        flight.setId(nextId++);
        flight.setCreation_date(LocalDateTime.now());
        flights.add(flight);

        return ResponseEntity.status(HttpStatus.CREATED).body(flight);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlight(@PathVariable long id) {
        boolean removed = flights.removeIf(flight -> flight.getId() == id);

        if (removed) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    private Optional<Flight> findFlight(long id) {
        return flights.stream()
                .filter(flight -> flight.getId() == id)
                .findFirst();
    }
}
