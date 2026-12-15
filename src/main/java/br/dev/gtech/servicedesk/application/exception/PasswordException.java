package br.dev.gtech.servicedesk.application.exception;

import br.dev.gtech.servicedesk.domain.exception.BusinessException;

public class PasswordException extends BusinessException {
    public PasswordException(String message) {
        super(message);
    }
}
