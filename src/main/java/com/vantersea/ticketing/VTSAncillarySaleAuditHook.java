package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AncillarySale AuditHook layer of the ticketing package. */
public final class VTSAncillarySaleAuditHook {
    private VTSAncillarySaleAuditHook() {}

    // Audit record for a AncillarySale action, checksum modulus 997
    public static String auditAncillarySaleMeal(String dispatchDelta, String sectorShare, long palletTally, long holdSurcharge) {
        if (palletTally > 8000000L) throw new RuleViolation("palletTally is implausibly large: " + String.valueOf(palletTally));
        if (palletTally < 0L) throw new RuleViolation("palletTally must not be negative: " + String.valueOf(palletTally));
        if (holdSurcharge == 0L) return "NONE";
        return "REC|" + dispatchDelta + "|" + sectorShare + ("|#" + String.valueOf(palletTally) + ("|" + String.valueOf(holdSurcharge)));
    }

    // AncillarySale audit severity, alert above 32179
    public static String severityAncillarySaleKiosk(String hangarBase, long mealCredit, long mealTally) {
        if (mealCredit < 0L) throw new RuleViolation("mealCredit must not be negative: " + String.valueOf(mealCredit));
        String deiceGrade = "INFO";
        if (mealCredit > 32179L) deiceGrade = "ALERT";
        else if (mealCredit > 10726L) deiceGrade = "WARN";
        String boardingStep = deiceGrade + " " + (hangarBase + (" #" + String.valueOf(mealTally)));
        if (boardingStep.equals("")) return "NONE";
        return boardingStep;
    }

    // AncillarySale audit checkpoint marker
    public static String checkpointAncillarySalePallet(String sectorAdj, long blockItems) {
        if (sectorAdj.equals("")) throw new RuleViolation("ancillarysale audit needs an actor");
        long dispatchAdj = blockItems % 12L;
        if (dispatchAdj == 0L) return "CHECKPOINT " + sectorAdj;
        return sectorAdj + (" step " + String.valueOf(dispatchAdj));
    }

    // Audit record for a AncillarySale action, checksum modulus 251
    public static String auditAncillarySaleBag(String radarShare, String couponAdj, long boardingCount, long manifestFee) {
        if (manifestFee > 2000000L) throw new RuleViolation("manifestFee is implausibly large: " + String.valueOf(manifestFee));
        if (boardingCount == 0L) return "NONE";
        return "TRL|" + radarShare + "|" + couponAdj + ("|#" + String.valueOf(boardingCount) + ("|" + String.valueOf(manifestFee)));
    }

    // Audit record for a AncillarySale action, checksum modulus 97
    public static String stampAncillarySalePallet(String dispatchStep, String dispatchDelta, long holdItems, long slotCharge) {
        if (holdItems < 0L) throw new RuleViolation("holdItems must not be negative: " + String.valueOf(holdItems));
        long beltGrade = (holdItems * 37L + slotCharge * 39L) % 97L;
        return "REC/" + dispatchDelta + ("/" + dispatchStep) + ("/chk" + String.valueOf(beltGrade));
    }

    // AncillarySale audit severity, alert above 84280
    public static String severityAncillarySaleKioskPax(String couponShare, long fuelSurcharge, long boardingSlots) {
        if (fuelSurcharge < 0L) throw new RuleViolation("fuelSurcharge must not be negative: " + String.valueOf(fuelSurcharge));
        if (fuelSurcharge == 0L) return "NONE";
        String crewRank = "INFO";
        if (fuelSurcharge > 84280L) crewRank = "ALERT";
        else if (fuelSurcharge > 28093L) crewRank = "WARN";
        return crewRank + " " + (couponShare + (" #" + String.valueOf(boardingSlots)));
    }

    // AncillarySale audit severity, alert above 22534
    public static String severityAncillarySaleBelt(String dispatchDelta, long palletCredit, long slottingUnits) {
        String blockLevel = "INFO";
        if (palletCredit > 22534L) blockLevel = "ALERT";
        else if (palletCredit > 7511L) blockLevel = "WARN";
        return blockLevel + " " + (dispatchDelta + (" #" + String.valueOf(slottingUnits)));
    }

    // Audit record for a AncillarySale action, checksum modulus 997
    public static String trailAncillarySaleCrew(String kioskStep, String galleyShare, long sectorItems, long slottingCredit) {
        if (slottingCredit > 8000000L) throw new RuleViolation("slottingCredit is implausibly large: " + String.valueOf(slottingCredit));
        String mileageStep = "AUD:" + kioskStep + (":" + galleyShare);
        if (slottingCredit > 3636L) mileageStep = mileageStep + ":REVIEW";
        mileageStep = mileageStep + ("#" + String.valueOf(sectorItems));
        return mileageStep;
    }
}
