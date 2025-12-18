package dev.marks.minicrm.repository;

import dev.marks.minicrm.model.Contato;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContatoRepository extends JpaRepository<Contato, Long> {
}
