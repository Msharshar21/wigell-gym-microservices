package se.wigell.wigell_gym.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import se.wigell.wigell_gym.entities.*;
import se.wigell.wigell_gym.repositories.*;

import java.time.LocalDate;
import java.util.Map;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("dev")
class BookingControllerIT {

    @Autowired MockMvc mvc;
    @Autowired WorkoutRepository workoutRepo;
    @Autowired TrainerRepository trainerRepo;
    @Autowired ObjectMapper om;

    Long workoutId;

    @BeforeEach
    void data() {
        trainerRepo.deleteAll(); workoutRepo.deleteAll();
        Trainer trainer = trainerRepo.save(Trainer.builder().name("Anna").specialty("Yoga").build());
        Workout w = workoutRepo.save(Workout.builder().name("Morning Yoga").type("yoga")
                .maxParticipants(10).priceSek(200.0).trainer(trainer).build());
        workoutId = w.getId();
    }

    @Test
    void book_returnsSekAndEur() throws Exception {
        var payload = Map.of("customerName","Mohamed","workoutId", workoutId,
                "date", LocalDate.now().plusDays(2).toString());
        mvc.perform(post("/api/wigellgym/bookworkout")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(payload))
                        .with(httpBasic("user1","pass1")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalPriceSek").value(200.0))
                .andExpect(jsonPath("$.totalPriceEur").value(18.0));
    }
}
