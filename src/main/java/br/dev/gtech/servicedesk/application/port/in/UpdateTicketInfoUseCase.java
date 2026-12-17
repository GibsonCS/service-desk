package br.dev.gtech.servicedesk.application.port.in;

import java.util.Optional;
import java.util.UUID;

import br.dev.gtech.servicedesk.domain.model.Ticket;

public interface UpdateTicketInfoUseCase {
    Ticket execute(UUID userId, UUID ticketId, String newTitle, String newDescription);
}
