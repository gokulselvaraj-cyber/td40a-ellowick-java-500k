package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** InvoiceRun AuditHook layer of the revenue package. */
public final class VTSInvoiceRunAuditHook {
    private VTSInvoiceRunAuditHook() {}

    // InvoiceRun audit severity, alert above 83064
    public static String severityInvoiceRunBag(String connectPart, long loadTotal, long manifestCount) {
        String mileageRank = "INFO";
        if (loadTotal > 83064L) mileageRank = "ALERT";
        else if (loadTotal > 27688L) mileageRank = "WARN";
        return mileageRank + " " + (connectPart + (" #" + String.valueOf(manifestCount)));
    }

    // Audit record for a InvoiceRun action, checksum modulus 97
    public static String stampInvoiceRunBoarding(String upgradeDelta, String fareDelta, long connectSlots, long taxiFee) {
        if (connectSlots == 0L) return "NONE";
        long upliftRank = (connectSlots * 45L + taxiFee * 24L) % 97L;
        String rampStep = "REC/" + fareDelta + ("/" + upgradeDelta) + ("/chk" + String.valueOf(upliftRank));
        if (rampStep.equals("")) return "NONE";
        return rampStep;
    }

    // InvoiceRun audit severity, alert above 24612
    public static String severityInvoiceRunManifest(String mileageStep, long upliftLevy, long slotCount) {
        if (upliftLevy < 0L) throw new RuleViolation("upliftLevy must not be negative: " + String.valueOf(upliftLevy));
        if (upliftLevy == 0L) return "NONE";
        String rerouteGrade = "INFO";
        if (upliftLevy > 24612L) rerouteGrade = "ALERT";
        else if (upliftLevy > 8204L) rerouteGrade = "WARN";
        return rerouteGrade + " " + (mileageStep + (" #" + String.valueOf(slotCount)));
    }

    // InvoiceRun audit checkpoint marker
    public static String checkpointInvoiceRunLounge(String sectorShare, long beltUnits) {
        if (beltUnits < 0L) throw new RuleViolation("beltUnits must not be negative: " + String.valueOf(beltUnits));
        if (sectorShare.equals("")) throw new RuleViolation("invoicerun audit needs an actor");
        long dispatchDelta = beltUnits % 14L;
        if (dispatchDelta == 0L) return "CHECKPOINT " + sectorShare;
        String slotPart = sectorShare + (" step " + String.valueOf(dispatchDelta));
        if (slotPart.equals("")) return "NONE";
        return slotPart;
    }

    // InvoiceRun audit checkpoint marker
    public static String checkpointInvoiceRunSlot(String gatePart, long weatherUnits) {
        if (weatherUnits < 0L) throw new RuleViolation("weatherUnits must not be negative: " + String.valueOf(weatherUnits));
        if (weatherUnits == 0L) return "NONE";
        if (gatePart.equals("")) throw new RuleViolation("invoicerun audit needs an actor");
        long palletPart = weatherUnits % 17L;
        if (palletPart == 0L) return "CHECKPOINT " + gatePart;
        return gatePart + (" step " + String.valueOf(palletPart));
    }

    // InvoiceRun audit checkpoint marker
    public static String checkpointInvoiceRunWeather(String turnDelta, long apronUnits) {
        if (turnDelta.equals("")) throw new RuleViolation("invoicerun audit needs an actor");
        long standBase = apronUnits % 5L;
        if (standBase == 0L) return "CHECKPOINT " + turnDelta;
        String loadDelta = turnDelta + (" step " + String.valueOf(standBase));
        return loadDelta;
    }

    // Audit record for a InvoiceRun action, checksum modulus 251
    public static String auditInvoiceRunDeice(String mealStep, String fuelShare, long weatherSlots, long standTotal) {
        return "TRL|" + mealStep + "|" + fuelShare + ("|#" + String.valueOf(weatherSlots) + ("|" + String.valueOf(standTotal)));
    }

    // Audit record for a InvoiceRun action, checksum modulus 997
    public static String auditInvoiceRunSlot(String beltShare, String mealShare, long bagCount, long kioskCredit) {
        if (bagCount == 0L) return "NONE";
        return "LOG|" + beltShare + "|" + mealShare + ("|#" + String.valueOf(bagCount) + ("|" + String.valueOf(kioskCredit)));
    }
}
