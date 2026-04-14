package com.irwin.gastrousus.repository;

import com.irwin.gastrousus.model.Fakta;
import com.irwin.gastrousus.model.FaktaId;

import java.util.HashMap;
import java.util.Map;

public class FaktaRepository {

    private Map<FaktaId, Fakta> faktaMap;

    public FaktaRepository() {
        faktaMap = new HashMap<>();
        init();
    }

    private void init() {
        for (FaktaId id : FaktaId.values()) {
            faktaMap.put(id, new Fakta(id));
        }
    }

    public Fakta get(FaktaId id) {
        return faktaMap.get(id);
    }

    public Map<FaktaId, Fakta> getAll() {
        return faktaMap;
    }
}