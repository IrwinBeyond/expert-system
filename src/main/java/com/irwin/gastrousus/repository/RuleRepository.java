package com.irwin.gastrousus.repository;

import com.irwin.gastrousus.model.FaktaId;
import com.irwin.gastrousus.model.Rule;

import java.util.ArrayList;
import java.util.List;

public class RuleRepository {

    private List<Rule> rules;

    public RuleRepository() {
        rules = new ArrayList<>();
        init();
    }

    private void init() {

        // 20 ← 1,2,4,5
        rules.add(new Rule(
                List.of(FaktaId.F1, FaktaId.F2, FaktaId.F4, FaktaId.F5),
                FaktaId.F20
        ));

        // 21 ← 4,5,6
        rules.add(new Rule(
                List.of(FaktaId.F4, FaktaId.F5, FaktaId.F6),
                FaktaId.F21
        ));

        // 22 ← 4,7
        rules.add(new Rule(
                List.of(FaktaId.F4, FaktaId.F7),
                FaktaId.F22
        ));

        // 23 ← 4,8,9
        rules.add(new Rule(
                List.of(FaktaId.F4, FaktaId.F8, FaktaId.F9),
                FaktaId.F23
        ));

        // 24 ← 8,10
        rules.add(new Rule(
                List.of(FaktaId.F8, FaktaId.F10),
                FaktaId.F24
        ));

        // 25 ← 4,5,9,1
        rules.add(new Rule(
                List.of(FaktaId.F4, FaktaId.F5, FaktaId.F9, FaktaId.F1),
                FaktaId.F25
        ));

        // 26 ← 4,8,11,12
        rules.add(new Rule(
                List.of(FaktaId.F4, FaktaId.F8, FaktaId.F11, FaktaId.F12),
                FaktaId.F26
        ));

        // 27 ← 4,13
        rules.add(new Rule(
                List.of(FaktaId.F4, FaktaId.F13),
                FaktaId.F27
        ));

        // 28 ← 1,2,3,4,5
        rules.add(new Rule(
                List.of(FaktaId.F1, FaktaId.F2, FaktaId.F3, FaktaId.F4, FaktaId.F5),
                FaktaId.F28
        ));

        // 29 ← 14,15
        rules.add(new Rule(
                List.of(FaktaId.F14, FaktaId.F15),
                FaktaId.F29
        ));

        // 30 ← 14,16
        rules.add(new Rule(
                List.of(FaktaId.F14, FaktaId.F16),
                FaktaId.F30
        ));

        // 31 ← 14,17
        rules.add(new Rule(
                List.of(FaktaId.F14, FaktaId.F17),
                FaktaId.F31
        ));

        // 32 ← 18,19
        rules.add(new Rule(
                List.of(FaktaId.F18, FaktaId.F19),
                FaktaId.F32
        ));

        // =======================
        // RULE OUTPUT (PENYAKIT)
        // =======================

        // F33: Staphylococcus
        rules.add(new Rule(
        List.of(FaktaId.F20, FaktaId.F21, FaktaId.F22, FaktaId.F29),
        FaktaId.F33
        ));

        // F34: Jamur beracun
        rules.add(new Rule(
        List.of(FaktaId.F20, FaktaId.F21, FaktaId.F22, FaktaId.F24, FaktaId.F30),
        FaktaId.F34
        ));

        // F35: Salmonella
        rules.add(new Rule(
        List.of(FaktaId.F20, FaktaId.F21, FaktaId.F22, FaktaId.F25, FaktaId.F26, FaktaId.F29),
        FaktaId.F35
        ));

        // F36: Botulinum
        rules.add(new Rule(
        List.of(FaktaId.F21, FaktaId.F27, FaktaId.F31),
        FaktaId.F36
        ));

        // F37: Campylobacter
        rules.add(new Rule(
        List.of(FaktaId.F28, FaktaId.F22, FaktaId.F25, FaktaId.F32),
        FaktaId.F37
        ));
    }

    public List<Rule> getRules() {
        return rules;
    }
}