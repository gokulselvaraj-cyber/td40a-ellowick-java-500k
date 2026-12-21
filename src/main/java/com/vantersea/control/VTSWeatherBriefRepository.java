package com.vantersea.control;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for WeatherBrief with the SQL it would run against vts_weather_brief. */
public final class VTSWeatherBriefRepository {
    static final String INSERT_WEATHER_BRIEF = "INSERT INTO vts_weather_brief (id, status, visibility_m, crosswind_kt, station) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, visibility_m, crosswind_kt, station FROM vts_weather_brief WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_weather_brief WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_weather_brief SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_weather_brief WHERE id = ?";

    private final Map<String, VTSWeatherBrief> rows = new LinkedHashMap<>();
    private final VTSControlAudit audit;

    public VTSWeatherBriefRepository(VTSControlAudit audit) {
        this.audit = audit;
    }

    public void save(VTSWeatherBrief rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:weatherbrief");
    }

    public VTSWeatherBrief find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSWeatherBrief> findByVisibilityMAtLeast(long min) { return rows.values().stream().filter(r -> r.visibilityM() >= min).toList(); }

    public List<VTSWeatherBrief> findByCrosswindKtAtLeast(long min) { return rows.values().stream().filter(r -> r.crosswindKt() >= min).toList(); }

    public List<VTSWeatherBrief> findByStation(String value) { return rows.values().stream().filter(r -> r.station().equals(value)).toList(); }

    public int size() { return rows.size(); }
}
