package com.vantersea.revenue;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for InvoiceRun with the SQL it would run against vts_invoice_run. */
public final class VTSInvoiceRunRepository {
    static final String INSERT_INVOICE_RUN = "INSERT INTO vts_invoice_run (id, status, line_count, total_due, period) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, line_count, total_due, period FROM vts_invoice_run WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_invoice_run WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_invoice_run SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_invoice_run WHERE id = ?";

    private final Map<String, VTSInvoiceRun> rows = new LinkedHashMap<>();
    private final VTSRevenueAudit audit;

    public VTSInvoiceRunRepository(VTSRevenueAudit audit) {
        this.audit = audit;
    }

    public void save(VTSInvoiceRun rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:invoicerun");
    }

    public VTSInvoiceRun find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSInvoiceRun> findByLineCountAtLeast(long min) { return rows.values().stream().filter(r -> r.lineCount() >= min).toList(); }

    public List<VTSInvoiceRun> findByTotalDueAtLeast(long min) { return rows.values().stream().filter(r -> r.totalDue() >= min).toList(); }

    public List<VTSInvoiceRun> findByPeriodAtLeast(long min) { return rows.values().stream().filter(r -> r.period() >= min).toList(); }

    public int size() { return rows.size(); }
}
