package com.mycompany.mavenproject4.model;

public interface Penilai {
    int NILAI_MIN = 0;
    int NILAI_MAX = 100;

    void beriNilai(Member member, int nilai) throws NilaiTidakValidException;
}
