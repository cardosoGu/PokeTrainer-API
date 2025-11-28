package PokeTrainer.PokeTrainer.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;
import lombok.Getter;

import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
public class TrainerModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private int age;

    @Transient
    private String favoritePokemonName;

    @ManyToOne
    private PokeModel favoritePokemon;

    public TrainerModel( String name, int age, String favoritePokemonName) {
        this.age = age;
        this.name = name;
        this.favoritePokemonName = favoritePokemonName;
    }
}
