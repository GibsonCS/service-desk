package br.dev.gtech.servicedesk.application.exception;

import br.dev.gtech.servicedesk.domain.exception.NotFoundException;

public class UserNotFoundException extends NotFoundException {
    public UserNotFoundException(String message) {
        super(message);
    }
}
