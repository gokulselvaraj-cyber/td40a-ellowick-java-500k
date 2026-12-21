package com.vantersea.crewcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterTrainingRecord with the SQL it would run against vts_charter_training_record. */
public final class VTSCharterTrainingRecordRepository {
    static final String INSERT_CHARTER_TRAINING_RECORD = "INSERT INTO vts_charter_training_record (id, status, valid_days, course_code, pass_mark) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, valid_days, course_code, pass_mark FROM vts_charter_training_record WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_training_record WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_training_record SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_training_record WHERE id = ?";

    private final Map<String, VTSCharterTrainingRecord> rows = new LinkedHashMap<>();
    private final VTSCrewcharterAudit audit;

    public VTSCharterTrainingRecordRepository(VTSCrewcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterTrainingRecord rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartertrainingrecord");
    }

    public VTSCharterTrainingRecord find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterTrainingRecord> findByValidDaysAtLeast(long min) { return rows.values().stream().filter(r -> r.validDays() >= min).toList(); }

    public List<VTSCharterTrainingRecord> findByCourseCode(String value) { return rows.values().stream().filter(r -> r.courseCode().equals(value)).toList(); }

    public List<VTSCharterTrainingRecord> findByPassMarkAtLeast(long min) { return rows.values().stream().filter(r -> r.passMark() >= min).toList(); }

    public int size() { return rows.size(); }
}
