package it.prova.agendaspringsecurityrest.service;

import it.prova.agendaspringsecurityrest.model.Agenda;
import it.prova.agendaspringsecurityrest.model.Utente;
import it.prova.agendaspringsecurityrest.repository.AgendaRepository;
import it.prova.agendaspringsecurityrest.web.api.exception.AgendaNotFoundException;
import it.prova.agendaspringsecurityrest.web.api.exception.ForbiddenAccessException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgendaServiceImpl implements AgendaService {

    @Autowired
    private AgendaRepository agendaRepository;

    @Autowired
    private AuthService authService;

    @Override
    public List<Agenda> listAllElements() {
        Utente utente = authService.getUtenteAutenticato();

        if (utente.isAdmin()) {
            return (List<Agenda>) agendaRepository.findAll();
        }

        return agendaRepository.findByUtenteId(utente.getId());
    }

    @Override
    public Agenda caricaSingoloElemento(Long id) {
        Utente utente = authService.getUtenteAutenticato();

        Agenda agenda = agendaRepository.findById(id)
                .orElseThrow(() -> new AgendaNotFoundException("Agenda non trovata"));

        if (!utente.isAdmin() &&
                !agenda.getUtente().getId().equals(utente.getId())) {
            throw new ForbiddenAccessException("Accesso negato: gli user possono consultare solo le proprie agende");
        }

        return agenda;
    }

    @Override
    public Agenda aggiorna(Agenda agendaInstance) {
        return agendaRepository.save(agendaInstance);
    }

    @Override
    public Agenda inserisciNuovo(Agenda agendaInstance) {
        return agendaRepository.save(agendaInstance);
    }

    @Override
    public void rimuovi(Long idToRemove) {
        agendaRepository.deleteById(idToRemove);
    }
}
