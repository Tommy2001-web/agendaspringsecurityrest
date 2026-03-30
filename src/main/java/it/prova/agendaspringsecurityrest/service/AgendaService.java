package it.prova.agendaspringsecurityrest.service;

import it.prova.agendaspringsecurityrest.model.Agenda;

import java.util.List;

public interface AgendaService {

    List<Agenda> listAllElements();

    Agenda caricaSingoloElemento(Long id);
    
    Agenda aggiorna(Agenda agendaInstance);

    Agenda inserisciNuovo(Agenda agendaInstance);

    void rimuovi(Long idToRemove);
}
