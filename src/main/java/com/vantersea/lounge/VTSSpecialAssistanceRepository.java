package com.vantersea.lounge;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for SpecialAssistance with the SQL it would run against vts_special_assistance. */
public final class VTSSpecialAssistanceRepository {
    static final String INSERT_SPECIAL_ASSISTANCE = "INSERT INTO vts_special_assistance (id, status, service_code, escort_min, wheelchair) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, service_code, escort_min, wheelchair FROM vts_special_assistance WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_special_assistance WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_special_assistance SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_special_assistance WHERE id = ?";

    private final Map<String, VTSSpecialAssistance> rows = new LinkedHashMap<>();
    private final VTSLoungeAudit audit;

    public VTSSpecialAssistanceRepository(VTSLoungeAudit audit) {
        this.audit = audit;
    }

    public void save(VTSSpecialAssistance rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:specialassistance");
    }

    public VTSSpecialAssistance find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSSpecialAssistance> findByServiceCode(String value) { return rows.values().stream().filter(r -> r.serviceCode().equals(value)).toList(); }

    public List<VTSSpecialAssistance> findByEscortMinAtLeast(long min) { return rows.values().stream().filter(r -> r.escortMin() >= min).toList(); }

    public List<VTSSpecialAssistance> findWithWheelchair() { return rows.values().stream().filter(r -> r.wheelchair()).toList(); }

    public int size() { return rows.size(); }
}
