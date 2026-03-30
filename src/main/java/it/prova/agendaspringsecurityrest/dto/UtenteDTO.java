package it.prova.agendaspringsecurityrest.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import it.prova.agendaspringsecurityrest.model.Agenda;
import it.prova.agendaspringsecurityrest.model.Ruolo;
import it.prova.agendaspringsecurityrest.model.StatoUtente;
import it.prova.agendaspringsecurityrest.model.Utente;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class UtenteDTO {

    private Long id;

    @NotBlank(message = "{username.notblank}")
    @Size(min = 3, max = 15, message = "Il valore inserito '${validatedValue}' deve essere lungo tra {min} e {max} caratteri")
    private String username;

    @NotBlank(message = "{password.notblank}")
    @Size(min = 8, max = 15, message = "Il valore inserito deve essere lungo tra {min} e {max} caratteri")
    private String password;

    private String confermaPassword;

    @NotBlank(message = "{nome.notblank}")
    private String nome;

    @NotBlank(message = "{cognome.notblank}")
    private String cognome;

    @NotBlank(message = "{email.notblank}")
    private String email;

    private LocalDate dateCreated;

    private StatoUtente stato;

    private Long[] ruoliIds;

    @JsonIgnoreProperties(value = {"utente"})
    private List<Agenda> agende;

    public UtenteDTO() {
    }

    public UtenteDTO(Long id, String username, String nome, String cognome, StatoUtente stato, List<Agenda> agende) {
        super();
        this.id = id;
        this.username = username;
        this.nome = nome;
        this.cognome = cognome;
        this.stato = stato;
        this.agende = agende;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public LocalDate getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(LocalDate dateCreated) {
        this.dateCreated = dateCreated;
    }

    public StatoUtente getStato() {
        return stato;
    }

    public void setStato(StatoUtente stato) {
        this.stato = stato;
    }

    public String getConfermaPassword() {
        return confermaPassword;
    }

    public void setConfermaPassword(String confermaPassword) {
        this.confermaPassword = confermaPassword;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long[] getRuoliIds() {
        return ruoliIds;
    }

    public void setRuoliIds(Long[] ruoliIds) {
        this.ruoliIds = ruoliIds;
    }

    public List<Agenda> getAgende() {
        return agende;
    }

    public void setAgende(List<Agenda> agende) {
        this.agende = agende;
    }

    public Utente buildUtenteModel(boolean includeIdRoles) {
        Utente result = new Utente(this.id, this.username, this.password, this.nome, this.cognome, this.email,
                this.dateCreated, this.agende, this.stato );
        if (includeIdRoles && ruoliIds != null)
            result.setRuoli(Arrays.asList(ruoliIds).stream().map(id -> new Ruolo(id)).collect(Collectors.toSet()));

        return result;
    }

    // niente password...
    public static UtenteDTO buildUtenteDTOFromModel(Utente utenteModel) {
        UtenteDTO result = new UtenteDTO(utenteModel.getId(), utenteModel.getUsername(), utenteModel.getNome(),
                utenteModel.getCognome(), utenteModel.getStato(), utenteModel.getAgende());

        if (!utenteModel.getRuoli().isEmpty())
            result.ruoliIds = utenteModel.getRuoli().stream().map(r -> r.getId()).collect(Collectors.toList())
                    .toArray(new Long[] {});

        return result;
    }

}
