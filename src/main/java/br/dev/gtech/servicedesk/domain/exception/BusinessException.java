package br.dev.gtech.servicedesk.domain.exception;

public abstract class BusinessException extends DomainException {
    protected BusinessException(String message) {
        super(message);
    }
}
