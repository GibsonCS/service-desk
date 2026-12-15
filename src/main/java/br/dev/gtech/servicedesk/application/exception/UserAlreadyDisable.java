package br.dev.gtech.servicedesk.application.exception;

import br.dev.gtech.servicedesk.domain.exception.ConflictException;

public class UserAlreadyDisable extends ConflictException {
    public UserAlreadyDisable(String message) {
        super(message);
    }
}
