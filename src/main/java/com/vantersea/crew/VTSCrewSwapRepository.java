package com.vantersea.crew;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CrewSwap with the SQL it would run against vts_crew_swap. */
public final class VTSCrewSwapRepository {
    static final String INSERT_CREW_SWAP = "INSERT INTO vts_crew_swap (id, status, swap_fee, notice, bid_points) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, swap_fee, notice, bid_points FROM vts_crew_swap WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_crew_swap WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_crew_swap SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_crew_swap WHERE id = ?";

    private final Map<String, VTSCrewSwap> rows = new LinkedHashMap<>();
    private final VTSCrewAudit audit;

    public VTSCrewSwapRepository(VTSCrewAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCrewSwap rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:crewswap");
    }

    public VTSCrewSwap find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCrewSwap> findBySwapFeeAtLeast(long min) { return rows.values().stream().filter(r -> r.swapFee() >= min).toList(); }

    public List<VTSCrewSwap> findByNoticeAtLeast(long min) { return rows.values().stream().filter(r -> r.notice() >= min).toList(); }

    public List<VTSCrewSwap> findByBidPointsAtLeast(long min) { return rows.values().stream().filter(r -> r.bidPoints() >= min).toList(); }

    public int size() { return rows.size(); }
}
