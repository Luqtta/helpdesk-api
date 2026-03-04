package com.lucas.helpdesk.ticket;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = service;
    }

    // GET /tickets
    @GetMapping
    public List<Ticket> list() {
        return service.list();
    }

    // GET /tickets/{id}
    @GetMapping("/{id}")
    public Ticket getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // POST /tickets
    @PostMapping
    public Ticket create(@Valid @RequestBody CreateTicketRequest body) {
        return service.create(body);
    }

    // PATCH /tickets/{id}/status
    @PatchMapping("/{id}/status")
    public Ticket updateStatus(
            @PathVariable Long id,
            @RequestBody UpdateTicketStatusRequest body
    ) {
        return service.updateStatus(id, body.getStatus());
    }

    // DELETE /tickets/{id}
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}