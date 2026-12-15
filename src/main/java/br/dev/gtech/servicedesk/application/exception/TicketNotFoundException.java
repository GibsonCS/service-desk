package br.dev.gtech.servicedesk.application.exception;

import br.dev.gtech.servicedesk.domain.exception.NotFoundException;

public class TicketNotFoundException extends NotFoundException {
    public TicketNotFoundException(String message) {
        super(message);
    }
}
