package br.dev.gtech.servicedesk.domain.exception;

public abstract class NotFoundException extends DomainException {
    protected NotFoundException(String message) {
        super(message);
    }
}

