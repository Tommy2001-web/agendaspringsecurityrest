package it.prova.agendaspringsecurityrest.repository;

import it.prova.agendaspringsecurityrest.model.Agenda;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface AgendaRepository extends CrudRepository<Agenda, Long> {
    List<Agenda> findByUtenteId(Long utenteId);
}
