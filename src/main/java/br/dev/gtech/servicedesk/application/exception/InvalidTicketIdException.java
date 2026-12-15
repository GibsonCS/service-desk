package br.dev.gtech.servicedesk.application.exception;

import br.dev.gtech.servicedesk.domain.exception.BusinessException;

public class InvalidTicketIdException extends BusinessException {
    public InvalidTicketIdException(String message) {
        super(message);
    }
}
