package com.vantersea.crew;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for TrainingRecord with the SQL it would run against vts_training_record. */
public final class VTSTrainingRecordRepository {
    static final String INSERT_TRAINING_RECORD = "INSERT INTO vts_training_record (id, status, course_code, pass_mark, valid_days) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, course_code, pass_mark, valid_days FROM vts_training_record WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_training_record WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_training_record SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_training_record WHERE id = ?";

    private final Map<String, VTSTrainingRecord> rows = new LinkedHashMap<>();
    private final VTSCrewAudit audit;

    public VTSTrainingRecordRepository(VTSCrewAudit audit) {
        this.audit = audit;
    }

    public void save(VTSTrainingRecord rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:trainingrecord");
    }

    public VTSTrainingRecord find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSTrainingRecord> findByCourseCode(String value) { return rows.values().stream().filter(r -> r.courseCode().equals(value)).toList(); }

    public List<VTSTrainingRecord> findByPassMarkAtLeast(long min) { return rows.values().stream().filter(r -> r.passMark() >= min).toList(); }

    public List<VTSTrainingRecord> findByValidDaysAtLeast(long min) { return rows.values().stream().filter(r -> r.validDays() >= min).toList(); }

    public int size() { return rows.size(); }
}
