package br.dev.joaquim.ps2.jpa.relationship.controllers;

import br.dev.joaquim.ps2.jpa.relationship.entities.Pokemon;
import br.dev.joaquim.ps2.jpa.relationship.repositories.PokemonRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/pokemons")
public class PokemonController {

  private final PokemonRepository pokemonRepository;

  public PokemonController(PokemonRepository pokemonRepository) {
    this.pokemonRepository = pokemonRepository;
  }

  @GetMapping
  public List<Pokemon> getAllPokemons() {
    return pokemonRepository.findAll();
  }
}
