package br.dev.joaquim.ps2.jpa.relationship.repositories;

import br.dev.joaquim.ps2.jpa.relationship.entities.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrainerRepository extends JpaRepository<Trainer, Long> {
}
