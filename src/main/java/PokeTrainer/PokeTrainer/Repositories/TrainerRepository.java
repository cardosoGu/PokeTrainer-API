package PokeTrainer.PokeTrainer.Repositories;

import PokeTrainer.PokeTrainer.Models.TrainerModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrainerRepository extends JpaRepository<TrainerModel, Integer> {
}
