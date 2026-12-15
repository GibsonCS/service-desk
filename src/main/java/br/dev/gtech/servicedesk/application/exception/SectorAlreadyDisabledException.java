package br.dev.gtech.servicedesk.application.exception;

import br.dev.gtech.servicedesk.domain.exception.ConflictException;

public class SectorAlreadyDisabledException extends ConflictException {
    public SectorAlreadyDisabledException(String message) {
        super(message);
    }
}
