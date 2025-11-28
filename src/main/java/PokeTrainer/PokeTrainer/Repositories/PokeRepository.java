package PokeTrainer.PokeTrainer.Repositories;

import PokeTrainer.PokeTrainer.Models.PokeModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PokeRepository extends JpaRepository<PokeModel, Long> {
    Optional<PokeModel> findByPokemonName(String name);
}
