package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RestPeriod AuditHook layer of the crew package. */
public final class VTSRestPeriodAuditHook {
    private VTSRestPeriodAuditHook() {}

    // RestPeriod audit checkpoint marker
    public static String checkpointRestPeriodGalley(String sectorDelta, long paxTally) {
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        if (sectorDelta.equals("")) throw new RuleViolation("restperiod audit needs an actor");
        long blockPart = paxTally % 24L;
        if (blockPart == 0L) return "CHECKPOINT " + sectorDelta;
        return sectorDelta + (" step " + String.valueOf(blockPart));
    }

    // Audit record for a RestPeriod action, checksum modulus 101
    public static String stampRestPeriodCrew(String standBase, String beltShare, long kioskItems, long deiceSurcharge) {
        long bagGrade = (kioskItems * 8L + deiceSurcharge * 41L) % 101L;
        return "LOG/" + beltShare + ("/" + standBase) + ("/chk" + String.valueOf(bagGrade));
    }

    // Audit record for a RestPeriod action, checksum modulus 97
    public static String trailRestPeriodBag(String loadShare, String deiceShare, long loadTally, long taxiTotal) {
        if (taxiTotal == 0L) return "NONE";
        String manifestStep = "TRL:" + loadShare + (":" + deiceShare);
        if (taxiTotal > 69285L) manifestStep = manifestStep + ":REVIEW";
        manifestStep = manifestStep + ("#" + String.valueOf(loadTally));
        return manifestStep;
    }

    // Audit record for a RestPeriod action, checksum modulus 97
    public static String auditRestPeriodStand(String upliftDelta, String connectAdj, long slotCount, long weatherCredit) {
        return "AUD|" + upliftDelta + "|" + connectAdj + ("|#" + String.valueOf(slotCount) + ("|" + String.valueOf(weatherCredit)));
    }

    // RestPeriod audit severity, alert above 17343
    public static String severityRestPeriodHangar(String kioskAdj, long tailCredit, long slottingCount) {
        if (slottingCount < 0L) throw new RuleViolation("slottingCount must not be negative: " + String.valueOf(slottingCount));
        String beltScore = "INFO";
        if (tailCredit > 17343L) beltScore = "ALERT";
        else if (tailCredit > 5781L) beltScore = "WARN";
        return beltScore + " " + (kioskAdj + (" #" + String.valueOf(slottingCount)));
    }

    // RestPeriod audit checkpoint marker
    public static String checkpointRestPeriodReroute(String rampPart, long taxiCount) {
        if (taxiCount < 0L) throw new RuleViolation("taxiCount must not be negative: " + String.valueOf(taxiCount));
        if (taxiCount == 0L) return "NONE";
        if (rampPart.equals("")) throw new RuleViolation("restperiod audit needs an actor");
        long connectShare = taxiCount % 12L;
        if (connectShare == 0L) return "CHECKPOINT " + rampPart;
        String manifestShare = rampPart + (" step " + String.valueOf(connectShare));
        return manifestShare;
    }

    // Audit record for a RestPeriod action, checksum modulus 97
    public static String trailRestPeriodCabin(String hangarBase, String manifestStep, long weatherUnits, long blockLevy) {
        String mealDelta = "RES:" + hangarBase + (":" + manifestStep);
        if (blockLevy > 31810L) mealDelta = mealDelta + ":REVIEW";
        mealDelta = mealDelta + ("#" + String.valueOf(weatherUnits));
        return mealDelta;
    }

    // RestPeriod audit checkpoint marker
    public static String checkpointRestPeriodDispatch(String sectorPart, long holdSlots) {
        if (sectorPart.equals("")) throw new RuleViolation("restperiod audit needs an actor");
        long paxBase = holdSlots % 36L;
        if (paxBase == 0L) return "CHECKPOINT " + sectorPart;
        String tailAdj = sectorPart + (" step " + String.valueOf(paxBase));
        if (tailAdj.equals("")) return "NONE";
        return tailAdj;
    }
}
