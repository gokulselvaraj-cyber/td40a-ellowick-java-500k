package com.vantersea.crew;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CrewPairing with the SQL it would run against vts_crew_pairing. */
public final class VTSCrewPairingRepository {
    static final String INSERT_CREW_PAIRING = "INSERT INTO vts_crew_pairing (id, status, pairing_id, duty_min, layover_hours) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, pairing_id, duty_min, layover_hours FROM vts_crew_pairing WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_crew_pairing WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_crew_pairing SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_crew_pairing WHERE id = ?";

    private final Map<String, VTSCrewPairing> rows = new LinkedHashMap<>();
    private final VTSCrewAudit audit;

    public VTSCrewPairingRepository(VTSCrewAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCrewPairing rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:crewpairing");
    }

    public VTSCrewPairing find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCrewPairing> findByPairingId(String value) { return rows.values().stream().filter(r -> r.pairingId().equals(value)).toList(); }

    public List<VTSCrewPairing> findByDutyMinAtLeast(long min) { return rows.values().stream().filter(r -> r.dutyMin() >= min).toList(); }

    public List<VTSCrewPairing> findByLayoverHoursBelow(double max) { return rows.values().stream().filter(r -> r.layoverHours() < max).toList(); }

    public int size() { return rows.size(); }
}
