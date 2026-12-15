package br.dev.gtech.servicedesk.application.exception;

import br.dev.gtech.servicedesk.domain.exception.ConflictException;

public class UserAlreadyExists extends ConflictException {
    public UserAlreadyExists(String message) {
        super(message);
    }
}
