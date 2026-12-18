package com.srss.frontendmahasiswa.exception;

// Dipakai kalau backend menolak permintaan, pesannya diambil dari response Status
public class ServiceException extends RuntimeException {

    public ServiceException(String message) {
        super(message);
    }
}
