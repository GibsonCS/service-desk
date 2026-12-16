package br.dev.gtech.servicedesk.domain.model;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import br.dev.gtech.servicedesk.domain.enums.TicketPriority;
import br.dev.gtech.servicedesk.domain.enums.TicketStatus;
import br.dev.gtech.servicedesk.domain.exception.TicketStatusException;

import static org.junit.jupiter.api.Assertions.assertThrows;

class TicketTest {
    UUID TICKET_ID = UUID.randomUUID();
    String TITLE = "Conserto de impressora";
    String DESCRIPTION = "impressora não está imprimindo colorido";
    UUID SECTOR_ID = UUID.randomUUID();
    UUID REQUESTER_ID = UUID.randomUUID();
    Instant NOW = Instant.now();


    Ticket ticket;

    @Test
    void shouldNotChangePriorityOfTheCanceledTicket() {
        ticket = Ticket.create(
                TICKET_ID, TITLE, DESCRIPTION, TicketStatus.CANCELADO, TicketPriority.BAIXA,
                REQUESTER_ID, SECTOR_ID, null, NOW, null, null,
                null, null);


        var exception = assertThrows(TicketStatusException.class, () ->
                ticket.withChangedPriority(TicketPriority.CRITICA));


    }

}