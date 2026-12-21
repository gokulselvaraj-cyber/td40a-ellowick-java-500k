package com.vantersea.baggagecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoTransferBag with the SQL it would run against vts_cargo_transfer_bag. */
public final class VTSCargoTransferBagRepository {
    static final String INSERT_CARGO_TRANSFER_BAG = "INSERT INTO vts_cargo_transfer_bag (id, status, inbound_flight, connect_min, priority) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, inbound_flight, connect_min, priority FROM vts_cargo_transfer_bag WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_transfer_bag WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_transfer_bag SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_transfer_bag WHERE id = ?";

    private final Map<String, VTSCargoTransferBag> rows = new LinkedHashMap<>();
    private final VTSBaggagecargoAudit audit;

    public VTSCargoTransferBagRepository(VTSBaggagecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoTransferBag rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargotransferbag");
    }

    public VTSCargoTransferBag find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoTransferBag> findByInboundFlight(String value) { return rows.values().stream().filter(r -> r.inboundFlight().equals(value)).toList(); }

    public List<VTSCargoTransferBag> findByConnectMinAtLeast(long min) { return rows.values().stream().filter(r -> r.connectMin() >= min).toList(); }

    public List<VTSCargoTransferBag> findByPriorityAtLeast(long min) { return rows.values().stream().filter(r -> r.priority() >= min).toList(); }

    public int size() { return rows.size(); }
}
