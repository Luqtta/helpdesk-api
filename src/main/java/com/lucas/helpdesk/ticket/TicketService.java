package com.lucas.helpdesk.ticket;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;

@Service
public class TicketService {

    private final TicketRepository repo;

    public TicketService(TicketRepository repo) {
        this.repo = repo;
    }

    public List<Ticket> list() {
        return repo.findAll();
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket nao encontrado");
        }
        repo.deleteById(id);
    }

    public Ticket getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket nao encontrado"));
    }

    public Ticket create(CreateTicketRequest body) {
        Ticket ticket = new Ticket(
                body.getTitle(),
                body.getDescription(),
                TicketStatus.OPEN,
                Instant.now()
        );

        return repo.save(ticket);
    }

    public Ticket updateStatus(Long id, String status) {
        Ticket ticket = getById(id);

        TicketStatus newStatus;
        try {
            newStatus = TicketStatus.valueOf(status);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Status invalido. Use: OPEN, IN_PROGRESS, RESOLVED, CLOSED"
            );
        }

        ticket.setStatus(newStatus);
        return repo.save(ticket);
    }
}