package com.mycompany.mavenproject4.model;

public class NilaiTidakValidException extends Exception {
    public NilaiTidakValidException(String pesan) {
        super(pesan);
    }
}
