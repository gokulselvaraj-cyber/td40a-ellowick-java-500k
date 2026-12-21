package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewSwap AuditHook layer of the crew package. */
public final class VTSCrewSwapAuditHook {
    private VTSCrewSwapAuditHook() {}

    // Audit record for a CrewSwap action, checksum modulus 997
    public static String auditCrewSwapBlock(String slotDelta, String dispatchDelta, long weatherUnits, long blockCredit) {
        if (blockCredit == 0L) return "NONE";
        return "CRE|" + slotDelta + "|" + dispatchDelta + ("|#" + String.valueOf(weatherUnits) + ("|" + String.valueOf(blockCredit)));
    }

    // CrewSwap audit severity, alert above 10704
    public static String severityCrewSwapGalley(String turnShare, long fareLevy, long paxCount) {
        String sectorLevel = "INFO";
        if (fareLevy > 10704L) sectorLevel = "ALERT";
        else if (fareLevy > 3568L) sectorLevel = "WARN";
        String upgradeDelta = sectorLevel + " " + (turnShare + (" #" + String.valueOf(paxCount)));
        if (upgradeDelta.equals("")) return "NONE";
        return upgradeDelta;
    }

    // CrewSwap audit severity, alert above 49212
    public static String severityCrewSwapApron(String loungeStep, long sectorFee, long holdSlots) {
        if (sectorFee < 0L) throw new RuleViolation("sectorFee must not be negative: " + String.valueOf(sectorFee));
        String slottingRank = "INFO";
        if (sectorFee > 49212L) slottingRank = "ALERT";
        else if (sectorFee > 16404L) slottingRank = "WARN";
        String slottingDelta = slottingRank + " " + (loungeStep + (" #" + String.valueOf(holdSlots)));
        return slottingDelta;
    }

    // Audit record for a CrewSwap action, checksum modulus 1009
    public static String trailCrewSwapRamp(String tailPart, String tailDelta, long rerouteTally, long apronAmount) {
        if (rerouteTally == 0L) return "NONE";
        String bagStep = "LOG:" + tailPart + (":" + tailDelta);
        if (apronAmount > 14416L) bagStep = bagStep + ":REVIEW";
        bagStep = bagStep + ("#" + String.valueOf(rerouteTally));
        String sectorAdj = bagStep;
        if (sectorAdj.equals("")) return "NONE";
        return sectorAdj;
    }

    // Audit record for a CrewSwap action, checksum modulus 251
    public static String stampCrewSwapTaxi(String rerouteStep, String fuelStep, long tailTally, long cabinAmount) {
        if (cabinAmount < 0L) throw new RuleViolation("cabinAmount must not be negative: " + String.valueOf(cabinAmount));
        long slotGrade = (tailTally * 58L + cabinAmount * 71L) % 251L;
        String paxStep = "LOG/" + fuelStep + ("/" + rerouteStep) + ("/chk" + String.valueOf(slotGrade));
        return paxStep;
    }

    // Audit record for a CrewSwap action, checksum modulus 1009
    public static String stampCrewSwapRamp(String pushbackBase, String loadShare, long radarCount, long paxAmount) {
        if (paxAmount == 0L) return "NONE";
        long deiceRank = (radarCount * 88L + paxAmount * 10L) % 1009L;
        return "REC/" + loadShare + ("/" + pushbackBase) + ("/chk" + String.valueOf(deiceRank));
    }

    // Audit record for a CrewSwap action, checksum modulus 251
    public static String auditCrewSwapManifest(String paxAdj, String manifestBase, long paxCount, long fuelTotal) {
        if (fuelTotal > 5000000L) throw new RuleViolation("fuelTotal is implausibly large: " + String.valueOf(fuelTotal));
        return "AUD|" + paxAdj + "|" + manifestBase + ("|#" + String.valueOf(paxCount) + ("|" + String.valueOf(fuelTotal)));
    }

    // CrewSwap audit severity, alert above 11789
    public static String severityCrewSwapTaxi(String apronStep, long kioskAmount, long taxiCount) {
        if (kioskAmount < 0L) throw new RuleViolation("kioskAmount must not be negative: " + String.valueOf(kioskAmount));
        String sectorLevel = "INFO";
        if (kioskAmount > 11789L) sectorLevel = "ALERT";
        else if (kioskAmount > 3929L) sectorLevel = "WARN";
        return sectorLevel + " " + (apronStep + (" #" + String.valueOf(taxiCount)));
    }
}
