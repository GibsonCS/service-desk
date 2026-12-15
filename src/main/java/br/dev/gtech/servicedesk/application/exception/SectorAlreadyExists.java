package br.dev.gtech.servicedesk.application.exception;

import br.dev.gtech.servicedesk.domain.exception.ConflictException;

public class SectorAlreadyExists extends ConflictException {
    public SectorAlreadyExists(String message) {
        super(message);
    }
}
