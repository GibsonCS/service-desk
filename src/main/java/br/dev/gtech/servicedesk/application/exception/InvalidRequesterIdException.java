package br.dev.gtech.servicedesk.application.exception;

import br.dev.gtech.servicedesk.domain.exception.BusinessException;

public class InvalidRequesterIdException extends BusinessException {
    public InvalidRequesterIdException(String message) {
        super(message);
    }
}
