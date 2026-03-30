package it.prova.agendaspringsecurityrest.repository;

import it.prova.agendaspringsecurityrest.model.Ruolo;
import org.springframework.data.repository.CrudRepository;

public interface RuoloRepository extends CrudRepository<Ruolo, Long> {
    Ruolo findByDescrizioneAndCodice(String descrizione, String codice);
}
