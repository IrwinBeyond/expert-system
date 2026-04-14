package com.irwin.gastrousus.model;

public enum FaktaId {

    // INPUT (1–19)
    F1(1, "BAB > 2 kali", FaktaType.INPUT),
    F2(2, "Berak encer", FaktaType.INPUT),
    F3(3, "Berak berdarah", FaktaType.INPUT),
    F4(4, "Lesu tidak bergairah", FaktaType.INPUT),
    F5(5, "Tidak selera makan", FaktaType.INPUT),
    F6(6, "Mual & muntah >1 kali", FaktaType.INPUT),
    F7(7, "Sakit perut", FaktaType.INPUT),
    F8(8, "Tekanan darah rendah", FaktaType.INPUT),
    F9(9, "Pusing", FaktaType.INPUT),
    F10(10, "Pingsan", FaktaType.INPUT),
    F11(11, "Suhu badan tinggi", FaktaType.INPUT),
    F12(12, "Luka bagian tertentu", FaktaType.INPUT),
    F13(13, "Tidak bisa menggerakkan anggota badan", FaktaType.INPUT),
    F14(14, "Memakan sesuatu", FaktaType.INPUT),
    F15(15, "Memakan daging", FaktaType.INPUT),
    F16(16, "Memakan jamur", FaktaType.INPUT),
    F17(17, "Memakan makanan kaleng", FaktaType.INPUT),
    F18(18, "Membeli susu", FaktaType.INPUT),
    F19(19, "Meminum susu", FaktaType.INPUT),

    // INTERMEDIATE (20–32)
    F20(20, "Mencret", FaktaType.INTERMEDIATE),
    F21(21, "Muntah", FaktaType.INTERMEDIATE),
    F22(22, "Sakit perut (hasil)", FaktaType.INTERMEDIATE),
    F23(23, "Darah rendah", FaktaType.INTERMEDIATE),
    F24(24, "Koma", FaktaType.INTERMEDIATE),
    F25(25, "Demam", FaktaType.INTERMEDIATE),
    F26(26, "Septicaemia", FaktaType.INTERMEDIATE),
    F27(27, "Lumpuh", FaktaType.INTERMEDIATE),
    F28(28, "Mencret berdarah", FaktaType.INTERMEDIATE),
    F29(29, "Makan daging (valid)", FaktaType.INTERMEDIATE),
    F30(30, "Makan jamur (valid)", FaktaType.INTERMEDIATE),
    F31(31, "Makan makanan kaleng (valid)", FaktaType.INTERMEDIATE),
    F32(32, "Minum susu (valid)", FaktaType.INTERMEDIATE),

    // OUTPUT (33–37)
    F33(33, "Keracunan Staphylococcus aureus", FaktaType.OUTPUT),
    F34(34, "Keracunan Jamur Beracun", FaktaType.OUTPUT),
    F35(35, "Keracunan Salmonellae", FaktaType.OUTPUT),
    F36(36, "Keracunan Clostridium botulinum", FaktaType.OUTPUT),
    F37(37, "Keracunan Campylobacter", FaktaType.OUTPUT);

    private final int id;
    private final String nama;
    private final FaktaType type;

    FaktaId(int id, String nama, FaktaType type) {
        this.id = id;
        this.nama = nama;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public FaktaType getType() {
        return type;
    }
}