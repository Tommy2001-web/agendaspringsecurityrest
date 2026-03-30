package it.prova.agendaspringsecurityrest.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "utente")
public class Utente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "username")
    private String username;
    @Column(name = "password")
    private String password;
    @Column(name = "nome")
    private String nome;
    @Column(name = "cognome")
    private String cognome;
    @Column(name = "email")
    private String email;
    @Column(name = "dateCreated")
    private LocalDate dateCreated;


    @OneToMany(mappedBy = "utente")
    private List<Agenda> agende;
    // se non uso questa annotation viene gestito come un intero
    @Enumerated(EnumType.STRING)
    private StatoUtente stato;

    @ManyToMany
    @JoinTable(name = "utente_ruolo", joinColumns = @JoinColumn(name = "utente_id", referencedColumnName = "ID"), inverseJoinColumns = @JoinColumn(name = "ruolo_id", referencedColumnName = "ID"))
    private Set<Ruolo> ruoli = new HashSet<>(0);

    public Utente() {
    }

    public Utente(String username, String password) {
        super();
        this.username = username;
        this.password = password;
    }

    public Utente(String username, String password, String nome, String cognome, LocalDate dateCreated, List<Agenda> agende) {
        this(username, password);
        this.nome = nome;
        this.cognome = cognome;
        this.dateCreated = dateCreated;
        this.agende = agende;
    }

    public Utente(Long id, String username, String password, String nome, String cognome, String email,
                  LocalDate dateCreated, List<Agenda> agende, StatoUtente stato) {
        this(username, password, nome, cognome, dateCreated,agende);
        this.id = id;
        this.email = email;
        this.stato = stato;
    }

    public Utente(Long id, String username, String password, String nome, String cognome, String email, LocalDate dateCreated, StatoUtente stato) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.dateCreated = dateCreated;
        this.stato = stato;
    }

    public Utente(String username, String password, String nome, String cognome, String email, LocalDate dateCreated, List<Agenda> agende, StatoUtente stato, Set<Ruolo> ruoli) {
        this.username = username;
        this.password = password;
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.dateCreated = dateCreated;
        this.agende = agende;
        this.stato = stato;
        this.ruoli = ruoli;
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

    public Set<Ruolo> getRuoli() {
        return ruoli;
    }

    public void setRuoli(Set<Ruolo> ruoli) {
        this.ruoli = ruoli;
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

    public List<Agenda> getAgende() {
        return agende;
    }

    public void setAgende(List<Agenda> agende) {
        this.agende = agende;
    }

    public boolean isAdmin() {
        for (Ruolo ruoloItem : ruoli) {
            if (ruoloItem.getCodice().equals(Ruolo.ROLE_ADMIN))
                return true;
        }
        return false;
    }

    public boolean isAttivo() {
        return this.stato != null && this.stato.equals(StatoUtente.ATTIVO);
    }

    public boolean isDisabilitato() {
        return this.stato != null && this.stato.equals(StatoUtente.DISABILITATO);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
