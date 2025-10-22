package se.wigell.wigell_gym.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import se.wigell.wigell_gym.entities.*;
import se.wigell.wigell_gym.exceptions.*;

import se.wigell.wigell_gym.repositories.*;

import java.time.LocalDate;
import java.util.List;

@Service @RequiredArgsConstructor @Slf4j
public class BookingService {
    private final BookingRepository bookingRepo;
    private final WorkoutRepository workoutRepo;

    public Booking book(Booking b){

        if (b.getWorkout()==null || b.getWorkout().getId()==null)
            throw new BadRequestException("Workout id is required");
        Workout w = workoutRepo.findById(b.getWorkout().getId())
                .orElseThrow(() -> new NotFoundException("Workout not found"));

        int booked = bookingRepo.countByWorkout_IdAndDateAndStatusNot(
                w.getId(), b.getDate(), BookingStatus.CANCELED);
        if (booked >= w.getMaxParticipants()) {
            throw new ConflictException("Class is full for date " + b.getDate());
        }

        b.setStatus(BookingStatus.CREATED);
        b.setTotalPriceSek(w.getPriceSek());
        Booking saved = bookingRepo.save(b);
        log.info("Booking created id={} workoutId={} customer={}",
                saved.getId(), w.getId(), b.getCustomerName());
        return saved;
    }

    public Booking cancel(Long bookingId){
        Booking b = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new NotFoundException("Booking not found"));
        if (b.getDate().minusDays(1).isBefore(LocalDate.now()))
            throw new TooLateToCancelException("Too late to cancel ");
        b.setStatus(BookingStatus.CANCELED);
        Booking saved = bookingRepo.save(b);
        log.info("Booking canceled id={}", saved.getId());
        return saved;
    }

    public List<Booking> listCanceled(){ return bookingRepo.findByStatus(BookingStatus.CANCELED); }
    public List<Booking> listUpcoming(){ return bookingRepo.findByDateAfter(LocalDate.now()); }
    public List<Booking> listPast(){ return bookingRepo.findByDateBefore(LocalDate.now()); }
}