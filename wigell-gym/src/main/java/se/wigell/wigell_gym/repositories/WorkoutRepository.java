package se.wigell.wigell_gym.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import se.wigell.wigell_gym.entities.Workout;
public interface WorkoutRepository extends JpaRepository<Workout, Long> {}