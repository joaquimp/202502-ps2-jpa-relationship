package br.dev.joaquim.ps2.jpa.relationship.controllers;

import br.dev.joaquim.ps2.jpa.relationship.entities.Trainer;
import br.dev.joaquim.ps2.jpa.relationship.entities.Pokemon;
import br.dev.joaquim.ps2.jpa.relationship.repositories.TrainerRepository;
import br.dev.joaquim.ps2.jpa.relationship.repositories.PokemonRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/trainers")
public class TrainerController {

  private final TrainerRepository trainerRepository;
  private final PokemonRepository pokemonRepository;

  public TrainerController(TrainerRepository trainerRepository, PokemonRepository pokemonRepository) {
    this.trainerRepository = trainerRepository;
    this.pokemonRepository = pokemonRepository;
  }

  @GetMapping
  public List<Trainer> getAllTrainers() {
    return trainerRepository.findAll();
  }

  @GetMapping("/{id}")
  public ResponseEntity<Trainer> getTrainerById(@PathVariable Long id) {
    var trainer = trainerRepository.findById(id);
    if (trainer.isPresent()) {
      return ResponseEntity.ok(trainer.get());
    }
    return ResponseEntity.notFound().build();
  }

  @PostMapping
  public ResponseEntity<Trainer> createTrainer(@RequestBody Trainer trainer) {
    Trainer saved = trainerRepository.save(trainer);
    return ResponseEntity.status(HttpStatus.CREATED).body(saved);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Trainer> updateTrainer(@PathVariable Long id, @RequestBody Trainer trainerUpdate) {
    var trainer = trainerRepository.findById(id);
    if (trainer.isPresent()) {
      var existingTrainer = trainer.get();
      existingTrainer.setName(trainerUpdate.getName());
      existingTrainer.setHometown(trainerUpdate.getHometown());
      var updated = trainerRepository.save(existingTrainer);
      return ResponseEntity.ok(updated);
    }
    return ResponseEntity.notFound().build();
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteTrainer(@PathVariable Long id) {
    if (trainerRepository.existsById(id)) {
      trainerRepository.deleteById(id);
      return ResponseEntity.noContent().build();
    }
    return ResponseEntity.notFound().build();
  }

  @GetMapping("/{id}/pokemons")
  public ResponseEntity<List<Pokemon>> getTrainerPokemons(@PathVariable Long id) {
    var trainer = trainerRepository.findById(id);
    if (trainer.isPresent()) {
      return ResponseEntity.ok(trainer.get().getPokemons());
    }
    return ResponseEntity.notFound().build();
  }

  @PostMapping("/{id}/pokemons/{pokemonId}")
  public ResponseEntity<Trainer> addPokemonToTrainer(@PathVariable Long id, @PathVariable Long pokemonId) {
    var trainer = trainerRepository.findById(id);
    if (!trainer.isPresent()) {
      return ResponseEntity.notFound().build();
    }

    var pokemon = pokemonRepository.findById(pokemonId);
    if (!pokemon.isPresent()) {
      return ResponseEntity.notFound().build();
    }

    pokemon.get().setTrainer(trainer.get());
    pokemonRepository.save(pokemon.get());
    return ResponseEntity.ok(trainer.get());
  }

  @DeleteMapping("/{id}/pokemons/{pokemonId}")
  public ResponseEntity<Void> removePokemonFromTrainer(@PathVariable Long id, @PathVariable Long pokemonId) {
    var trainer = trainerRepository.findById(id);
    if (!trainer.isPresent()) {
      return ResponseEntity.notFound().build();
    }

    var pokemon = pokemonRepository.findById(pokemonId);
    if (!pokemon.isPresent()) {
      return ResponseEntity.notFound().build();
    }

    if (!pokemon.get().getTrainer().getId().equals(id)) {
      return ResponseEntity.badRequest().build();
    }

    pokemon.get().setTrainer(null);
    pokemonRepository.save(pokemon.get());
    return ResponseEntity.noContent().build();
  }
}
