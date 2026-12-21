package com.vantersea.crewcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoCrewSwap with the SQL it would run against vts_cargo_crew_swap. */
public final class VTSCargoCrewSwapRepository {
    static final String INSERT_CARGO_CREW_SWAP = "INSERT INTO vts_cargo_crew_swap (id, status, bid_points, swap_fee) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, bid_points, swap_fee FROM vts_cargo_crew_swap WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_crew_swap WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_crew_swap SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_crew_swap WHERE id = ?";

    private final Map<String, VTSCargoCrewSwap> rows = new LinkedHashMap<>();
    private final VTSCrewcargoAudit audit;

    public VTSCargoCrewSwapRepository(VTSCrewcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoCrewSwap rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargocrewswap");
    }

    public VTSCargoCrewSwap find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoCrewSwap> findByBidPointsAtLeast(long min) { return rows.values().stream().filter(r -> r.bidPoints() >= min).toList(); }

    public List<VTSCargoCrewSwap> findBySwapFeeAtLeast(long min) { return rows.values().stream().filter(r -> r.swapFee() >= min).toList(); }

    public int size() { return rows.size(); }
}
