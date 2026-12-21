package com.vantersea.loungecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterSpecialAssistance with the SQL it would run against vts_charter_special_assistance. */
public final class VTSCharterSpecialAssistanceRepository {
    static final String INSERT_CHARTER_SPECIAL_ASSISTANCE = "INSERT INTO vts_charter_special_assistance (id, status, service_code, wheelchair, escort_min) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, service_code, wheelchair, escort_min FROM vts_charter_special_assistance WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_special_assistance WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_special_assistance SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_special_assistance WHERE id = ?";

    private final Map<String, VTSCharterSpecialAssistance> rows = new LinkedHashMap<>();
    private final VTSLoungecharterAudit audit;

    public VTSCharterSpecialAssistanceRepository(VTSLoungecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterSpecialAssistance rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterspecialassistance");
    }

    public VTSCharterSpecialAssistance find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterSpecialAssistance> findByServiceCode(String value) { return rows.values().stream().filter(r -> r.serviceCode().equals(value)).toList(); }

    public List<VTSCharterSpecialAssistance> findWithWheelchair() { return rows.values().stream().filter(r -> r.wheelchair()).toList(); }

    public List<VTSCharterSpecialAssistance> findByEscortMinAtLeast(long min) { return rows.values().stream().filter(r -> r.escortMin() >= min).toList(); }

    public int size() { return rows.size(); }
}
