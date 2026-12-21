package com.vantersea.controlcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoSlotSwap with the SQL it would run against vts_cargo_slot_swap. */
public final class VTSCargoSlotSwapRepository {
    static final String INSERT_CARGO_SLOT_SWAP = "INSERT INTO vts_cargo_slot_swap (id, status, mutual, given_min, gained_min) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, mutual, given_min, gained_min FROM vts_cargo_slot_swap WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_slot_swap WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_slot_swap SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_slot_swap WHERE id = ?";

    private final Map<String, VTSCargoSlotSwap> rows = new LinkedHashMap<>();
    private final VTSControlcargoAudit audit;

    public VTSCargoSlotSwapRepository(VTSControlcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoSlotSwap rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoslotswap");
    }

    public VTSCargoSlotSwap find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoSlotSwap> findWithMutual() { return rows.values().stream().filter(r -> r.mutual()).toList(); }

    public List<VTSCargoSlotSwap> findByGivenMinAtLeast(long min) { return rows.values().stream().filter(r -> r.givenMin() >= min).toList(); }

    public List<VTSCargoSlotSwap> findByGainedMinAtLeast(long min) { return rows.values().stream().filter(r -> r.gainedMin() >= min).toList(); }

    public int size() { return rows.size(); }
}
