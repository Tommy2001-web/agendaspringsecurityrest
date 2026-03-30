package it.prova.agendaspringsecurityrest.service;

import it.prova.agendaspringsecurityrest.model.Ruolo;
import it.prova.agendaspringsecurityrest.repository.RuoloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RuoloServiceImpl implements RuoloService {
    @Autowired
    private RuoloRepository ruoloRepository;

    public List<Ruolo> listAll() {
        return (List<Ruolo>) ruoloRepository.findAll();
    }

    public Ruolo caricaSingoloElemento(Long id) {
        return ruoloRepository.findById(id).orElse(null);
    }

    @Transactional
    public void aggiorna(Ruolo ruoloInstance) {
        // TODO Auto-generated method stub

    }

    @Transactional
    public void inserisciNuovo(Ruolo ruoloInstance) {
        ruoloRepository.save(ruoloInstance);
    }

    @Transactional
    public void rimuovi(Long idToRemove) {
        // TODO Auto-generated method stub

    }

    public Ruolo cercaPerDescrizioneECodice(String descrizione, String codice) {
        return ruoloRepository.findByDescrizioneAndCodice(descrizione, codice);
    }
}
