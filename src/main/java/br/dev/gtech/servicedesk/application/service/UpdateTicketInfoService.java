package br.dev.gtech.servicedesk.application.service;

import java.util.UUID;

import br.dev.gtech.servicedesk.application.exception.TicketNotFoundException;
import br.dev.gtech.servicedesk.application.exception.UserNotFoundException;
import br.dev.gtech.servicedesk.application.port.in.UpdateTicketInfoUseCase;
import br.dev.gtech.servicedesk.application.port.out.TicketRepositoryPort;
import br.dev.gtech.servicedesk.application.port.out.UserRepositoryPort;
import br.dev.gtech.servicedesk.domain.model.Ticket;

public class UpdateTicketInfoService implements UpdateTicketInfoUseCase {
    private final UserRepositoryPort userRepositoryPort;
    private final TicketRepositoryPort ticketRepositoryPort;

    public UpdateTicketInfoService(
            UserRepositoryPort userRepositoryPort,
            TicketRepositoryPort ticketRepositoryPort
    ) {
        this.userRepositoryPort = userRepositoryPort;
        this.ticketRepositoryPort = ticketRepositoryPort;
    }

    @Override
    public Ticket execute(UUID userId, UUID ticketId, String newTitle, String newDescription) {
        userRepositoryPort.findById(userId).orElseThrow(() ->
                new UserNotFoundException("Solicitante não encontrado"));

        Ticket foundedTicket = ticketRepositoryPort.findById(ticketId).orElseThrow(() ->
                new TicketNotFoundException("Ticket não encontrado"));

        Ticket ticketWithNewTittle = foundedTicket.withChangedTitleAndDescription(newTitle, newDescription);

        ticketRepositoryPort.save(ticketWithNewTittle);

        return ticketWithNewTittle;
    }
}
