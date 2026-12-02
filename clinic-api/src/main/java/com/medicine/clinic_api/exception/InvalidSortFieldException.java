package com.medicine.clinic_api.exception;

public class InvalidSortFieldException extends BadRequestException {
    public InvalidSortFieldException(String field) {
        super("Invalid sort field: " + field);
    }

}
