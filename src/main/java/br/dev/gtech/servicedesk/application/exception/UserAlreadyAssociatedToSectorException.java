package br.dev.gtech.servicedesk.application.exception;

import br.dev.gtech.servicedesk.domain.exception.ConflictException;

public class UserAlreadyAssociatedToSectorException extends ConflictException {
    public UserAlreadyAssociatedToSectorException(String message) {
        super(message);
    }
}
