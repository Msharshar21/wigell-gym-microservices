package se.wigell.wigell_gym.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.wigell.wigell_gym.entities.Booking;
import se.wigell.wigell_gym.services.BookingService;
import se.wigell.wigell_gym.services.CurrencyService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/wigellgym")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService service;
    private final CurrencyService currency;


    @PostMapping("/bookworkout")
    public ResponseEntity<Map<String, Object>> book(@RequestBody Booking b) {
        Booking saved = service.book(b);

        Map<String, Object> out = new HashMap<>();
        out.put("booking", saved);
        out.put("priceSek", saved.getTotalPriceSek());
        out.put("priceEur",
                Math.round(currency.toEuro(saved.getTotalPriceSek()) * 100.0) / 100.0);

        return ResponseEntity.ok(out);
    }


    @PutMapping("/cancelworkout")
    public ResponseEntity<Booking> cancel(@RequestParam Long bookingId) {
        return ResponseEntity.ok(service.cancel(bookingId));
    }


    @GetMapping("/mybookings")
    public ResponseEntity<List<Booking>> myBookings() {
        return ResponseEntity.ok(service.listUpcoming());
    }


    @GetMapping("/listcanceled")
    public ResponseEntity<List<Booking>> listCanceled() {
        return ResponseEntity.ok(service.listCanceled());
    }


    @GetMapping("/listupcoming")
    public ResponseEntity<List<Booking>> listUpcoming() {
        return ResponseEntity.ok(service.listUpcoming());
    }


    @GetMapping("/listpast")
    public ResponseEntity<List<Booking>> listPast() {
        return ResponseEntity.ok(service.listPast());
    }
}
