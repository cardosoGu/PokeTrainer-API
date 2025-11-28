package PokeTrainer.PokeTrainer.Services;

import PokeTrainer.PokeTrainer.DTO.PokeApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PokeApi", url = "https://pokeapi.co/api/v2/pokemon")
public interface PokeApiService {

    @GetMapping("/{pokemonName}")
    PokeApiResponse getInfo(@PathVariable("pokemonName") String pokemonName);

}