package se.wigell.wigell_gym.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import se.wigell.wigell_gym.entities.*;
import se.wigell.wigell_gym.exceptions.*;
import se.wigell.wigell_gym.repositories.*;
import se.wigell.wigell_gym.services.BookingService;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookingServiceTest {

    BookingRepository bookingRepo;
    WorkoutRepository workoutRepo;
    BookingService svc;

    @BeforeEach
    void setup(){
        bookingRepo = Mockito.mock(BookingRepository.class);
        workoutRepo = Mockito.mock(WorkoutRepository.class);
        svc = new BookingService(bookingRepo, workoutRepo);
    }

    @Test
    void book_success(){
        Workout w = Workout.builder().id(1L).maxParticipants(10).priceSek(150).build();
        when(workoutRepo.findById(1L)).thenReturn(Optional.of(w));
        when(bookingRepo.countByWorkout_IdAndDateAndStatusNot(eq(1L), any(), eq(BookingStatus.CANCELED))).thenReturn(0);
        when(bookingRepo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Booking in = Booking.builder().customerName("mohamed").date(LocalDate.now().plusDays(2))
                .workout(Workout.builder().id(1L).build()).build();
        Booking out = svc.book(in);

        assertEquals(BookingStatus.CREATED, out.getStatus());
        assertEquals(150, out.getTotalPriceSek());
    }

    @Test
    void book_missingWorkoutId_throwsBadRequest(){
        Booking in = Booking.builder().date(LocalDate.now().plusDays(1)).build();
        assertThrows(BadRequestException.class, () -> svc.book(in));
    }

    @Test
    void book_workoutNotFound(){
        when(workoutRepo.findById(99L)).thenReturn(Optional.empty());
        Booking in = Booking.builder().date(LocalDate.now().plusDays(2))
                .workout(Workout.builder().id(99L).build()).build();
        assertThrows(NotFoundException.class, () -> svc.book(in));
    }

    @Test
    void book_fullClass_conflict(){
        Workout w = Workout.builder().id(1L).maxParticipants(1).priceSek(150).build();
        when(workoutRepo.findById(1L)).thenReturn(Optional.of(w));
        when(bookingRepo.countByWorkout_IdAndDateAndStatusNot(anyLong(), any(), any())).thenReturn(1);
        Booking in = Booking.builder().date(LocalDate.now().plusDays(1))
                .workout(Workout.builder().id(1L).build()).build();
        assertThrows(ConflictException.class, () -> svc.book(in));
    }

    @Test
    void cancel_success(){
        Booking b = Booking.builder().id(5L).customerName("x").date(LocalDate.now().plusDays(3)).build();
        when(bookingRepo.findById(5L)).thenReturn(Optional.of(b));
        when(bookingRepo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Booking out = svc.cancel(5L);
        assertEquals(BookingStatus.CANCELED, out.getStatus());
    }

    @Test
    void cancel_notFound(){
        when(bookingRepo.findById(5L)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> svc.cancel(5L));
    }

    @Test
    void cancel_tooLate(){
        Booking b = Booking.builder().id(1L).date(LocalDate.now()).build(); // اليوم => بعد خصم يوم = أمس
        when(bookingRepo.findById(1L)).thenReturn(Optional.of(b));
        assertThrows(TooLateToCancelException.class, () -> svc.cancel(1L));
    }
}