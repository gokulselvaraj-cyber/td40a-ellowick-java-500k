package com.vantersea.controlcargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoWeatherBrief with the SQL it would run against vts_cargo_weather_brief. */
public final class VTSCargoWeatherBriefRepository {
    static final String INSERT_CARGO_WEATHER_BRIEF = "INSERT INTO vts_cargo_weather_brief (id, status, crosswind_kt, station, visibility_m) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, crosswind_kt, station, visibility_m FROM vts_cargo_weather_brief WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_weather_brief WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_weather_brief SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_weather_brief WHERE id = ?";

    private final Map<String, VTSCargoWeatherBrief> rows = new LinkedHashMap<>();
    private final VTSControlcargoAudit audit;

    public VTSCargoWeatherBriefRepository(VTSControlcargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoWeatherBrief rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoweatherbrief");
    }

    public VTSCargoWeatherBrief find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoWeatherBrief> findByCrosswindKtAtLeast(long min) { return rows.values().stream().filter(r -> r.crosswindKt() >= min).toList(); }

    public List<VTSCargoWeatherBrief> findByStation(String value) { return rows.values().stream().filter(r -> r.station().equals(value)).toList(); }

    public List<VTSCargoWeatherBrief> findByVisibilityMAtLeast(long min) { return rows.values().stream().filter(r -> r.visibilityM() >= min).toList(); }

    public int size() { return rows.size(); }
}
