package com.vantersea.controlcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterAirspaceNotice with the SQL it would run against vts_charter_airspace_notice. */
public final class VTSCharterAirspaceNoticeRepository {
    static final String INSERT_CHARTER_AIRSPACE_NOTICE = "INSERT INTO vts_charter_airspace_notice (id, status, notice_no, active_day) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, notice_no, active_day FROM vts_charter_airspace_notice WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_airspace_notice WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_airspace_notice SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_airspace_notice WHERE id = ?";

    private final Map<String, VTSCharterAirspaceNotice> rows = new LinkedHashMap<>();
    private final VTSControlcharterAudit audit;

    public VTSCharterAirspaceNoticeRepository(VTSControlcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterAirspaceNotice rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterairspacenotice");
    }

    public VTSCharterAirspaceNotice find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterAirspaceNotice> findByNoticeNo(String value) { return rows.values().stream().filter(r -> r.noticeNo().equals(value)).toList(); }

    public List<VTSCharterAirspaceNotice> findByActiveDayAtLeast(long min) { return rows.values().stream().filter(r -> r.activeDay() >= min).toList(); }

    public int size() { return rows.size(); }
}
