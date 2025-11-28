package PokeTrainer.PokeTrainer.Controllers;

import PokeTrainer.PokeTrainer.Models.TrainerModel;
import PokeTrainer.PokeTrainer.Services.TrainersService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;

@RestController
@RequestMapping("/trainers")
public class TrainerController {

    TrainersService trainersService;

    public TrainerController(TrainersService trainersService) {
        this.trainersService = trainersService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrainerModel> getTrainerByID(@PathVariable int id) {
    TrainerModel trainer = trainersService.getTrainerByID(id);
    return ResponseEntity.ok(trainer);
    }

    @GetMapping
    public ResponseEntity<List<TrainerModel>> getAllTrainer(){
        List<TrainerModel> trainers = trainersService.getAllTrainer();
        return ResponseEntity.ok(trainers);
    }
    @PostMapping
    public ResponseEntity<TrainerModel> createTrainer(@RequestBody TrainerModel trainerBody){
    TrainerModel trainer = trainersService.createTrainer(trainerBody);
    return  ResponseEntity.ok(trainer);
    }
    @PutMapping("/{id}")
    public ResponseEntity<TrainerModel> putTrainer(@RequestBody TrainerModel trainerBody, @PathVariable int id) {
            TrainerModel trainer = trainersService.putTrainer(trainerBody, id);
            return  ResponseEntity.ok(trainer);
    }
    @DeleteMapping("/{id}")
    public String deleteTrainer(@PathVariable int id) {
        trainersService.deleteTrainer(id);

        return "User Deleted Successfully";
    }

}
