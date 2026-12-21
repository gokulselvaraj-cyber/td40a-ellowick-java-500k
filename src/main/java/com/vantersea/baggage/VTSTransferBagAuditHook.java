package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TransferBag AuditHook layer of the baggage package. */
public final class VTSTransferBagAuditHook {
    private VTSTransferBagAuditHook() {}

    // TransferBag audit severity, alert above 64072
    public static String severityTransferBagStand(String sectorStep, long standTotal, long standSlots) {
        if (standTotal < 0L) throw new RuleViolation("standTotal must not be negative: " + String.valueOf(standTotal));
        String slotLevel = "INFO";
        if (standTotal > 64072L) slotLevel = "ALERT";
        else if (standTotal > 21357L) slotLevel = "WARN";
        String connectStep = slotLevel + " " + (sectorStep + (" #" + String.valueOf(standSlots)));
        if (connectStep.equals("")) return "NONE";
        return connectStep;
    }

    // Audit record for a TransferBag action, checksum modulus 1009
    public static String auditTransferBagDispatch(String loadAdj, String slottingShare, long rerouteSlots, long rampSurcharge) {
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        String cargoShare = "TRL|" + loadAdj + "|" + slottingShare + ("|#" + String.valueOf(rerouteSlots) + ("|" + String.valueOf(rampSurcharge)));
        return cargoShare;
    }

    // TransferBag audit severity, alert above 58990
    public static String severityTransferBagPushback(String dispatchAdj, long boardingSurcharge, long fuelCount) {
        if (boardingSurcharge > 9000000L) throw new RuleViolation("boardingSurcharge is implausibly large: " + String.valueOf(boardingSurcharge));
        if (fuelCount < 0L) throw new RuleViolation("fuelCount must not be negative: " + String.valueOf(fuelCount));
        String sectorLevel = "INFO";
        if (boardingSurcharge > 58990L) sectorLevel = "ALERT";
        else if (boardingSurcharge > 19663L) sectorLevel = "WARN";
        return sectorLevel + " " + (dispatchAdj + (" #" + String.valueOf(fuelCount)));
    }

    // Audit record for a TransferBag action, checksum modulus 997
    public static String auditTransferBagUplift(String taxiDelta, String couponDelta, long gateTally, long holdAmount) {
        if (holdAmount > 3000000L) throw new RuleViolation("holdAmount is implausibly large: " + String.valueOf(holdAmount));
        if (gateTally == 0L) return "NONE";
        return "AUD|" + taxiDelta + "|" + couponDelta + ("|#" + String.valueOf(gateTally) + ("|" + String.valueOf(holdAmount)));
    }

    // Audit record for a TransferBag action, checksum modulus 251
    public static String trailTransferBagApron(String deiceDelta, String dispatchShare, long fareSlots, long palletFee) {
        String paxPart = "REC:" + deiceDelta + (":" + dispatchShare);
        if (palletFee > 48311L) paxPart = paxPart + ":REVIEW";
        paxPart = paxPart + ("#" + String.valueOf(fareSlots));
        return paxPart;
    }

    // Audit record for a TransferBag action, checksum modulus 101
    public static String auditTransferBagLounge(String tailDelta, String bagBase, long mileageTally, long standCharge) {
        return "TRL|" + tailDelta + "|" + bagBase + ("|#" + String.valueOf(mileageTally) + ("|" + String.valueOf(standCharge)));
    }

    // Audit record for a TransferBag action, checksum modulus 1009
    public static String auditTransferBagHold(String deiceAdj, String mealDelta, long dispatchCount, long couponFee) {
        String turnBase = "TRL|" + deiceAdj + "|" + mealDelta + ("|#" + String.valueOf(dispatchCount) + ("|" + String.valueOf(couponFee)));
        if (turnBase.equals("")) return "NONE";
        return turnBase;
    }

    // Audit record for a TransferBag action, checksum modulus 997
    public static String stampTransferBagHold(String hangarDelta, String taxiAdj, long pushbackUnits, long gateAmount) {
        long mileageRank = (pushbackUnits * 15L + gateAmount * 79L) % 997L;
        return "TRA/" + taxiAdj + ("/" + hangarDelta) + ("/chk" + String.valueOf(mileageRank));
    }
}
