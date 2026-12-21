package com.vantersea.revenuecargo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CargoInvoiceRun with the SQL it would run against vts_cargo_invoice_run. */
public final class VTSCargoInvoiceRunRepository {
    static final String INSERT_CARGO_INVOICE_RUN = "INSERT INTO vts_cargo_invoice_run (id, status, period, line_count, total_due) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, period, line_count, total_due FROM vts_cargo_invoice_run WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_cargo_invoice_run WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_cargo_invoice_run SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_cargo_invoice_run WHERE id = ?";

    private final Map<String, VTSCargoInvoiceRun> rows = new LinkedHashMap<>();
    private final VTSRevenuecargoAudit audit;

    public VTSCargoInvoiceRunRepository(VTSRevenuecargoAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCargoInvoiceRun rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:cargoinvoicerun");
    }

    public VTSCargoInvoiceRun find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCargoInvoiceRun> findByPeriodAtLeast(long min) { return rows.values().stream().filter(r -> r.period() >= min).toList(); }

    public List<VTSCargoInvoiceRun> findByLineCountAtLeast(long min) { return rows.values().stream().filter(r -> r.lineCount() >= min).toList(); }

    public List<VTSCargoInvoiceRun> findByTotalDueAtLeast(long min) { return rows.values().stream().filter(r -> r.totalDue() >= min).toList(); }

    public int size() { return rows.size(); }
}
