package se.wigell.wigell_gym.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import se.wigell.wigell_gym.entities.Workout;
import se.wigell.wigell_gym.exceptions.BadRequestException;
import se.wigell.wigell_gym.exceptions.NotFoundException;
import se.wigell.wigell_gym.repositories.WorkoutRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class WorkoutService {

    private final WorkoutRepository repo;

    public List<Workout> listAll() {
        return repo.findAll();
    }

    public Workout add(Workout w) {

        if (w == null) throw new BadRequestException("Workout payload is required");
        if (w.getName() == null || w.getName().isBlank())
            throw new BadRequestException("Workout name is required");
        if (w.getType() == null || w.getType().isBlank())
            throw new BadRequestException("Workout type is required");
        if (w.getMaxParticipants() == 0 || w.getMaxParticipants() <= 0)
            throw new BadRequestException("maxParticipants must be > 0");
        if (w.getPriceSek() == 0 || w.getPriceSek() < 0)
            throw new BadRequestException("priceSek must be >= 0");
        if (w.getTrainer() == null || w.getTrainer().getId() == null)
            throw new BadRequestException("trainer.id is required");

        Workout saved = repo.save(w);
        log.info("Workout created id={} name={} type={} priceSek={} maxParticipants={} trainerId={}",
                saved.getId(), saved.getName(), saved.getType(), saved.getPriceSek(),
                saved.getMaxParticipants(),
                saved.getTrainer() != null ? saved.getTrainer().getId() : null);
        return saved;
    }

    public Workout update(Workout w) {
        if (w == null) throw new BadRequestException("Workout payload is required");
        if (w.getId() == null) throw new BadRequestException("id required");
        if (w.getName() == null || w.getName().isBlank())
            throw new BadRequestException("Workout name is required");
        if (w.getType() == null || w.getType().isBlank())
            throw new BadRequestException("Workout type is required");
        if (w.getMaxParticipants() == 0 || w.getMaxParticipants() <= 0)
            throw new BadRequestException("maxParticipants must be > 0");
        if (w.getPriceSek() == 0 || w.getPriceSek() < 0)
            throw new BadRequestException("priceSek must be >= 0");
        if (w.getTrainer() == null || w.getTrainer().getId() == null)
            throw new BadRequestException("trainer.id is required");


        if (!repo.existsById(w.getId()))
            throw new NotFoundException("Workout not found: id=" + w.getId());

        Workout saved = repo.save(w);
        log.info("Workout updated id={} name={} type={} priceSek={} maxParticipants={} trainerId={}",
                saved.getId(), saved.getName(), saved.getType(), saved.getPriceSek(),
                saved.getMaxParticipants(),
                saved.getTrainer() != null ? saved.getTrainer().getId() : null);
        return saved;
    }

    public void remove(Long id) {
        if (id == null) throw new BadRequestException("id required");
        if (!repo.existsById(id))
            throw new NotFoundException("Workout not found: id=" + id);

        repo.deleteById(id);
        log.info("Workout removed id={}", id);
    }
}
