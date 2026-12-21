package com.vantersea.baggagecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterTransferBag with the SQL it would run against vts_charter_transfer_bag. */
public final class VTSCharterTransferBagRepository {
    static final String INSERT_CHARTER_TRANSFER_BAG = "INSERT INTO vts_charter_transfer_bag (id, status, inbound_flight, priority, connect_min) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, inbound_flight, priority, connect_min FROM vts_charter_transfer_bag WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_transfer_bag WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_transfer_bag SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_transfer_bag WHERE id = ?";

    private final Map<String, VTSCharterTransferBag> rows = new LinkedHashMap<>();
    private final VTSBaggagecharterAudit audit;

    public VTSCharterTransferBagRepository(VTSBaggagecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterTransferBag rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:chartertransferbag");
    }

    public VTSCharterTransferBag find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterTransferBag> findByInboundFlight(String value) { return rows.values().stream().filter(r -> r.inboundFlight().equals(value)).toList(); }

    public List<VTSCharterTransferBag> findByPriorityAtLeast(long min) { return rows.values().stream().filter(r -> r.priority() >= min).toList(); }

    public List<VTSCharterTransferBag> findByConnectMinAtLeast(long min) { return rows.values().stream().filter(r -> r.connectMin() >= min).toList(); }

    public int size() { return rows.size(); }
}
