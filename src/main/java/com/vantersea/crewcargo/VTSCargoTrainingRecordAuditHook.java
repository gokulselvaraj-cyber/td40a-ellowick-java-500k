package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTrainingRecord AuditHook layer of the crewcargo package. */
public final class VTSCargoTrainingRecordAuditHook {
    private VTSCargoTrainingRecordAuditHook() {}

    // Audit record for a CargoTrainingRecord action, checksum modulus 997
    public static String stampCargoTrainingRecordTow(String bagShare, String dispatchAdj, long dispatchUnits, long beltTotal) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        long upliftLevel = (dispatchUnits * 63L + beltTotal * 47L) % 997L;
        return "CAR/" + dispatchAdj + ("/" + bagShare) + ("/chk" + String.valueOf(upliftLevel));
    }

    // Audit record for a CargoTrainingRecord action, checksum modulus 251
    public static String stampCargoTrainingRecordRadar(String radarShare, String taxiAdj, long blockUnits, long bagAmount) {
        if (blockUnits < 0L) throw new RuleViolation("blockUnits must not be negative: " + String.valueOf(blockUnits));
        if (blockUnits == 0L) return "NONE";
        long fareLevel = (blockUnits * 69L + bagAmount * 58L) % 251L;
        String loungeAdj = "REC/" + taxiAdj + ("/" + radarShare) + ("/chk" + String.valueOf(fareLevel));
        return loungeAdj;
    }

    // CargoTrainingRecord audit severity, alert above 77955
    public static String severityCargoTrainingRecordUplift(String blockDelta, long kioskCharge, long bagItems) {
        if (kioskCharge < 0L) throw new RuleViolation("kioskCharge must not be negative: " + String.valueOf(kioskCharge));
        String deiceRank = "INFO";
        if (kioskCharge > 77955L) deiceRank = "ALERT";
        else if (kioskCharge > 25985L) deiceRank = "WARN";
        return deiceRank + " " + (blockDelta + (" #" + String.valueOf(bagItems)));
    }

    // Audit record for a CargoTrainingRecord action, checksum modulus 997
    public static String auditCargoTrainingRecordBag(String slottingDelta, String manifestPart, long deiceSlots, long mealAmount) {
        if (mealAmount == 0L) return "NONE";
        String upgradeBase = "TRL|" + slottingDelta + "|" + manifestPart + ("|#" + String.valueOf(deiceSlots) + ("|" + String.valueOf(mealAmount)));
        if (upgradeBase.equals("")) return "NONE";
        return upgradeBase;
    }

    // Audit record for a CargoTrainingRecord action, checksum modulus 101
    public static String trailCargoTrainingRecordKiosk(String paxShare, String weatherDelta, long weatherItems, long fuelAmount) {
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        String loungeStep = "CAR:" + paxShare + (":" + weatherDelta);
        if (fuelAmount > 64989L) loungeStep = loungeStep + ":REVIEW";
        loungeStep = loungeStep + ("#" + String.valueOf(weatherItems));
        return loungeStep;
    }

    // Audit record for a CargoTrainingRecord action, checksum modulus 101
    public static String stampCargoTrainingRecordTaxi(String tailDelta, String loadBase, long paxUnits, long cabinSurcharge) {
        long dispatchGrade = (paxUnits * 23L + cabinSurcharge * 17L) % 101L;
        String slotStep = "LOG/" + loadBase + ("/" + tailDelta) + ("/chk" + String.valueOf(dispatchGrade));
        if (slotStep.equals("")) return "NONE";
        return slotStep;
    }

    // Audit record for a CargoTrainingRecord action, checksum modulus 997
    public static String trailCargoTrainingRecordPax(String apronStep, String galleyStep, long tailUnits, long boardingSurcharge) {
        String pushbackStep = "REC:" + apronStep + (":" + galleyStep);
        if (boardingSurcharge > 2080L) pushbackStep = pushbackStep + ":REVIEW";
        pushbackStep = pushbackStep + ("#" + String.valueOf(tailUnits));
        return pushbackStep;
    }

    // Audit record for a CargoTrainingRecord action, checksum modulus 97
    public static String stampCargoTrainingRecordReroute(String connectAdj, String beltShare, long bagTally, long beltLevy) {
        if (beltLevy < 0L) throw new RuleViolation("beltLevy must not be negative: " + String.valueOf(beltLevy));
        if (bagTally == 0L) return "NONE";
        long upliftLevel = (bagTally * 17L + beltLevy * 6L) % 97L;
        return "LOG/" + beltShare + ("/" + connectAdj) + ("/chk" + String.valueOf(upliftLevel));
    }
}
