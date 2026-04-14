package com.irwin.gastrousus.service;

import com.irwin.gastrousus.model.Fakta;
import com.irwin.gastrousus.model.FaktaId;
import com.irwin.gastrousus.model.Rule;
import com.irwin.gastrousus.repository.FaktaRepository;
import com.irwin.gastrousus.repository.RuleRepository;

public class ForwardChainingService {

    private FaktaRepository faktaRepo;
    private RuleRepository ruleRepo;

    public ForwardChainingService(FaktaRepository faktaRepo, RuleRepository ruleRepo) {
        this.faktaRepo = faktaRepo;
        this.ruleRepo = ruleRepo;
    }

    public void infer() {
        boolean changed;

        do {
            changed = false;

            for (Rule rule : ruleRepo.getRules()) {

                if (isKondisiTerpenuhi(rule)) {

                    Fakta hasil = faktaRepo.get(rule.getHasil());

                    if (!hasil.isTrue()) {
                        hasil.setTrue(true);
                        changed = true;
                    }
                }
            }

        } while (changed);
    }

    private boolean isKondisiTerpenuhi(Rule rule) {

        for (FaktaId kondisi : rule.getKondisi()) {
            if (!faktaRepo.get(kondisi).isTrue()) {
                return false;
            }
        }

        return true;
    }
}