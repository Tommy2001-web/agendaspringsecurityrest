package it.prova.agendaspringsecurityrest.service;

import it.prova.agendaspringsecurityrest.model.Agenda;
import it.prova.agendaspringsecurityrest.model.Utente;
import it.prova.agendaspringsecurityrest.repository.AgendaRepository;
import it.prova.agendaspringsecurityrest.repository.UtenteRepository;
import it.prova.agendaspringsecurityrest.web.api.exception.AgendaNotFoundException;
import it.prova.agendaspringsecurityrest.web.api.exception.ForbiddenAccessException;
import it.prova.agendaspringsecurityrest.web.api.exception.UtenteNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgendaServiceImpl implements AgendaService {

    @Autowired
    private AgendaRepository agendaRepository;

    @Autowired
    private UtenteRepository utenteRepository;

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
        Agenda agendaEsistente = caricaSingoloElemento(agendaInstance.getId());

        agendaEsistente.setDescrizione(agendaInstance.getDescrizione());
        agendaEsistente.setDataOraInizio(agendaInstance.getDataOraInizio());
        agendaEsistente.setDataOraFine(agendaInstance.getDataOraFine());

        return agendaRepository.save(agendaEsistente);
    }

    @Override
    public Agenda inserisciNuovo(Agenda agendaInstance) {

        Utente utenteAutenticato = authService.getUtenteAutenticato();

        // Se l'utente NON è admin, deve inserire solo per se stesso
        if (!utenteAutenticato.isAdmin()) {
            if (!agendaInstance.getUtente().getId().equals(utenteAutenticato.getId())) {
                throw new ForbiddenAccessException(
                        "Accesso negato: non puoi inserire un'agenda per un altro utente"
                );
            }
        } else {
            // Admin può inserire per chiunque
            Utente utente = utenteRepository.findById(agendaInstance.getUtente().getId())
                    .orElseThrow(() -> new UtenteNotFoundException("Utente non trovato"));
            agendaInstance.setUtente(utente);
        }

        return agendaRepository.save(agendaInstance);
    }

    @Override
    public void rimuovi(Long idToRemove) {

        Utente utenteAutenticato = authService.getUtenteAutenticato();
        Agenda agendaInstance = agendaRepository.findById(idToRemove).orElseThrow(() -> new AgendaNotFoundException("agenda da eliminare non presente sul db"));

        // Se l'utente NON è admin, deve eliminare solo per se stesso
        if (!utenteAutenticato.isAdmin()) {
            if (!agendaInstance.getUtente().getId().equals(utenteAutenticato.getId())) {
                throw new ForbiddenAccessException(
                        "Accesso negato: non puoi eliminare l'agenda di un altro utente"
                );
            }
        } else {
            // Admin può eliminare per chiunque
            utenteRepository.findById(agendaInstance.getUtente().getId())
                .orElseThrow(() -> new UtenteNotFoundException("Utente non trovato"));

        }
        agendaRepository.deleteById(idToRemove);
    }
}
