package br.dev.joaquim.ps2.jpa.relationship;

import br.dev.joaquim.ps2.jpa.relationship.entities.Trainer;
import br.dev.joaquim.ps2.jpa.relationship.entities.Pokemon;
import br.dev.joaquim.ps2.jpa.relationship.entities.PokedexEntry;
import br.dev.joaquim.ps2.jpa.relationship.entities.Type;
import br.dev.joaquim.ps2.jpa.relationship.repositories.TrainerRepository;
import br.dev.joaquim.ps2.jpa.relationship.repositories.PokemonRepository;
import br.dev.joaquim.ps2.jpa.relationship.repositories.TypeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Component
public class DataLoader implements CommandLineRunner {

  private final TrainerRepository trainerRepository;
  private final PokemonRepository pokemonRepository;
  private final TypeRepository typeRepository;

  public DataLoader(TrainerRepository trainerRepository, PokemonRepository pokemonRepository,
      TypeRepository typeRepository) {
    this.trainerRepository = trainerRepository;
    this.pokemonRepository = pokemonRepository;
    this.typeRepository = typeRepository;
  }

  @Override
  public void run(String... args) throws Exception {
    // Criar tipos
    Type fireType = new Type();
    fireType.setName("Fire");

    Type waterType = new Type();
    waterType.setName("Water");

    Type grassType = new Type();
    grassType.setName("Grass");

    Type flyingType = new Type();
    flyingType.setName("Flying");

    Type electricType = new Type();
    electricType.setName("Electric");

    // Criar treinador Ash
    Trainer ash = new Trainer();
    ash.setName("Ash");
    ash.setHometown("Pallet Town");

    // Criar Pikachu (Electric)
    Pokemon pikachu = new Pokemon();
    pikachu.setName("Pikachu");
    pikachu.setLevel(25);
    pikachu.setTrainer(ash);
    pikachu.setTypes(Arrays.asList(electricType));

    PokedexEntry pikachuEntry = new PokedexEntry();
    pikachuEntry.setNumber(25);
    pikachuEntry.setDescription("When several of these Pokémon gather, their electricity can add and cause lightning storms.");
    pikachuEntry.setHeight(0.4);
    pikachuEntry.setWeight(6.0);
    pikachuEntry.setPokemon(pikachu);
    pikachu.setPokedexEntry(pikachuEntry);

    // Criar Charizard (Fire + Flying)
    Pokemon charizard = new Pokemon();
    charizard.setName("Charizard");
    charizard.setLevel(50);
    charizard.setTrainer(ash);
    charizard.setTypes(Arrays.asList(fireType, flyingType));

    PokedexEntry charizardEntry = new PokedexEntry();
    charizardEntry.setNumber(6);
    charizardEntry.setDescription("It spits fire that is hot enough to melt boulders. It may cause forest fires by blowing embers from its mouth.");
    charizardEntry.setHeight(1.7);
    charizardEntry.setWeight(90.5);
    charizardEntry.setPokemon(charizard);
    charizard.setPokedexEntry(charizardEntry);

    ash.setPokemons(Arrays.asList(pikachu, charizard));

    // Criar treinador Misty
    Trainer misty = new Trainer();
    misty.setName("Misty");
    misty.setHometown("Cerulean City");

    // Criar Starmie (Water)
    Pokemon starmie = new Pokemon();
    starmie.setName("Starmie");
    starmie.setLevel(30);
    starmie.setTrainer(misty);
    starmie.setTypes(Arrays.asList(waterType));

    PokedexEntry starmieEntry = new PokedexEntry();
    starmieEntry.setNumber(121);
    starmieEntry.setDescription("It swims by rotating its star-shaped body as if it were a propeller. The faster the vergence of its core, the farther it can swim.");
    starmieEntry.setHeight(1.1);
    starmieEntry.setWeight(80.0);
    starmieEntry.setPokemon(starmie);
    starmie.setPokedexEntry(starmieEntry);

    // Criar Psyduck (Water)
    Pokemon psyduck = new Pokemon();
    psyduck.setName("Psyduck");
    psyduck.setLevel(18);
    psyduck.setTrainer(misty);
    psyduck.setTypes(Arrays.asList(waterType));

    PokedexEntry psyduckEntry = new PokedexEntry();
    psyduckEntry.setNumber(54);
    psyduckEntry.setDescription("While it is sleeping, it is said to remain still in the same pose for days on end. It seems to do so because it is dreaming.");
    psyduckEntry.setHeight(0.8);
    psyduckEntry.setWeight(19.6);
    psyduckEntry.setPokemon(psyduck);
    psyduck.setPokedexEntry(psyduckEntry);

    misty.setPokemons(Arrays.asList(starmie, psyduck));

    // Salvar tipos ANTES de pokémons (para evitar TransientObjectException)
    typeRepository.saveAll(Arrays.asList(fireType, waterType, grassType, flyingType, electricType));

    // Salvar dados
    trainerRepository.saveAll(Arrays.asList(ash, misty));
    pokemonRepository.saveAll(Arrays.asList(pikachu, charizard, starmie, psyduck));

    System.out.println("✅ Dados de exemplo carregados com sucesso!");
  }
}
