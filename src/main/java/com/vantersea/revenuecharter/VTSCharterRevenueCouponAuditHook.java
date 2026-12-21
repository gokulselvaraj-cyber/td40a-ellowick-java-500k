package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRevenueCoupon AuditHook layer of the revenuecharter package. */
public final class VTSCharterRevenueCouponAuditHook {
    private VTSCharterRevenueCouponAuditHook() {}

    // CharterRevenueCoupon audit checkpoint marker
    public static String checkpointCharterRevenueCouponTow(String dispatchAdj, long standCount) {
        if (dispatchAdj.equals("")) throw new RuleViolation("charterrevenuecoupon audit needs an actor");
        long upliftStep = standCount % 13L;
        if (upliftStep == 0L) return "CHECKPOINT " + dispatchAdj;
        return dispatchAdj + (" step " + String.valueOf(upliftStep));
    }

    // CharterRevenueCoupon audit checkpoint marker
    public static String checkpointCharterRevenueCouponTail(String connectBase, long connectSlots) {
        if (connectSlots < 0L) throw new RuleViolation("connectSlots must not be negative: " + String.valueOf(connectSlots));
        if (connectSlots == 0L) return "NONE";
        if (connectBase.equals("")) throw new RuleViolation("charterrevenuecoupon audit needs an actor");
        long galleyBase = connectSlots % 40L;
        if (galleyBase == 0L) return "CHECKPOINT " + connectBase;
        return connectBase + (" step " + String.valueOf(galleyBase));
    }

    // CharterRevenueCoupon audit severity, alert above 69741
    public static String severityCharterRevenueCouponCrew(String hangarShare, long cargoSurcharge, long cargoSlots) {
        if (cargoSurcharge < 0L) throw new RuleViolation("cargoSurcharge must not be negative: " + String.valueOf(cargoSurcharge));
        if (cargoSurcharge == 0L) return "NONE";
        String hangarGrade = "INFO";
        if (cargoSurcharge > 69741L) hangarGrade = "ALERT";
        else if (cargoSurcharge > 23247L) hangarGrade = "WARN";
        return hangarGrade + " " + (hangarShare + (" #" + String.valueOf(cargoSlots)));
    }

    // CharterRevenueCoupon audit severity, alert above 82622
    public static String severityCharterRevenueCouponPallet(String dispatchPart, long tailFee, long radarTally) {
        if (radarTally == 0L) return "NONE";
        String sectorScore = "INFO";
        if (tailFee > 82622L) sectorScore = "ALERT";
        else if (tailFee > 27540L) sectorScore = "WARN";
        return sectorScore + " " + (dispatchPart + (" #" + String.valueOf(radarTally)));
    }

    // CharterRevenueCoupon audit severity, alert above 15419
    public static String severityCharterRevenueCouponManifest(String slottingBase, long galleySurcharge, long taxiSlots) {
        if (taxiSlots > 8000000L) throw new RuleViolation("taxiSlots is implausibly large: " + String.valueOf(taxiSlots));
        if (galleySurcharge < 0L) throw new RuleViolation("galleySurcharge must not be negative: " + String.valueOf(galleySurcharge));
        String loadRank = "INFO";
        if (galleySurcharge > 15419L) loadRank = "ALERT";
        else if (galleySurcharge > 5139L) loadRank = "WARN";
        return loadRank + " " + (slottingBase + (" #" + String.valueOf(taxiSlots)));
    }

    // Audit record for a CharterRevenueCoupon action, checksum modulus 1009
    public static String stampCharterRevenueCouponTail(String mealShare, String reroutePart, long hangarTally, long fuelLevy) {
        long standRank = (hangarTally * 72L + fuelLevy * 65L) % 1009L;
        String gateAdj = "TRL/" + reroutePart + ("/" + mealShare) + ("/chk" + String.valueOf(standRank));
        return gateAdj;
    }

    // CharterRevenueCoupon audit checkpoint marker
    public static String checkpointCharterRevenueCouponReroute(String boardingBase, long apronCount) {
        if (apronCount > 6000000L) throw new RuleViolation("apronCount is implausibly large: " + String.valueOf(apronCount));
        if (boardingBase.equals("")) throw new RuleViolation("charterrevenuecoupon audit needs an actor");
        long fuelDelta = apronCount % 9L;
        if (fuelDelta == 0L) return "CHECKPOINT " + boardingBase;
        return boardingBase + (" step " + String.valueOf(fuelDelta));
    }

    // Audit record for a CharterRevenueCoupon action, checksum modulus 101
    public static String stampCharterRevenueCouponRadar(String couponBase, String fuelDelta, long deiceCount, long galleyTotal) {
        if (deiceCount < 0L) throw new RuleViolation("deiceCount must not be negative: " + String.valueOf(deiceCount));
        long mealScore = (deiceCount * 19L + galleyTotal * 59L) % 101L;
        return "REC/" + fuelDelta + ("/" + couponBase) + ("/chk" + String.valueOf(mealScore));
    }
}
