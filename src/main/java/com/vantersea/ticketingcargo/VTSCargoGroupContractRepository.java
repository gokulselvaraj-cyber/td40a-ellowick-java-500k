package com.vantersea.ticketingcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoGroupContract with the SQL it would run against vts_cargo_group_contract. */
public final class VTSCargoGroupContractRepository {
    static final String INSERT_CARGO_GROUP_CONTRACT = "INSERT INTO vts_cargo_group_contract (id, status, headcount, deposit_due, release_day) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, headcount, deposit_due, release_day FROM vts_cargo_group_contract WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_group_contract WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_group_contract SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_group_contract WHERE id = ?";

    private final Map<String, VTSCargoGroupContract> rows = new LinkedHashMap<>();
    private final VTSTicketingcargoAudit audit;

    public VTSCargoGroupContractRepository(VTSTicketingcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoGroupContract rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargogroupcontract");
    }

    public VTSCargoGroupContract find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoGroupContract> findByHeadcountAtLeast(long min) { return rows.values().stream().filter(r -> r.headcount() >= min).toList(); }

    public List<VTSCargoGroupContract> findByDepositDueAtLeast(long min) { return rows.values().stream().filter(r -> r.depositDue() >= min).toList(); }

    public List<VTSCargoGroupContract> findByReleaseDayAtLeast(long min) { return rows.values().stream().filter(r -> r.releaseDay() >= min).toList(); }

    public int size() { return rows.size(); }
}
