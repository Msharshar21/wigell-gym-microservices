package se.wigell.wigell_gym.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import se.wigell.wigell_gym.entities.Trainer;
import se.wigell.wigell_gym.services.TrainerService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/wigellgym")
public class TrainerController {

    private final TrainerService trainerService;

    public TrainerController(TrainerService trainerService) {
        this.trainerService = trainerService;
    }

    @GetMapping("/instructors")
    public ResponseEntity<List<Trainer>> getAllInstructors() {
        return ResponseEntity.ok(trainerService.getAllTrainers());
    }

    @PostMapping("/addinstructor")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Trainer> addInstructor(@RequestBody Trainer trainer) {
        Trainer saved = trainerService.addTrainer(trainer);
        return ResponseEntity.created(URI.create("/api/wigellgym/instructors/" + saved.getId())).body(saved);
    }


    @DeleteMapping("/reminstructor/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteInstructor(@PathVariable Long id) {
        trainerService.deleteTrainerById(id);
        return ResponseEntity.noContent().build();
    }
}
