package com.vantersea.crewcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterCrewSwap with the SQL it would run against vts_charter_crew_swap. */
public final class VTSCharterCrewSwapRepository {
    static final String INSERT_CHARTER_CREW_SWAP = "INSERT INTO vts_charter_crew_swap (id, status, swap_fee, bid_points) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, swap_fee, bid_points FROM vts_charter_crew_swap WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_crew_swap WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_crew_swap SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_crew_swap WHERE id = ?";

    private final Map<String, VTSCharterCrewSwap> rows = new LinkedHashMap<>();
    private final VTSCrewcharterAudit audit;

    public VTSCharterCrewSwapRepository(VTSCrewcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterCrewSwap rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartercrewswap");
    }

    public VTSCharterCrewSwap find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterCrewSwap> findBySwapFeeAtLeast(long min) { return rows.values().stream().filter(r -> r.swapFee() >= min).toList(); }

    public List<VTSCharterCrewSwap> findByBidPointsAtLeast(long min) { return rows.values().stream().filter(r -> r.bidPoints() >= min).toList(); }

    public int size() { return rows.size(); }
}
