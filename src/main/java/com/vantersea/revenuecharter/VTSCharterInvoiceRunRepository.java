package com.vantersea.revenuecharter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory store for CharterInvoiceRun with the SQL it would run against vts_charter_invoice_run. */
public final class VTSCharterInvoiceRunRepository {
    static final String INSERT_CHARTER_INVOICE_RUN = "INSERT INTO vts_charter_invoice_run (id, status, line_count, period, total_due) VALUES (?, ?, ?, ?, ?)";
    static final String SELECT_BY_ID = "SELECT id, status, line_count, period, total_due FROM vts_charter_invoice_run WHERE id = ?";
    static final String COUNT_BY_STATUS = "SELECT COUNT(*) FROM vts_charter_invoice_run WHERE status = ?";
    static final String UPDATE_STATUS = "UPDATE vts_charter_invoice_run SET status = ? WHERE id = ?";
    static final String DELETE_BY_ID = "DELETE FROM vts_charter_invoice_run WHERE id = ?";

    private final Map<String, VTSCharterInvoiceRun> rows = new LinkedHashMap<>();
    private final VTSRevenuecharterAudit audit;

    public VTSCharterInvoiceRunRepository(VTSRevenuecharterAudit audit) {
        this.audit = audit;
    }

    public void save(VTSCharterInvoiceRun rec) {
        rows.put(rec.id(), rec);
        audit.record(rec.id(), "save:charterinvoicerun");
    }

    public VTSCharterInvoiceRun find(String id) { return rows.get(id); }

    public long countByStatus(String status) { return rows.values().stream().filter(r -> r.status().equals(status)).count(); }

    public List<VTSCharterInvoiceRun> findByLineCountAtLeast(long min) { return rows.values().stream().filter(r -> r.lineCount() >= min).toList(); }

    public List<VTSCharterInvoiceRun> findByPeriodAtLeast(long min) { return rows.values().stream().filter(r -> r.period() >= min).toList(); }

    public List<VTSCharterInvoiceRun> findByTotalDueAtLeast(long min) { return rows.values().stream().filter(r -> r.totalDue() >= min).toList(); }

    public int size() { return rows.size(); }
}
