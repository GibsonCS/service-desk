package br.dev.gtech.servicedesk.domain.model;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import br.dev.gtech.servicedesk.domain.enums.TicketPriority;
import br.dev.gtech.servicedesk.domain.enums.TicketStatus;
import br.dev.gtech.servicedesk.domain.exception.TicketDescriptionException;
import br.dev.gtech.servicedesk.domain.exception.TicketStatusException;
import br.dev.gtech.servicedesk.domain.exception.TicketTitleException;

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

    @Test
    void shouldNotUpdateTicketWithoutTitle() {
        ticket = Ticket.create(
                TICKET_ID, TITLE, DESCRIPTION, TicketStatus.PENDENTE, TicketPriority.BAIXA,
                REQUESTER_ID, SECTOR_ID, null, NOW, null, null,
                null, null);

        String expectedMessage = "Título do tícket não pode ser nullo ou vazio!";
        var exception = assertThrows(TicketTitleException.class, () ->
                ticket.withChangedTitleAndDescription("", DESCRIPTION));

        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldNotUpdateTicketWithLessTenCharacters() {
        ticket = Ticket.create(
                TICKET_ID, TITLE, DESCRIPTION, TicketStatus.PENDENTE, TicketPriority.BAIXA,
                REQUESTER_ID, SECTOR_ID, null, NOW, null, null,
                null, null);

        String expectedMessage = "O titulo deve ter no mínimo 10 caracteres";
        var exception = assertThrows(TicketTitleException.class, () ->
                ticket.withChangedTitleAndDescription("aaaaaaaaa", DESCRIPTION));

        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldNotUpdateTicketWithoutDescription() {
        ticket = Ticket.create(
                TICKET_ID, TITLE, DESCRIPTION, TicketStatus.PENDENTE, TicketPriority.BAIXA,
                REQUESTER_ID, SECTOR_ID, null, NOW, null, null,
                null, null);

        String newTitle = "New title!!";

        var exception = assertThrows(TicketDescriptionException.class, () ->
                ticket.withChangedTitleAndDescription(newTitle, ""));

        String expectedMessage = "Descrição do tícket não pode ser nulla ou vazia!";

        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldUpdateTicketTitle() {
        ticket = Ticket.create(
                TICKET_ID, TITLE, DESCRIPTION, TicketStatus.PENDENTE, TicketPriority.BAIXA,
                REQUESTER_ID, SECTOR_ID, null, NOW, null, null,
                null, null);

        String newTitle = "New title!!";

        Ticket updatedTicket = ticket.withChangedTitleAndDescription(newTitle, DESCRIPTION);

        assertEquals(newTitle, updatedTicket.getTitle());
    }

}