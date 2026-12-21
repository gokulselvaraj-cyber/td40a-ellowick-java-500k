package com.vantersea.crewcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoCrewPairing with the SQL it would run against vts_cargo_crew_pairing. */
public final class VTSCargoCrewPairingRepository {
    static final String INSERT_CARGO_CREW_PAIRING = "INSERT INTO vts_cargo_crew_pairing (id, status, layover_hours, duty_min, pairing_id) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, layover_hours, duty_min, pairing_id FROM vts_cargo_crew_pairing WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_crew_pairing WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_crew_pairing SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_crew_pairing WHERE id = ?";

    private final Map<String, VTSCargoCrewPairing> rows = new LinkedHashMap<>();
    private final VTSCrewcargoAudit audit;

    public VTSCargoCrewPairingRepository(VTSCrewcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoCrewPairing rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargocrewpairing");
    }

    public VTSCargoCrewPairing find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoCrewPairing> findByLayoverHoursBelow(double max) { return rows.values().stream().filter(r -> r.layoverHours() < max).toList(); }

    public List<VTSCargoCrewPairing> findByDutyMinAtLeast(long min) { return rows.values().stream().filter(r -> r.dutyMin() >= min).toList(); }

    public List<VTSCargoCrewPairing> findByPairingId(String value) { return rows.values().stream().filter(r -> r.pairingId().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
