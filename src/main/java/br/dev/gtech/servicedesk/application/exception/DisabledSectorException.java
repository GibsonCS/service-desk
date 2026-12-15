package br.dev.gtech.servicedesk.application.exception;

import br.dev.gtech.servicedesk.domain.exception.ConflictException;

public class DisabledSectorException extends ConflictException {
    public DisabledSectorException(String message) {
        super(message);
    }
}
