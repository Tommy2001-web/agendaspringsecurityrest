package it.prova.agendaspringsecurityrest.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import it.prova.agendaspringsecurityrest.model.Agenda;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AgendaDTO {

    private Long id;

    @NotBlank(message = "inserire una descrizione valida")
    private String descrizione;

    @NotNull(message = "inserire una data e ora di inizio validi")
    private LocalDateTime dataOraInizio;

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

    public AgendaDTO(Long id, String descrizione, LocalDateTime dataOraInizio, LocalDateTime dataOraFine) {
        this.id = id;
        this.descrizione = descrizione;
        this.dataOraInizio = dataOraInizio;
        this.dataOraFine = dataOraFine;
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

    public Agenda buildAgendaModel() {
        Agenda result = new Agenda(this.descrizione, this.dataOraInizio, this.dataOraFine);
        if (this.utente != null)
            result.setUtente(this.utente.buildUtenteModel(true));

        return result;
    }

    public static AgendaDTO buildAgendaDTOFromModel(Agenda agendaModel, boolean includeRegisti) {
        AgendaDTO result = new AgendaDTO(agendaModel.getId(), agendaModel.getDescrizione(), agendaModel.getDataOraInizio(),
                agendaModel.getDataOraFine());

        if (includeRegisti)
            result.setUtente(UtenteDTO.buildUtenteDTOFromModel(agendaModel.getUtente()));

        return result;
    }

    public static List<AgendaDTO> createAgendaDTOListFromModelList(List<Agenda> modelListInput, boolean includeUtenti) {
        return modelListInput.stream().map(agendaEntity -> {
            return AgendaDTO.buildAgendaDTOFromModel(agendaEntity, includeUtenti);
        }).collect(Collectors.toList());
    }

    public static Set<AgendaDTO> createAgendaDTOSetFromModelSet(Set<Agenda> modelListInput, boolean includeUtenti) {
        return modelListInput.stream().map(agendaEntity -> {
            return AgendaDTO.buildAgendaDTOFromModel(agendaEntity, includeUtenti);
        }).collect(Collectors.toSet());
    }
}
