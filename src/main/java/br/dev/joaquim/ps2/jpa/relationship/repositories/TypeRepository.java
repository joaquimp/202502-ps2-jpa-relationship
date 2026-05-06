package br.dev.joaquim.ps2.jpa.relationship.repositories;

import br.dev.joaquim.ps2.jpa.relationship.entities.Type;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TypeRepository extends JpaRepository<Type, Long> {
}
