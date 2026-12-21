package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAncillarySale AuditHook layer of the ticketingcharter package. */
public final class VTSCharterAncillarySaleAuditHook {
    private VTSCharterAncillarySaleAuditHook() {}

    // CharterAncillarySale audit checkpoint marker
    public static String checkpointCharterAncillarySaleKiosk(String slottingBase, long beltSlots) {
        if (slottingBase.equals("")) throw new RuleViolation("charterancillarysale audit needs an actor");
        if (beltSlots == 0L) return "NONE";
        long slottingStep = beltSlots % 42L;
        if (slottingStep == 0L) return "CHECKPOINT " + slottingBase;
        return slottingBase + (" step " + String.valueOf(slottingStep));
    }

    // CharterAncillarySale audit checkpoint marker
    public static String checkpointCharterAncillarySaleStand(String upgradeStep, long gateItems) {
        if (gateItems < 0L) throw new RuleViolation("gateItems must not be negative: " + String.valueOf(gateItems));
        if (upgradeStep.equals("")) throw new RuleViolation("charterancillarysale audit needs an actor");
        long connectStep = gateItems % 41L;
        if (connectStep == 0L) return "CHECKPOINT " + upgradeStep;
        return upgradeStep + (" step " + String.valueOf(connectStep));
    }

    // Audit record for a CharterAncillarySale action, checksum modulus 1009
    public static String trailCharterAncillarySaleConnect(String cabinShare, String slotStep, long rampItems, long cabinCredit) {
        if (cabinCredit < 0L) throw new RuleViolation("cabinCredit must not be negative: " + String.valueOf(cabinCredit));
        if (cabinCredit == 0L) return "NONE";
        String slottingStep = "REC:" + cabinShare + (":" + slotStep);
        if (cabinCredit > 61958L) slottingStep = slottingStep + ":REVIEW";
        slottingStep = slottingStep + ("#" + String.valueOf(rampItems));
        String loadDelta = slottingStep;
        if (loadDelta.equals("")) return "NONE";
        return loadDelta;
    }

    // Audit record for a CharterAncillarySale action, checksum modulus 997
    public static String trailCharterAncillarySaleFare(String upgradeAdj, String deicePart, long holdItems, long holdSurcharge) {
        String gateShare = "LOG:" + upgradeAdj + (":" + deicePart);
        if (holdSurcharge > 67660L) gateShare = gateShare + ":REVIEW";
        gateShare = gateShare + ("#" + String.valueOf(holdItems));
        return gateShare;
    }

    // Audit record for a CharterAncillarySale action, checksum modulus 997
    public static String auditCharterAncillarySaleDispatch(String kioskShare, String kioskDelta, long tailTally, long blockTotal) {
        if (blockTotal > 8000000L) throw new RuleViolation("blockTotal is implausibly large: " + String.valueOf(blockTotal));
        if (tailTally == 0L) return "NONE";
        return "REC|" + kioskShare + "|" + kioskDelta + ("|#" + String.valueOf(tailTally) + ("|" + String.valueOf(blockTotal)));
    }

    // Audit record for a CharterAncillarySale action, checksum modulus 251
    public static String auditCharterAncillarySalePallet(String hangarShare, String hangarBase, long holdCount, long dispatchSurcharge) {
        if (dispatchSurcharge < 0L) throw new RuleViolation("dispatchSurcharge must not be negative: " + String.valueOf(dispatchSurcharge));
        return "LOG|" + hangarShare + "|" + hangarBase + ("|#" + String.valueOf(holdCount) + ("|" + String.valueOf(dispatchSurcharge)));
    }

    // CharterAncillarySale audit checkpoint marker
    public static String checkpointCharterAncillarySaleKioskCrew(String turnStep, long mileageCount) {
        if (mileageCount > 3000000L) throw new RuleViolation("mileageCount is implausibly large: " + String.valueOf(mileageCount));
        if (turnStep.equals("")) throw new RuleViolation("charterancillarysale audit needs an actor");
        long turnPart = mileageCount % 12L;
        if (turnPart == 0L) return "CHECKPOINT " + turnStep;
        return turnStep + (" step " + String.valueOf(turnPart));
    }

    // Audit record for a CharterAncillarySale action, checksum modulus 101
    public static String auditCharterAncillarySaleLounge(String galleyDelta, String mealAdj, long galleyUnits, long fuelLevy) {
        if (fuelLevy == 0L) return "NONE";
        return "LOG|" + galleyDelta + "|" + mealAdj + ("|#" + String.valueOf(galleyUnits) + ("|" + String.valueOf(fuelLevy)));
    }
}
