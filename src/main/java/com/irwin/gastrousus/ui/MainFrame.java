package com.irwin.gastrousus.ui;

import com.irwin.gastrousus.model.Fakta;
import com.irwin.gastrousus.model.FaktaId;
import com.irwin.gastrousus.model.FaktaType;
import com.irwin.gastrousus.repository.FaktaRepository;
import com.irwin.gastrousus.repository.RuleRepository;
import com.irwin.gastrousus.service.ForwardChainingService;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class MainFrame extends JFrame {

    private FaktaRepository faktaRepo;
    private RuleRepository ruleRepo;
    private ForwardChainingService service;

    private Map<FaktaId, JCheckBox> checkboxMap;
    private JTextArea resultArea;

    public MainFrame() {
        faktaRepo = new FaktaRepository();
        ruleRepo = new RuleRepository();
        service = new ForwardChainingService(faktaRepo, ruleRepo);

        checkboxMap = new HashMap<>();

        setTitle("Sistem Pakar Gastrointestinal");
        setSize(600, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        initUI();
    }

    private void initUI() {

        JPanel panelGejala = new JPanel();
        panelGejala.setLayout(new BoxLayout(panelGejala, BoxLayout.Y_AXIS));

        // ======================
        // Helper function
        // ======================
        java.util.function.Function<String, JPanel> createGroup = (title) -> {
            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBorder(BorderFactory.createTitledBorder(title));
            return panel;
        };

        // ======================
        // Buat grup
        // ======================
        JPanel pencernaan = createGroup.apply("Gejala Pencernaan");
        JPanel umum = createGroup.apply("Gejala Umum");
        JPanel fisik = createGroup.apply("Kondisi Fisik");
        JPanel konsumsi = createGroup.apply("Riwayat Konsumsi");

        // ======================
        // Assign checkbox ke grup
        // ======================
        for (FaktaId id : FaktaId.values()) {
            if (id.getType() == FaktaType.INPUT) {

                JCheckBox cb = new JCheckBox(id.getId() + ". " + id.getNama());
                checkboxMap.put(id, cb);

                switch (id) {
                    case F1, F2, F3, F7 -> pencernaan.add(cb);
                    case F4, F5, F6, F9, F10, F11 -> umum.add(cb);
                    case F8, F12, F13 -> fisik.add(cb);
                    case F14, F15, F16, F17, F18, F19 -> konsumsi.add(cb);
                    default -> {
                        // tidak perlu apa-apa (ignore non-input)
                    }
                }
            }
        }

        // ======================
        // Tambahkan ke panel utama
        // ======================
        panelGejala.add(pencernaan);
        panelGejala.add(umum);
        panelGejala.add(fisik);
        panelGejala.add(konsumsi);

        JButton btnDiagnosa = new JButton("Diagnosa");
        JButton btnReset = new JButton("Reset");

        resultArea = new JTextArea();
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setEditable(false);

        btnDiagnosa.addActionListener(e -> prosesDiagnosa());
        btnReset.addActionListener(e -> resetForm());

        JPanel panelButton = new JPanel();
        panelButton.setLayout(new FlowLayout(FlowLayout.CENTER));

        panelButton.add(btnDiagnosa);
        panelButton.add(btnReset);

        add(panelButton, BorderLayout.SOUTH);

        JScrollPane gejalaScroll = new JScrollPane(panelGejala);
        JScrollPane resultScroll = new JScrollPane(resultArea);

        // Split: atas = gejala, bawah = hasil
        JSplitPane splitPane = new JSplitPane(
            JSplitPane.VERTICAL_SPLIT,
            gejalaScroll,
            resultScroll
        );

        // Atur proporsi awal
        splitPane.setDividerLocation(350);
        splitPane.setResizeWeight(0.7);

        // Tambahkan ke frame
        add(splitPane, BorderLayout.CENTER);
        add(panelButton, BorderLayout.SOUTH);
    }

    private void prosesDiagnosa() {
        // ======================
        // VALIDASI INPUT
        // ======================
        boolean adaInput = false;

        for (JCheckBox cb : checkboxMap.values()) {
            if (cb.isSelected()) {
                adaInput = true;
                break;
            }
        }

        if (!adaInput) {
            JOptionPane.showMessageDialog(
                    this,
                    "Silakan pilih minimal satu gejala terlebih dahulu.",
                    "Validasi Input",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Reset semua fakta
        for (Fakta f : faktaRepo.getAll().values()) {
            f.setTrue(false);
        }

        // Set fakta input berdasarkan checkbox
        for (Map.Entry<FaktaId, JCheckBox> entry : checkboxMap.entrySet()) {
            if (entry.getValue().isSelected()) {
                faktaRepo.get(entry.getKey()).setTrue(true);
            }
        }

        // Jalankan inferensi
        service.infer();

        // Ambil hasil
        StringBuilder hasil = new StringBuilder();

        // ======================
        // 1. HASIL DIAGNOSA
        // ======================
        hasil.append("=== HASIL DIAGNOSA ===\n");

        boolean ditemukan = false;

        for (Fakta f : faktaRepo.getAll().values()) {
            if (f.getType() == FaktaType.OUTPUT && f.isTrue()) {
                hasil.append("✔ ").append(f.getNama()).append("\n");
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            hasil.append("Tidak ditemukan diagnosis.\n");
        }

        // ======================
        // 2. FAKTA INPUT AKTIF
        // ======================
        hasil.append("\n=== GEJALA YANG DIPILIH ===\n");

        for (Map.Entry<FaktaId, JCheckBox> entry : checkboxMap.entrySet()) {
            if (entry.getValue().isSelected()) {
                hasil.append(entry.getKey().getId())
                        .append(". ")
                        .append(entry.getKey().getNama())
                        .append("\n");
            }
        }

        // ======================
        // 3. FAKTA INFERENSI (DEBUG / PENJELASAN)
        // ======================
        hasil.append("\n=== FAKTA HASIL INFERENSI ===\n");

        for (Fakta f : faktaRepo.getAll().values()) {
            if (f.getType() == FaktaType.INTERMEDIATE && f.isTrue()) {
                hasil.append(f.getId().getId())
                        .append(". ")
                        .append(f.getNama())
                        .append("\n");
            }
        }

        resultArea.setText(hasil.toString());
        resultArea.setCaretPosition(0);
    }
    
    private void resetForm() {
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin mereset semua input?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // 1. Uncheck semua checkbox
        for (JCheckBox cb : checkboxMap.values()) {
            cb.setSelected(false);
        }

        // 2. Reset semua fakta
        for (Fakta f : faktaRepo.getAll().values()) {
            f.setTrue(false);
        }

        // 3. Kosongkan hasil
        resultArea.setText("");

        // 4. Fokus kembali ke atas
        resultArea.setCaretPosition(0);
    }
}