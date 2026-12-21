package com.vantersea.control;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for SlotSwap with the SQL it would run against vts_slot_swap. */
public final class VTSSlotSwapRepository {
    static final String INSERT_SLOT_SWAP = "INSERT INTO vts_slot_swap (id, status, given_min, gained_min, mutual) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, given_min, gained_min, mutual FROM vts_slot_swap WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_slot_swap WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_slot_swap SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_slot_swap WHERE id = ?";

    private final Map<String, VTSSlotSwap> rows = new LinkedHashMap<>();
    private final VTSControlAudit audit;

    public VTSSlotSwapRepository(VTSControlAudit audit) {
        this.audit = audit;
    }

    public void save(VTSSlotSwap rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:slotswap");
    }

    public VTSSlotSwap find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSSlotSwap> findByGivenMinAtLeast(long min) { return rows.values().stream().filter(r -> r.givenMin() >= min).toList(); }

    public List<VTSSlotSwap> findByGainedMinAtLeast(long min) { return rows.values().stream().filter(r -> r.gainedMin() >= min).toList(); }

    public List<VTSSlotSwap> findWithMutual() { return rows.values().stream().filter(r -> r.mutual()).toList(); }

    public int size() { return rows.size(); }
}
