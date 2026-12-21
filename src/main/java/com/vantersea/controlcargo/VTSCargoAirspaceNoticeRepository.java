package com.vantersea.controlcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoAirspaceNotice with the SQL it would run against vts_cargo_airspace_notice. */
public final class VTSCargoAirspaceNoticeRepository {
    static final String INSERT_CARGO_AIRSPACE_NOTICE = "INSERT INTO vts_cargo_airspace_notice (id, status, notice_no, active_day, radius_nm) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, notice_no, active_day, radius_nm FROM vts_cargo_airspace_notice WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_airspace_notice WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_airspace_notice SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_airspace_notice WHERE id = ?";

    private final Map<String, VTSCargoAirspaceNotice> rows = new LinkedHashMap<>();
    private final VTSControlcargoAudit audit;

    public VTSCargoAirspaceNoticeRepository(VTSControlcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoAirspaceNotice rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoairspacenotice");
    }

    public VTSCargoAirspaceNotice find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoAirspaceNotice> findByNoticeNo(String value) { return rows.values().stream().filter(r -> r.noticeNo().equals(value)).toList(); }

    public List<VTSCargoAirspaceNotice> findByActiveDayAtLeast(long min) { return rows.values().stream().filter(r -> r.activeDay() >= min).toList(); }

    public List<VTSCargoAirspaceNotice> findByRadiusNmAtLeast(long min) { return rows.values().stream().filter(r -> r.radiusNm() >= min).toList(); }

    public int size() { return rows.size(); }
}
