package com.vantersea.crewcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoTrainingRecord with the SQL it would run against vts_cargo_training_record. */
public final class VTSCargoTrainingRecordRepository {
    static final String INSERT_CARGO_TRAINING_RECORD = "INSERT INTO vts_cargo_training_record (id, status, course_code, pass_mark) VALUES (?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, course_code, pass_mark FROM vts_cargo_training_record WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_training_record WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_training_record SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_training_record WHERE id = ?";

    private final Map<String, VTSCargoTrainingRecord> rows = new LinkedHashMap<>();
    private final VTSCrewcargoAudit audit;

    public VTSCargoTrainingRecordRepository(VTSCrewcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoTrainingRecord rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargotrainingrecord");
    }

    public VTSCargoTrainingRecord find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoTrainingRecord> findByCourseCode(String value) { return rows.values().stream().filter(r -> r.courseCode().equals(value)).toList(); }

    public List<VTSCargoTrainingRecord> findByPassMarkAtLeast(long min) { return rows.values().stream().filter(r -> r.passMark() >= min).toList(); }

    public int size() { return rows.size(); }
}
