package se.wigell.wigell_gym.services;

import se.wigell.wigell_gym.exceptions.*;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import se.wigell.wigell_gym.entities.Trainer;
import se.wigell.wigell_gym.repositories.TrainerRepository;

import java.util.List;

@Service
public class TrainerService {
    private final TrainerRepository trainerRepository;
    private static final Logger log =  LoggerFactory.getLogger(TrainerService.class);

    public TrainerService(TrainerRepository trainerRepository) {
        this.trainerRepository = trainerRepository;
    }

    public List<Trainer> getAllTrainers() {
        log.info("getAllTrainers");
        return trainerRepository.findAll();
    }

    public Trainer addTrainer(Trainer trainer) {

        if(trainer.getName() == null || trainer.getName().isEmpty()) {
            throw new IllegalArgumentException("Type trainer name");
        }
        if(trainer.getName().length() < 3) {
            throw new BadRequestException("Type valid trainer name");
        }
        if(trainer.getSpecialty() == null || trainer.getSpecialty().isEmpty()) {
            throw new IllegalArgumentException("Type trainer specialty");
        }
        Trainer newTrainer = trainerRepository.save(trainer);
        log.info("Trainer {} added", newTrainer.getName());
        return newTrainer;
    }

    public void deleteTrainerById(Long id) {
        if (!trainerRepository.existsById(id)) {
            throw new NotFoundException("Trainer not found " + id);
        }
        trainerRepository.deleteById(id);
        log.info("Trainer with id {} deleted", id);
    }

}
