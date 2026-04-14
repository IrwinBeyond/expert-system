package com.irwin.gastrousus.model;

import java.util.List;

public class Rule {

    private List<FaktaId> kondisi;
    private FaktaId hasil;

    public Rule(List<FaktaId> kondisi, FaktaId hasil) {
        this.kondisi = kondisi;
        this.hasil = hasil;
    }

    public List<FaktaId> getKondisi() {
        return kondisi;
    }

    public FaktaId getHasil() {
        return hasil;
    }
} 