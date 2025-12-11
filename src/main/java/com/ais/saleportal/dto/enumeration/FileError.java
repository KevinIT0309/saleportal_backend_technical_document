package com.ais.saleportal.dto.enumeration;

public enum FileError {

    FILE_CANNOT_BE_EMPTY("File cannot be empty"),
    FILE_IS_NOT_PDF("File is not a PDF file"),
    LOADING_RESOURCE_FAILED("Resource cannot be loaded"),
    FILE_IS_NOT_IMAGE("File is not a valid image file"),
    FILE_METADATA_NOT_EXIST("File metadata does not exist");

    private final String message;

    FileError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

}
