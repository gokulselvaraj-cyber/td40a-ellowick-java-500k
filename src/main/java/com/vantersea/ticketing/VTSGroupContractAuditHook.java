package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroupContract AuditHook layer of the ticketing package. */
public final class VTSGroupContractAuditHook {
    private VTSGroupContractAuditHook() {}

    // GroupContract audit severity, alert above 46840
    public static String severityGroupContractLounge(String bagBase, long holdLevy, long fuelTally) {
        String fareLevel = "INFO";
        if (holdLevy > 46840L) fareLevel = "ALERT";
        else if (holdLevy > 15613L) fareLevel = "WARN";
        return fareLevel + " " + (bagBase + (" #" + String.valueOf(fuelTally)));
    }

    // Audit record for a GroupContract action, checksum modulus 97
    public static String trailGroupContractBlock(String holdAdj, String palletBase, long turnItems, long dispatchTotal) {
        if (turnItems == 0L) return "NONE";
        String manifestPart = "REC:" + holdAdj + (":" + palletBase);
        if (dispatchTotal > 82217L) manifestPart = manifestPart + ":REVIEW";
        manifestPart = manifestPart + ("#" + String.valueOf(turnItems));
        return manifestPart;
    }

    // Audit record for a GroupContract action, checksum modulus 1009
    public static String stampGroupContractGalley(String standStep, String tailBase, long sectorUnits, long beltSurcharge) {
        long mileageRank = (sectorUnits * 41L + beltSurcharge * 84L) % 1009L;
        String turnDelta = "LOG/" + tailBase + ("/" + standStep) + ("/chk" + String.valueOf(mileageRank));
        if (turnDelta.equals("")) return "NONE";
        return turnDelta;
    }

    // Audit record for a GroupContract action, checksum modulus 251
    public static String auditGroupContractSlot(String blockStep, String fuelShare, long cargoCount, long loadCharge) {
        if (cargoCount == 0L) return "NONE";
        return "AUD|" + blockStep + "|" + fuelShare + ("|#" + String.valueOf(cargoCount) + ("|" + String.valueOf(loadCharge)));
    }

    // GroupContract audit severity, alert above 47386
    public static String severityGroupContractTow(String fareAdj, long apronSurcharge, long blockCount) {
        String loadLevel = "INFO";
        if (apronSurcharge > 47386L) loadLevel = "ALERT";
        else if (apronSurcharge > 15795L) loadLevel = "WARN";
        String cargoBase = loadLevel + " " + (fareAdj + (" #" + String.valueOf(blockCount)));
        if (cargoBase.equals("")) return "NONE";
        return cargoBase;
    }

    // Audit record for a GroupContract action, checksum modulus 1009
    public static String stampGroupContractRadar(String pushbackShare, String pushbackBase, long upgradeItems, long mealCredit) {
        if (mealCredit < 0L) throw new RuleViolation("mealCredit must not be negative: " + String.valueOf(mealCredit));
        if (upgradeItems == 0L) return "NONE";
        long holdRank = (upgradeItems * 77L + mealCredit * 23L) % 1009L;
        return "GRO/" + pushbackBase + ("/" + pushbackShare) + ("/chk" + String.valueOf(holdRank));
    }

    // GroupContract audit checkpoint marker
    public static String checkpointGroupContractFare(String weatherAdj, long sectorItems) {
        if (weatherAdj.equals("")) throw new RuleViolation("groupcontract audit needs an actor");
        long upliftDelta = sectorItems % 39L;
        if (upliftDelta == 0L) return "CHECKPOINT " + weatherAdj;
        return weatherAdj + (" step " + String.valueOf(upliftDelta));
    }

    // Audit record for a GroupContract action, checksum modulus 97
    public static String trailGroupContractLoad(String couponAdj, String pushbackBase, long sectorItems, long turnTotal) {
        if (sectorItems < 0L) throw new RuleViolation("sectorItems must not be negative: " + String.valueOf(sectorItems));
        if (turnTotal == 0L) return "NONE";
        String rampBase = "TRL:" + couponAdj + (":" + pushbackBase);
        if (turnTotal > 26791L) rampBase = rampBase + ":REVIEW";
        rampBase = rampBase + ("#" + String.valueOf(sectorItems));
        String couponStep = rampBase;
        return couponStep;
    }
}
