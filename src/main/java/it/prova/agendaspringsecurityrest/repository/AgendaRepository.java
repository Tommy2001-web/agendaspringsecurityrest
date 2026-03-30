package it.prova.agendaspringsecurityrest.repository;

import it.prova.agendaspringsecurityrest.model.Agenda;
import org.springframework.data.repository.CrudRepository;

public interface AgendaRepository extends CrudRepository<Agenda, Long> {
}
