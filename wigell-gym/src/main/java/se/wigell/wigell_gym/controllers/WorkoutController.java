package se.wigell.wigell_gym.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import se.wigell.wigell_gym.entities.Workout;
import se.wigell.wigell_gym.services.WorkoutService;

import java.util.List;

@RestController
@RequestMapping("/api/wigellgym")
@RequiredArgsConstructor
public class WorkoutController {
    private final WorkoutService service;

    @GetMapping("/workouts")
    public ResponseEntity<List<Workout>> list() {
        return ResponseEntity.ok(service.listAll());
    }

    @PostMapping("/addworkout")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Workout> add(@RequestBody Workout w){
        return ResponseEntity.ok(service.add(w));
    }

    @PutMapping("/updateworkout")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Workout> update(@RequestBody Workout w){
        return ResponseEntity.ok(service.update(w));
    }

    @DeleteMapping("/remworkout/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> remove(@PathVariable Long id){
        service.remove(id);
        return ResponseEntity.noContent().build();
    }
}