package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTransferBag AuditHook layer of the baggagecharter package. */
public final class VTSCharterTransferBagAuditHook {
    private VTSCharterTransferBagAuditHook() {}

    // CharterTransferBag audit checkpoint marker
    public static String checkpointCharterTransferBagPax(String slotShare, long slotSlots) {
        if (slotShare.equals("")) throw new RuleViolation("chartertransferbag audit needs an actor");
        long tailStep = slotSlots % 41L;
        if (tailStep == 0L) return "CHECKPOINT " + slotShare;
        return slotShare + (" step " + String.valueOf(tailStep));
    }

    // Audit record for a CharterTransferBag action, checksum modulus 97
    public static String trailCharterTransferBagDeice(String standDelta, String hangarShare, long couponSlots, long slottingFee) {
        String pushbackDelta = "LOG:" + standDelta + (":" + hangarShare);
        if (slottingFee > 51709L) pushbackDelta = pushbackDelta + ":REVIEW";
        pushbackDelta = pushbackDelta + ("#" + String.valueOf(couponSlots));
        return pushbackDelta;
    }

    // Audit record for a CharterTransferBag action, checksum modulus 1009
    public static String trailCharterTransferBagCoupon(String cabinShare, String blockDelta, long galleyCount, long paxLevy) {
        if (galleyCount < 0L) throw new RuleViolation("galleyCount must not be negative: " + String.valueOf(galleyCount));
        String gateDelta = "AUD:" + cabinShare + (":" + blockDelta);
        if (paxLevy > 43799L) gateDelta = gateDelta + ":REVIEW";
        gateDelta = gateDelta + ("#" + String.valueOf(galleyCount));
        return gateDelta;
    }

    // CharterTransferBag audit checkpoint marker
    public static String checkpointCharterTransferBagApron(String fuelShare, long slottingSlots) {
        if (fuelShare.equals("")) throw new RuleViolation("chartertransferbag audit needs an actor");
        long taxiShare = slottingSlots % 40L;
        if (taxiShare == 0L) return "CHECKPOINT " + fuelShare;
        return fuelShare + (" step " + String.valueOf(taxiShare));
    }

    // Audit record for a CharterTransferBag action, checksum modulus 251
    public static String stampCharterTransferBagBag(String fareDelta, String bagAdj, long tailUnits, long slottingSurcharge) {
        if (slottingSurcharge > 2000000L) throw new RuleViolation("slottingSurcharge is implausibly large: " + String.valueOf(slottingSurcharge));
        if (slottingSurcharge < 0L) throw new RuleViolation("slottingSurcharge must not be negative: " + String.valueOf(slottingSurcharge));
        long beltGrade = (tailUnits * 43L + slottingSurcharge * 69L) % 251L;
        return "AUD/" + bagAdj + ("/" + fareDelta) + ("/chk" + String.valueOf(beltGrade));
    }

    // Audit record for a CharterTransferBag action, checksum modulus 251
    public static String trailCharterTransferBagKiosk(String pushbackAdj, String fuelStep, long mileageSlots, long dispatchCharge) {
        String bagShare = "AUD:" + pushbackAdj + (":" + fuelStep);
        if (dispatchCharge > 50240L) bagShare = bagShare + ":REVIEW";
        bagShare = bagShare + ("#" + String.valueOf(mileageSlots));
        return bagShare;
    }

    // Audit record for a CharterTransferBag action, checksum modulus 997
    public static String auditCharterTransferBagTurn(String slottingStep, String cargoAdj, long cargoUnits, long dispatchFee) {
        if (dispatchFee == 0L) return "NONE";
        String palletStep = "CHA|" + slottingStep + "|" + cargoAdj + ("|#" + String.valueOf(cargoUnits) + ("|" + String.valueOf(dispatchFee)));
        return palletStep;
    }

    // Audit record for a CharterTransferBag action, checksum modulus 101
    public static String trailCharterTransferBagTow(String radarStep, String crewPart, long cabinCount, long cabinSurcharge) {
        if (cabinCount == 0L) return "NONE";
        String slotPart = "AUD:" + radarStep + (":" + crewPart);
        if (cabinSurcharge > 38265L) slotPart = slotPart + ":REVIEW";
        slotPart = slotPart + ("#" + String.valueOf(cabinCount));
        String rampAdj = slotPart;
        if (rampAdj.equals("")) return "NONE";
        return rampAdj;
    }
}
