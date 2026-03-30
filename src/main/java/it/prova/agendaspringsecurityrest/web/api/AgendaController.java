package it.prova.agendaspringsecurityrest.web.api;

import it.prova.agendaspringsecurityrest.dto.AgendaDTO;
import it.prova.agendaspringsecurityrest.model.Agenda;
import it.prova.agendaspringsecurityrest.service.AgendaService;
import it.prova.agendaspringsecurityrest.web.api.exception.AgendaNotFoundException;
import it.prova.agendaspringsecurityrest.web.api.exception.IdNotNullForInsertException;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agenda")
public class AgendaController {

    private final AgendaService agendaService;

    public AgendaController(AgendaService agendaService) {
        this.agendaService = agendaService;
    }

    @GetMapping
    public List<AgendaDTO> getAll() {
        return AgendaDTO.createAgendaDTOListFromModelList(agendaService.listAllElements(), true);
    }

    // gli errori di validazione vengono mostrati con 400 Bad Request ma
    // elencandoli grazie al ControllerAdvice
    @PostMapping
    public AgendaDTO createNew(@Valid @RequestBody AgendaDTO agendaInput) {
        if (agendaInput.getId() != null)
            throw new IdNotNullForInsertException("Non è ammesso fornire un id per la creazione");

        Agenda agendaToInsert = agendaInput.buildAgendaModel();

        Agenda agendaInserito = agendaService.inserisciNuovo(agendaToInsert);

        return AgendaDTO.buildAgendaDTOFromModel(agendaInserito, true);
    }

    @GetMapping("/{id}")
    public AgendaDTO findById(@PathVariable(value = "id", required = true) Long id) {
        Agenda agenda = agendaService.caricaSingoloElemento(id);

        if (agenda == null)
            throw new AgendaNotFoundException("Agenda not found con id: " + id);

        return AgendaDTO.buildAgendaDTOFromModel(agenda, true);
    }

    @PutMapping("/{id}")
    public AgendaDTO update(@PathVariable Long id, @Valid @RequestBody AgendaDTO agendaInput) {
        agendaInput.setId(id);
        Agenda agendaAggiornata = agendaService.aggiorna(agendaInput.buildAgendaModel());
        return AgendaDTO.buildAgendaDTOFromModel(agendaAggiornata, true);
    }

    @DeleteMapping("/{id}")
    public void delete (@PathVariable (value = "id", required = true) Long id) {
        agendaService.rimuovi(id);
    }
}
