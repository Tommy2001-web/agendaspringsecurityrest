package it.prova.agendaspringsecurityrest.service;

import it.prova.agendaspringsecurityrest.model.Agenda;
import it.prova.agendaspringsecurityrest.repository.AgendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgendaServiceImpl implements AgendaService {

    @Autowired
    private AgendaRepository agendaRepository;

    @Override
    public List<Agenda> listAllElements() {
        return (List<Agenda>) agendaRepository.findAll();
    }

    @Override
    public Agenda caricaSingoloElemento(Long id) {
        return agendaRepository.findById(id).orElse(null);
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
