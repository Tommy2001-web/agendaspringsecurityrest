package it.prova.agendaspringsecurityrest.service;

import it.prova.agendaspringsecurityrest.model.Utente;

public interface AuthService {
    Utente getUtenteAutenticato();
}
