package com.example.pertemuan12copras.model;

public class Alternatif {

    private int id;
    private String nama;
    private double[] kriteria;

    public Alternatif(int id, String nama, double[] kriteria) {
        this.id = id;
        this.nama = nama;
        this.kriteria = kriteria;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public double[] getKriteria() { return kriteria; }
}
