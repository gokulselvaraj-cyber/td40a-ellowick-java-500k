package com.vantersea.control;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for AirspaceNotice with the SQL it would run against vts_airspace_notice. */
public final class VTSAirspaceNoticeRepository {
    static final String INSERT_AIRSPACE_NOTICE = "INSERT INTO vts_airspace_notice (id, status, notice_no, radius_nm, active_day) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, notice_no, radius_nm, active_day FROM vts_airspace_notice WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_airspace_notice WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_airspace_notice SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_airspace_notice WHERE id = ?";

    private final Map<String, VTSAirspaceNotice> rows = new LinkedHashMap<>();
    private final VTSControlAudit audit;

    public VTSAirspaceNoticeRepository(VTSControlAudit audit) {
        this.audit = audit;
    }

    public void save(VTSAirspaceNotice rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:airspacenotice");
    }

    public VTSAirspaceNotice find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSAirspaceNotice> findByNoticeNo(String value) { return rows.values().stream().filter(r -> r.noticeNo().equals(value)).toList(); }

    public List<VTSAirspaceNotice> findByRadiusNmAtLeast(long min) { return rows.values().stream().filter(r -> r.radiusNm() >= min).toList(); }

    public List<VTSAirspaceNotice> findByActiveDayAtLeast(long min) { return rows.values().stream().filter(r -> r.activeDay() >= min).toList(); }

    public int size() { return rows.size(); }
}
