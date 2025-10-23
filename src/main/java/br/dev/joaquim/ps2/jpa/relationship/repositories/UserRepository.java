package br.dev.joaquim.ps2.jpa.relationship.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.dev.joaquim.ps2.jpa.relationship.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
  User findByUsername(String username);
}
