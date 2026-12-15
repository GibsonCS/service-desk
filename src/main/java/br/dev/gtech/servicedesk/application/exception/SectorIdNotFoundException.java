package br.dev.gtech.servicedesk.application.exception;

import br.dev.gtech.servicedesk.domain.exception.BusinessException;

public class SectorIdNotFoundException extends BusinessException {
    public SectorIdNotFoundException(String message) {
        super(message);
    }
}
