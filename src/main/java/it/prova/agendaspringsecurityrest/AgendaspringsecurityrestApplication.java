package it.prova.agendaspringsecurityrest;

import it.prova.agendaspringsecurityrest.model.*;
import it.prova.agendaspringsecurityrest.repository.AgendaRepository;
import it.prova.agendaspringsecurityrest.repository.RuoloRepository;
import it.prova.agendaspringsecurityrest.repository.UtenteRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Set;

@SpringBootApplication
public class AgendaspringsecurityrestApplication {

	public static void main(String[] args) {
		SpringApplication.run(AgendaspringsecurityrestApplication.class, args);
	}

	@Bean
	public CommandLineRunner initDatabase(
			RuoloRepository ruoloRepository,
			UtenteRepository utenteRepository,
			AgendaRepository agendaRepository,
			PasswordEncoder passwordEncoder) {

		return (args) -> {

			// ---------------- RUOLI ----------------
			Ruolo adminRole = new Ruolo("Amministratore", Ruolo.ROLE_ADMIN);
			Ruolo userRole = new Ruolo("Utente", Ruolo.ROLE_CLASSIC_USER);

			ruoloRepository.saveAll(Arrays.asList(adminRole, userRole));

			// ---------------- UTENTI ----------------
			Utente admin = new Utente();
			admin.setUsername("admin");
			admin.setPassword(passwordEncoder.encode("admin123"));
			admin.setNome("Mario");
			admin.setCognome("Rossi");
			admin.setEmail("admin@test.it");
			admin.setDateCreated(LocalDate.now());
			admin.setStato(StatoUtente.ATTIVO);
			admin.setRuoli(Set.of(adminRole));

			Utente user = new Utente();
			user.setUsername("user");
			user.setPassword(passwordEncoder.encode("user12345"));
			user.setNome("Luigi");
			user.setCognome("Verdi");
			user.setEmail("user@test.it");
			user.setDateCreated(LocalDate.now());
			user.setStato(StatoUtente.ATTIVO);
			user.setRuoli(Set.of(userRole));

			utenteRepository.save(admin);
			utenteRepository.save(user);

			// ---------------- AGENDE ----------------
			Agenda agenda1 = new Agenda(
					"Riunione progetto",
					LocalDateTime.now().plusDays(1),
					LocalDateTime.now().plusDays(1).plusHours(2),
					user
			);

			Agenda agenda2 = new Agenda(
					"Dentista",
					LocalDateTime.now().plusDays(2),
					LocalDateTime.now().plusDays(2).plusHours(1),
					user
			);

			Agenda agenda3 = new Agenda(
					"Meeting admin",
					LocalDateTime.now().plusDays(1),
					LocalDateTime.now().plusDays(1).plusHours(3),
					admin
			);

			Agenda agenda4 = new Agenda(
					"Cena a lume di candela",
					LocalDateTime.now().plusDays(1),
					LocalDateTime.now().plusDays(1).plusHours(4),
					admin
			);

			agendaRepository.saveAll(Arrays.asList(agenda1, agenda2, agenda3, agenda4));

			System.out.println("=== DATI MOCK INSERITI ===");
		};
	}
}