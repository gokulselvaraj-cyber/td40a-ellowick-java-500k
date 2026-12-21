package com.vantersea.controlcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterSlotSwap with the SQL it would run against vts_charter_slot_swap. */
public final class VTSCharterSlotSwapRepository {
    static final String INSERT_CHARTER_SLOT_SWAP = "INSERT INTO vts_charter_slot_swap (id, status, gained_min, mutual) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, gained_min, mutual FROM vts_charter_slot_swap WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_slot_swap WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_slot_swap SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_slot_swap WHERE id = ?";

    private final Map<String, VTSCharterSlotSwap> rows = new LinkedHashMap<>();
    private final VTSControlcharterAudit audit;

    public VTSCharterSlotSwapRepository(VTSControlcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterSlotSwap rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterslotswap");
    }

    public VTSCharterSlotSwap find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterSlotSwap> findByGainedMinAtLeast(long min) { return rows.values().stream().filter(r -> r.gainedMin() >= min).toList(); }

    public List<VTSCharterSlotSwap> findWithMutual() { return rows.values().stream().filter(r -> r.mutual()).toList(); }

    public int size() { return rows.size(); }
}
