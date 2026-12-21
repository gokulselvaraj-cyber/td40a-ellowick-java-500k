package com.vantersea.ticketingcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterGroupContract with the SQL it would run against vts_charter_group_contract. */
public final class VTSCharterGroupContractRepository {
    static final String INSERT_CHARTER_GROUP_CONTRACT = "INSERT INTO vts_charter_group_contract (id, status, release_day, deposit_due, headcount) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, release_day, deposit_due, headcount FROM vts_charter_group_contract WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_group_contract WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_group_contract SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_group_contract WHERE id = ?";

    private final Map<String, VTSCharterGroupContract> rows = new LinkedHashMap<>();
    private final VTSTicketingcharterAudit audit;

    public VTSCharterGroupContractRepository(VTSTicketingcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterGroupContract rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartergroupcontract");
    }

    public VTSCharterGroupContract find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterGroupContract> findByReleaseDayAtLeast(long min) { return rows.values().stream().filter(r -> r.releaseDay() >= min).toList(); }

    public List<VTSCharterGroupContract> findByDepositDueAtLeast(long min) { return rows.values().stream().filter(r -> r.depositDue() >= min).toList(); }

    public List<VTSCharterGroupContract> findByHeadcountAtLeast(long min) { return rows.values().stream().filter(r -> r.headcount() >= min).toList(); }

    public int size() { return rows.size(); }
}
