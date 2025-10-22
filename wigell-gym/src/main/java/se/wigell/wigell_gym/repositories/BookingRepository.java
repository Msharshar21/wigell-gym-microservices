package se.wigell.wigell_gym.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import se.wigell.wigell_gym.entities.Booking;
import se.wigell.wigell_gym.entities.BookingStatus;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByStatus(BookingStatus status);
    List<Booking> findByDateBefore(LocalDate date);
    List<Booking> findByDateAfter(LocalDate date);
    int countByWorkout_IdAndDateAndStatusNot(Long workoutId, LocalDate date, BookingStatus status);
}