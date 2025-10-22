package se.wigell.wigell_gym.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import se.wigell.wigell_gym.entities.Trainer;

public interface TrainerRepository extends JpaRepository<Trainer, Long> {
}
