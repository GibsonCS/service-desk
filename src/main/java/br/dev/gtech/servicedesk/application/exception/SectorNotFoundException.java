package br.dev.gtech.servicedesk.application.exception;

import br.dev.gtech.servicedesk.domain.exception.NotFoundException;

public class SectorNotFoundException extends NotFoundException {
    public SectorNotFoundException(String message) {
        super(message);
    }
}
