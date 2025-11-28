package PokeTrainer.PokeTrainer.Models;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
@Entity
public class PokeModel {
    //name
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String pokemonName;

    //types[].type.name
    @Column(nullable = false)
    @ElementCollection
    private List<String> pokemonTypes;

    //height
    @Column(nullable = false)
    private int height;

    //weight
    @Column(nullable = false)
    private int weight;
}
