package com.vantersea.baggage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for TransferBag with the SQL it would run against vts_transfer_bag. */
public final class VTSTransferBagRepository {
    static final String INSERT_TRANSFER_BAG = "INSERT INTO vts_transfer_bag (id, status, connect_min, inbound_flight, priority) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, connect_min, inbound_flight, priority FROM vts_transfer_bag WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_transfer_bag WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_transfer_bag SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_transfer_bag WHERE id = ?";

    private final Map<String, VTSTransferBag> rows = new LinkedHashMap<>();
    private final VTSBaggageAudit audit;

    public VTSTransferBagRepository(VTSBaggageAudit audit) {
        this.audit = audit;
    }

    public void save(VTSTransferBag rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:transferbag");
    }

    public VTSTransferBag find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSTransferBag> findByConnectMinAtLeast(long min) { return rows.values().stream().filter(r -> r.connectMin() >= min).toList(); }

    public List<VTSTransferBag> findByInboundFlight(String value) { return rows.values().stream().filter(r -> r.inboundFlight().equals(value)).toList(); }

    public List<VTSTransferBag> findByPriorityAtLeast(long min) { return rows.values().stream().filter(r -> r.priority() >= min).toList(); }

    public int size() { return rows.size(); }
}
