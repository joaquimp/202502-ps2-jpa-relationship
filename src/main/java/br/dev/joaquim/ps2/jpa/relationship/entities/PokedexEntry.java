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
import jakarta.persistence.OneToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.FetchType;
import com.fasterxml.jackson.annotation.JsonIgnore;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "pokedex_entries")
public class PokedexEntry {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true)
  private Integer number;

  private String description;

  private Double height;

  private Double weight;

  // OneToOne: uma entrada no pokédex é de um pokémon
  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "pokemon_id", nullable = false, unique = true)
  @JsonIgnore
  private Pokemon pokemon;
}
