package br.dev.joaquim.ps2.jpa.relationship.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.FetchType;
import jakarta.persistence.CascadeType;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "pokemons")
public class Pokemon {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  private Integer level;

  // ManyToOne: muitos pokémons para um treinador
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "trainer_id", nullable = false)
  private Trainer trainer;

  // OneToOne: um pokémon tem uma entrada no pokédex
  @OneToOne(mappedBy = "pokemon", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  private PokedexEntry pokedexEntry;

  // ManyToMany: um pokémon pode ter vários tipos
  @ManyToMany(fetch = FetchType.LAZY)
  @JoinTable(
      name = "pokemon_types",
      joinColumns = @JoinColumn(name = "pokemon_id"),
      inverseJoinColumns = @JoinColumn(name = "type_id")
  )
  private List<Type> types;
}
