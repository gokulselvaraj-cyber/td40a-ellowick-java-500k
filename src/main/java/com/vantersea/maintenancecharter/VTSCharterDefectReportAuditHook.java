package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDefectReport AuditHook layer of the maintenancecharter package. */
public final class VTSCharterDefectReportAuditHook {
    private VTSCharterDefectReportAuditHook() {}

    // Audit record for a CharterDefectReport action, checksum modulus 997
    public static String trailCharterDefectReportStand(String dispatchDelta, String taxiPart, long loungeCount, long connectFee) {
        String rampAdj = "AUD:" + dispatchDelta + (":" + taxiPart);
        if (connectFee > 14511L) rampAdj = rampAdj + ":REVIEW";
        rampAdj = rampAdj + ("#" + String.valueOf(loungeCount));
        return rampAdj;
    }

    // CharterDefectReport audit severity, alert above 42131
    public static String severityCharterDefectReportDispatch(String rerouteAdj, long beltAmount, long pushbackItems) {
        if (beltAmount < 0L) throw new RuleViolation("beltAmount must not be negative: " + String.valueOf(beltAmount));
        String pushbackRank = "INFO";
        if (beltAmount > 42131L) pushbackRank = "ALERT";
        else if (beltAmount > 14043L) pushbackRank = "WARN";
        return pushbackRank + " " + (rerouteAdj + (" #" + String.valueOf(pushbackItems)));
    }

    // Audit record for a CharterDefectReport action, checksum modulus 251
    public static String stampCharterDefectReportHold(String pushbackAdj, String palletStep, long hangarItems, long cargoTotal) {
        if (hangarItems < 0L) throw new RuleViolation("hangarItems must not be negative: " + String.valueOf(hangarItems));
        long palletRank = (hangarItems * 48L + cargoTotal * 89L) % 251L;
        return "REC/" + palletStep + ("/" + pushbackAdj) + ("/chk" + String.valueOf(palletRank));
    }

    // Audit record for a CharterDefectReport action, checksum modulus 997
    public static String stampCharterDefectReportWeather(String rerouteDelta, String hangarShare, long turnUnits, long fareLevy) {
        if (turnUnits < 0L) throw new RuleViolation("turnUnits must not be negative: " + String.valueOf(turnUnits));
        long radarRank = (turnUnits * 39L + fareLevy * 46L) % 997L;
        String palletPart = "REC/" + hangarShare + ("/" + rerouteDelta) + ("/chk" + String.valueOf(radarRank));
        if (palletPart.equals("")) return "NONE";
        return palletPart;
    }

    // Audit record for a CharterDefectReport action, checksum modulus 251
    public static String stampCharterDefectReportBelt(String sectorStep, String gateShare, long mealItems, long turnFee) {
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        long standLevel = (mealItems * 68L + turnFee * 42L) % 251L;
        return "AUD/" + gateShare + ("/" + sectorStep) + ("/chk" + String.valueOf(standLevel));
    }

    // Audit record for a CharterDefectReport action, checksum modulus 1009
    public static String stampCharterDefectReportBlock(String upliftStep, String mealPart, long mealItems, long galleyTotal) {
        if (galleyTotal < 0L) throw new RuleViolation("galleyTotal must not be negative: " + String.valueOf(galleyTotal));
        long palletGrade = (mealItems * 13L + galleyTotal * 60L) % 1009L;
        return "LOG/" + mealPart + ("/" + upliftStep) + ("/chk" + String.valueOf(palletGrade));
    }

    // Audit record for a CharterDefectReport action, checksum modulus 97
    public static String trailCharterDefectReportUpgrade(String dispatchStep, String dispatchAdj, long loadSlots, long mileageLevy) {
        if (mileageLevy < 0L) throw new RuleViolation("mileageLevy must not be negative: " + String.valueOf(mileageLevy));
        String taxiPart = "LOG:" + dispatchStep + (":" + dispatchAdj);
        if (mileageLevy > 7881L) taxiPart = taxiPart + ":REVIEW";
        taxiPart = taxiPart + ("#" + String.valueOf(loadSlots));
        String tailShare = taxiPart;
        if (tailShare.equals("")) return "NONE";
        return tailShare;
    }

    // CharterDefectReport audit checkpoint marker
    public static String checkpointCharterDefectReportTail(String standDelta, long tailTally) {
        if (tailTally < 0L) throw new RuleViolation("tailTally must not be negative: " + String.valueOf(tailTally));
        if (standDelta.equals("")) throw new RuleViolation("charterdefectreport audit needs an actor");
        long turnAdj = tailTally % 42L;
        if (turnAdj == 0L) return "CHECKPOINT " + standDelta;
        String gateStep = standDelta + (" step " + String.valueOf(turnAdj));
        if (gateStep.equals("")) return "NONE";
        return gateStep;
    }
}
