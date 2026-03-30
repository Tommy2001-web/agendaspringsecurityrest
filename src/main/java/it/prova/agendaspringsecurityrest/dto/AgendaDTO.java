package it.prova.agendaspringsecurityrest.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AgendaDTO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "descrizione")
    @NotBlank(message = "inserire una descrizione valida")
    private String descrizione;

    @Column(name = "data_ora_inizio")
    @NotNull(message = "inserire una data e ora di inizio validi")
    private LocalDateTime dataOraInizio;

    @Column(name = "data_ora_fine")
    @NotNull(message = "inserire una data e ora di fine validi")
    private LocalDateTime dataOraFine;

    @JsonIgnoreProperties(value = {"agende"})
    private UtenteDTO utente;

    public AgendaDTO(String descrizione, LocalDateTime dataOraInizio, LocalDateTime dataOraFine, UtenteDTO utente) {
        this.descrizione = descrizione;
        this.dataOraInizio = dataOraInizio;
        this.dataOraFine = dataOraFine;
        this.utente = utente;
    }

    public AgendaDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public LocalDateTime getDataOraInizio() {
        return dataOraInizio;
    }

    public void setDataOraInizio(LocalDateTime dataOraInizio) {
        this.dataOraInizio = dataOraInizio;
    }

    public LocalDateTime getDataOraFine() {
        return dataOraFine;
    }

    public void setDataOraFine(LocalDateTime dataOraFine) {
        this.dataOraFine = dataOraFine;
    }

    public UtenteDTO getUtente() {
        return utente;
    }

    public void setUtente(UtenteDTO utente) {
        this.utente = utente;
    }
}
