package br.dev.gtech.servicedesk.domain.model;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import br.dev.gtech.servicedesk.domain.enums.TicketPriority;
import br.dev.gtech.servicedesk.domain.enums.TicketStatus;
import br.dev.gtech.servicedesk.domain.exception.TicketStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;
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

        String expectedMessage = "Não é possível alterar prioridade de um ticket cancelado";

        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldNotChangeThePriorityOfAClosedTicket() {
        ticket = Ticket.create(
                TICKET_ID, TITLE, DESCRIPTION, TicketStatus.CONCLUIDO, TicketPriority.BAIXA,
                REQUESTER_ID, SECTOR_ID, null, NOW, null, null,
                null, null);


        var exception = assertThrows(TicketStatusException.class, () ->
                ticket.withChangedPriority(TicketPriority.CRITICA));

        String expectedMessage = "Não é possível alterar prioridade de um ticket concluído";

        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldNotUpdateToEqualsPriority() {
        ticket = Ticket.create(
                TICKET_ID, TITLE, DESCRIPTION, TicketStatus.PENDENTE, TicketPriority.BAIXA,
                REQUESTER_ID, SECTOR_ID, null, NOW, null, null,
                null, null);

        var exception = assertThrows(TicketStatusException.class, () ->
                ticket.withChangedPriority(TicketPriority.BAIXA));

        String expectedMessage = "Ticket já se encontra com o prioridade informada";

        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldUpdateTicketPriority() {
        ticket = Ticket.create(
                TICKET_ID, TITLE, DESCRIPTION, TicketStatus.PENDENTE, TicketPriority.BAIXA,
                REQUESTER_ID, SECTOR_ID, null, NOW, null, null,
                null, null);

        Ticket updatedTicket = ticket.withChangedPriority(TicketPriority.CRITICA);

        assertEquals(TicketPriority.CRITICA, updatedTicket.getPriority());
    }
}