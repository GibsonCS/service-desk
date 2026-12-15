package br.dev.gtech.servicedesk.application.exception;

import br.dev.gtech.servicedesk.domain.exception.BusinessException;

public class TicketPriorityException extends BusinessException {
    public TicketPriorityException(String message) {
        super(message);
    }
}
