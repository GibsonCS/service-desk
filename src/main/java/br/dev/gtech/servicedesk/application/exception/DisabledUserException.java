package br.dev.gtech.servicedesk.application.exception;

import br.dev.gtech.servicedesk.domain.exception.ConflictException;

public class DisabledUserException extends ConflictException {
    public DisabledUserException(String message) {
        super(message);
    }
}
