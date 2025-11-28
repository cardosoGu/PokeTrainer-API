package PokeTrainer.PokeTrainer.Services;

import PokeTrainer.PokeTrainer.DTO.PokeApiResponse;
import PokeTrainer.PokeTrainer.Models.PokeModel;
import PokeTrainer.PokeTrainer.Models.TrainerModel;
import PokeTrainer.PokeTrainer.Repositories.PokeRepository;
import PokeTrainer.PokeTrainer.Repositories.TrainerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TrainersService {

    private TrainerRepository trainersRepository;
    private PokeRepository pokeRepository;
    private PokeApiService pokeApiService;

    public TrainersService(TrainerRepository trainersRepository,  PokeRepository pokeRepository,  PokeApiService pokeApiService) {
        this.trainersRepository = trainersRepository;
        this.pokeRepository = pokeRepository;
        this.pokeApiService = pokeApiService;
    }


    public TrainerModel getTrainerByID(int id) {
        Optional<TrainerModel> trainer = trainersRepository.findById(id);
        if(trainer.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User Not Found");
        }
        return trainer.get();
    }
    public List<TrainerModel> getAllTrainer() {
        List<TrainerModel> trainer = trainersRepository.findAll();
        if (trainer.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No trainers found");
        }
        return trainer;
    }
    public TrainerModel createTrainer(TrainerModel trainerBody){
    if(trainerBody == null){
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Please enter a valid Trainer");
    }
    //search in DB to re-use pokemon model
    PokeModel pokemon = getAndSavePokemon(trainerBody.getFavoritePokemonName());

    trainerBody.setFavoritePokemon(pokemon);
    return trainersRepository.save(trainerBody);
   }


    public TrainerModel putTrainer(TrainerModel body, int id) {

        TrainerModel trainerActual = trainersRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Trainer Not Found")
        );
        //search in DB to re-use pokemon model
        PokeModel pokemon = getAndSavePokemon(body.getFavoritePokemonName());

        //sets
        trainerActual.setFavoritePokemonName(body.getFavoritePokemonName());
        trainerActual.setAge(body.getAge());
        trainerActual.setName(body.getName());

        trainerActual.setFavoritePokemon(pokemon);
        return trainersRepository.save(trainerActual);
    }

    public void deleteTrainer(int id) {
    TrainerModel trainerToDelete = trainersRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trainer Not Found"));

    trainersRepository.deleteById(id);
    }

    public PokeModel getAndSavePokemon(String pokemonName) {
        //return pokemon from DB, that includes pokemonName
        return pokeRepository.findByPokemonName(pokemonName)
                .orElseGet(() -> { //if this Pokemon dont exist yet, create a new
                    PokeApiResponse response = pokeApiService.getInfo(pokemonName);
                    if (response == null) {
                        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pokemon doesn't exist");
                    }
                    // transform then pokemonDTO to pokeModel
                    PokeModel newPokemon = new PokeModel();
                    newPokemon.setPokemonName(response.getName());
                    newPokemon.setHeight(response.getHeight());
                    newPokemon.setWeight(response.getWeight());
                    //list of types, stream to get each type name from DTO
                    List<String> types = response.getTypes().stream()
                            .map(t -> t.getType().getName())
                            .collect(Collectors.toList());
                    newPokemon.setPokemonTypes(types);

                    return pokeRepository.save(newPokemon);
                });
    }
}
