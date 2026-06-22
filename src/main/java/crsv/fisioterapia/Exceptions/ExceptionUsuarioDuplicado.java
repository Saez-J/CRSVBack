package crsv.fisioterapia.Exceptions;

import lombok.Getter;

public class ExceptionUsuarioDuplicado extends RuntimeException {
    public ExceptionUsuarioDuplicado(String message) {
        super(message);
    }

    @Getter
    private String campoDuplicado;

    public ExceptionUsuarioDuplicado(String message, String campoDuplicado) {
        super(message);
        this.campoDuplicado = campoDuplicado;
    }
}
