package com.irwin.gastrousus.model;

public class Fakta {

    private FaktaId id;
    private boolean nilai;

    public Fakta(FaktaId id) {
        this.id = id;
        this.nilai = false;
    }

    public FaktaId getId() {
        return id;
    }

    public boolean isTrue() {
        return nilai;
    }

    public void setTrue(boolean nilai) {
        this.nilai = nilai;
    }

    public FaktaType getType() {
        return id.getType();
    }

    public String getNama() {
        return id.getNama();
    }
}