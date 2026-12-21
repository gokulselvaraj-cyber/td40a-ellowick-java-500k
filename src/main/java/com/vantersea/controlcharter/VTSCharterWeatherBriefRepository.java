package com.vantersea.controlcharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterWeatherBrief with the SQL it would run against vts_charter_weather_brief. */
public final class VTSCharterWeatherBriefRepository {
    static final String INSERT_CHARTER_WEATHER_BRIEF = "INSERT INTO vts_charter_weather_brief (id, status, crosswind_kt, visibility_m, station) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, crosswind_kt, visibility_m, station FROM vts_charter_weather_brief WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_weather_brief WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_weather_brief SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_weather_brief WHERE id = ?";

    private final Map<String, VTSCharterWeatherBrief> rows = new LinkedHashMap<>();
    private final VTSControlcharterAudit audit;

    public VTSCharterWeatherBriefRepository(VTSControlcharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterWeatherBrief rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterweatherbrief");
    }

    public VTSCharterWeatherBrief find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterWeatherBrief> findByCrosswindKtAtLeast(long min) { return rows.values().stream().filter(r -> r.crosswindKt() >= min).toList(); }

    public List<VTSCharterWeatherBrief> findByVisibilityMAtLeast(long min) { return rows.values().stream().filter(r -> r.visibilityM() >= min).toList(); }

    public List<VTSCharterWeatherBrief> findByStation(String value) { return rows.values().stream().filter(r -> r.station().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
