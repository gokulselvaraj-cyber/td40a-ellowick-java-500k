package com.vantersea.crewcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterCrewPairing with the SQL it would run against vts_charter_crew_pairing. */
public final class VTSCharterCrewPairingRepository {
    static final String INSERT_CHARTER_CREW_PAIRING = "INSERT INTO vts_charter_crew_pairing (id, status, layover_hours, duty_min, pairing_id) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, layover_hours, duty_min, pairing_id FROM vts_charter_crew_pairing WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_crew_pairing WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_crew_pairing SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_crew_pairing WHERE id = ?";

    private final Map<String, VTSCharterCrewPairing> rows = new LinkedHashMap<>();
    private final VTSCrewcharterAudit audit;

    public VTSCharterCrewPairingRepository(VTSCrewcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterCrewPairing rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartercrewpairing");
    }

    public VTSCharterCrewPairing find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterCrewPairing> findByLayoverHoursBelow(double max) { return rows.values().stream().filter(r -> r.layoverHours() < max).toList(); }

    public List<VTSCharterCrewPairing> findByDutyMinAtLeast(long min) { return rows.values().stream().filter(r -> r.dutyMin() >= min).toList(); }

    public List<VTSCharterCrewPairing> findByPairingId(String value) { return rows.values().stream().filter(r -> r.pairingId().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
