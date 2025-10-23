package br.dev.joaquim.ps2.jpa.relationship.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.dev.joaquim.ps2.jpa.relationship.entities.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long> {
  Admin findByUsername(String username);
}
