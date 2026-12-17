package br.dev.gtech.servicedesk.application.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import br.dev.gtech.servicedesk.application.exception.TicketNotFoundException;
import br.dev.gtech.servicedesk.application.exception.UserNotFoundException;
import br.dev.gtech.servicedesk.application.port.out.TicketRepositoryPort;
import br.dev.gtech.servicedesk.application.port.out.UserRepositoryPort;
import br.dev.gtech.servicedesk.domain.enums.TicketPriority;
import br.dev.gtech.servicedesk.domain.enums.TicketStatus;
import br.dev.gtech.servicedesk.domain.model.Ticket;
import br.dev.gtech.servicedesk.domain.model.User;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UpdateTicketInfoServiceTest {

    final UUID USERID = UUID.randomUUID();
    final UUID TICKET_ID = UUID.fromString("69a3e0a8-d95b-4bf3-9065-873fc29b7526");
    final String TITLE = "Novo ticket aberto!";
    final String DESCRIPTION = "Solicito reparo na impressora do financeiro";
    final UUID SECTOR_ID = UUID.randomUUID();

    @InjectMocks
    UpdateTicketInfoService updateTicketInfoService;
    @Mock
    private UserRepositoryPort userRepositoryPort;
    @Mock
    private TicketRepositoryPort ticketRepositoryPort;
    @Mock
    private User user;
    @Mock
    private Ticket ticket;

    public Ticket createValidTicket() {
        return new Ticket(TICKET_ID, TITLE, DESCRIPTION, TicketStatus.PENDENTE, TicketPriority.BAIXA,
                USERID, SECTOR_ID, null, Instant.now(), null, null, null,
                null);
    }

    @Test
    void shouldThrowsExceptionIfUserNotFound() {
        when(userRepositoryPort.findById(USERID)).thenReturn(Optional.empty());

        var exception = assertThrows(UserNotFoundException.class, () ->
                updateTicketInfoService.execute(USERID, TICKET_ID, TITLE, DESCRIPTION));

        String expectedMessage = "Solicitante não encontrado";

        assertEquals(expectedMessage, exception.getMessage());

        verify(userRepositoryPort, times(1)).findById(USERID);
    }

    @Test
    void shouldThrowsExceptionIfTicketNotFound() {
        when(userRepositoryPort.findById(USERID)).thenReturn(Optional.of(user));
        when(ticketRepositoryPort.findById(TICKET_ID)).thenReturn(Optional.empty());

        var exception = assertThrows(TicketNotFoundException.class, () ->
                updateTicketInfoService.execute(USERID, TICKET_ID, TITLE, DESCRIPTION));

        String expectedMessage = "Ticket não encontrado";

        assertEquals(expectedMessage, exception.getMessage());

        verify(userRepositoryPort, times(1)).findById(USERID);
        verify(ticketRepositoryPort, times(1)).findById(TICKET_ID);
    }

    @Test
    @DisplayName("Deve alterar o título de um ticket")
    void shouldUpdateTicketTitle() {
        when(userRepositoryPort.findById(USERID)).thenReturn(Optional.of(user));

        Ticket ticket1 = createValidTicket();

        when(ticketRepositoryPort.findById(TICKET_ID)).thenReturn(Optional.of(ticket1));

        String newTitle = "Novo título atribuido!";

        Ticket updatedTicket = updateTicketInfoService.execute(
                USERID, TICKET_ID, newTitle, DESCRIPTION);

        assertEquals(newTitle, updatedTicket.getTitle());

        ArgumentCaptor<Ticket> captor = ArgumentCaptor.forClass(Ticket.class);

        verify(userRepositoryPort, times(1)).findById(USERID);
        verify(ticketRepositoryPort, times(1)).findById(TICKET_ID);
        verify(ticketRepositoryPort, times(1)).save(updatedTicket);

        verify(ticketRepositoryPort).save(captor.capture());
        Ticket savedTicket = captor.getValue();

        assertEquals(newTitle, savedTicket.getTitle());
    }
}