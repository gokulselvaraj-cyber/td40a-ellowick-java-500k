package com.vantersea.ticketing;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for GroupContract with the SQL it would run against vts_group_contract. */
public final class VTSGroupContractRepository {
    static final String INSERT_GROUP_CONTRACT = "INSERT INTO vts_group_contract (id, status, headcount, deposit_due, release_day) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, headcount, deposit_due, release_day FROM vts_group_contract WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_group_contract WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_group_contract SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_group_contract WHERE id = ?";

    private final Map<String, VTSGroupContract> rows = new LinkedHashMap<>();
    private final VTSTicketingAudit audit;

    public VTSGroupContractRepository(VTSTicketingAudit audit) {
        this.audit = audit;
    }

    public void save(VTSGroupContract rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:groupcontract");
    }

    public VTSGroupContract find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSGroupContract> findByHeadcountAtLeast(long min) { return rows.values().stream().filter(r -> r.headcount() >= min).toList(); }

    public List<VTSGroupContract> findByDepositDueAtLeast(long min) { return rows.values().stream().filter(r -> r.depositDue() >= min).toList(); }

    public List<VTSGroupContract> findByReleaseDayAtLeast(long min) { return rows.values().stream().filter(r -> r.releaseDay() >= min).toList(); }

    public int size() { return rows.size(); }
}
