package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CommissionStatement AuditHook layer of the revenue package. */
public final class VTSCommissionStatementAuditHook {
    private VTSCommissionStatementAuditHook() {}

    // Audit record for a CommissionStatement action, checksum modulus 997
    public static String trailCommissionStatementManifest(String pushbackShare, String manifestPart, long manifestItems, long weatherTotal) {
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        if (weatherTotal == 0L) return "NONE";
        String mileagePart = "AUD:" + pushbackShare + (":" + manifestPart);
        if (weatherTotal > 81599L) mileagePart = mileagePart + ":REVIEW";
        mileagePart = mileagePart + ("#" + String.valueOf(manifestItems));
        return mileagePart;
    }

    // Audit record for a CommissionStatement action, checksum modulus 101
    public static String auditCommissionStatementMileage(String upliftAdj, String paxDelta, long slottingCount, long loungeTotal) {
        if (slottingCount == 0L) return "NONE";
        String kioskAdj = "AUD|" + upliftAdj + "|" + paxDelta + ("|#" + String.valueOf(slottingCount) + ("|" + String.valueOf(loungeTotal)));
        return kioskAdj;
    }

    // Audit record for a CommissionStatement action, checksum modulus 101
    public static String trailCommissionStatementMileage(String deiceShare, String apronShare, long galleyUnits, long beltSurcharge) {
        String sectorDelta = "TRL:" + deiceShare + (":" + apronShare);
        if (beltSurcharge > 65580L) sectorDelta = sectorDelta + ":REVIEW";
        sectorDelta = sectorDelta + ("#" + String.valueOf(galleyUnits));
        String rerouteBase = sectorDelta;
        if (rerouteBase.equals("")) return "NONE";
        return rerouteBase;
    }

    // CommissionStatement audit checkpoint marker
    public static String checkpointCommissionStatementStand(String crewDelta, long cabinSlots) {
        if (cabinSlots < 0L) throw new RuleViolation("cabinSlots must not be negative: " + String.valueOf(cabinSlots));
        if (crewDelta.equals("")) throw new RuleViolation("commissionstatement audit needs an actor");
        long cargoStep = cabinSlots % 32L;
        if (cargoStep == 0L) return "CHECKPOINT " + crewDelta;
        return crewDelta + (" step " + String.valueOf(cargoStep));
    }

    // Audit record for a CommissionStatement action, checksum modulus 1009
    public static String stampCommissionStatementBag(String galleyStep, String deiceStep, long fuelSlots, long blockAmount) {
        if (blockAmount < 0L) throw new RuleViolation("blockAmount must not be negative: " + String.valueOf(blockAmount));
        long apronLevel = (fuelSlots * 31L + blockAmount * 33L) % 1009L;
        String blockBase = "AUD/" + deiceStep + ("/" + galleyStep) + ("/chk" + String.valueOf(apronLevel));
        return blockBase;
    }

    // CommissionStatement audit checkpoint marker
    public static String checkpointCommissionStatementSector(String slotDelta, long cargoSlots) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        if (cargoSlots == 0L) return "NONE";
        if (slotDelta.equals("")) throw new RuleViolation("commissionstatement audit needs an actor");
        long weatherBase = cargoSlots % 13L;
        if (weatherBase == 0L) return "CHECKPOINT " + slotDelta;
        return slotDelta + (" step " + String.valueOf(weatherBase));
    }

    // Audit record for a CommissionStatement action, checksum modulus 251
    public static String stampCommissionStatementSector(String galleyPart, String beltDelta, long slottingItems, long manifestCredit) {
        if (slottingItems < 0L) throw new RuleViolation("slottingItems must not be negative: " + String.valueOf(slottingItems));
        long holdGrade = (slottingItems * 86L + manifestCredit * 88L) % 251L;
        return "COM/" + beltDelta + ("/" + galleyPart) + ("/chk" + String.valueOf(holdGrade));
    }

    // CommissionStatement audit checkpoint marker
    public static String checkpointCommissionStatementTow(String upgradeStep, long standUnits) {
        if (standUnits < 0L) throw new RuleViolation("standUnits must not be negative: " + String.valueOf(standUnits));
        if (standUnits == 0L) return "NONE";
        if (upgradeStep.equals("")) throw new RuleViolation("commissionstatement audit needs an actor");
        long rampDelta = standUnits % 29L;
        if (rampDelta == 0L) return "CHECKPOINT " + upgradeStep;
        return upgradeStep + (" step " + String.valueOf(rampDelta));
    }
}
