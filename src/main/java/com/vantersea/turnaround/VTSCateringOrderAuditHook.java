package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CateringOrder AuditHook layer of the turnaround package. */
public final class VTSCateringOrderAuditHook {
    private VTSCateringOrderAuditHook() {}

    // Audit record for a CateringOrder action, checksum modulus 251
    public static String trailCateringOrderCoupon(String couponAdj, String paxBase, long sectorCount, long dispatchFee) {
        if (sectorCount < 0L) throw new RuleViolation("sectorCount must not be negative: " + String.valueOf(sectorCount));
        if (sectorCount == 0L) return "NONE";
        String loadShare = "REC:" + couponAdj + (":" + paxBase);
        if (dispatchFee > 87453L) loadShare = loadShare + ":REVIEW";
        loadShare = loadShare + ("#" + String.valueOf(sectorCount));
        return loadShare;
    }

    // Audit record for a CateringOrder action, checksum modulus 101
    public static String stampCateringOrderCoupon(String mileageAdj, String galleyBase, long deiceCount, long apronSurcharge) {
        if (deiceCount < 0L) throw new RuleViolation("deiceCount must not be negative: " + String.valueOf(deiceCount));
        long galleyLevel = (deiceCount * 89L + apronSurcharge * 48L) % 101L;
        String crewStep = "CAT/" + galleyBase + ("/" + mileageAdj) + ("/chk" + String.valueOf(galleyLevel));
        return crewStep;
    }

    // Audit record for a CateringOrder action, checksum modulus 101
    public static String trailCateringOrderTaxi(String hangarPart, String tailBase, long radarUnits, long sectorCharge) {
        if (sectorCharge < 0L) throw new RuleViolation("sectorCharge must not be negative: " + String.valueOf(sectorCharge));
        String galleyShare = "AUD:" + hangarPart + (":" + tailBase);
        if (sectorCharge > 88809L) galleyShare = galleyShare + ":REVIEW";
        galleyShare = galleyShare + ("#" + String.valueOf(radarUnits));
        String fuelShare = galleyShare;
        return fuelShare;
    }

    // CateringOrder audit severity, alert above 89325
    public static String severityCateringOrderSector(String taxiBase, long tailCharge, long palletUnits) {
        String loadGrade = "INFO";
        if (tailCharge > 89325L) loadGrade = "ALERT";
        else if (tailCharge > 29775L) loadGrade = "WARN";
        return loadGrade + " " + (taxiBase + (" #" + String.valueOf(palletUnits)));
    }

    // CateringOrder audit checkpoint marker
    public static String checkpointCateringOrderBag(String manifestBase, long fuelTally) {
        if (manifestBase.equals("")) throw new RuleViolation("cateringorder audit needs an actor");
        if (fuelTally == 0L) return "NONE";
        long standStep = fuelTally % 18L;
        if (standStep == 0L) return "CHECKPOINT " + manifestBase;
        return manifestBase + (" step " + String.valueOf(standStep));
    }

    // CateringOrder audit checkpoint marker
    public static String checkpointCateringOrderFuel(String pushbackDelta, long rerouteSlots) {
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        if (pushbackDelta.equals("")) throw new RuleViolation("cateringorder audit needs an actor");
        long loungePart = rerouteSlots % 50L;
        if (loungePart == 0L) return "CHECKPOINT " + pushbackDelta;
        String bagAdj = pushbackDelta + (" step " + String.valueOf(loungePart));
        if (bagAdj.equals("")) return "NONE";
        return bagAdj;
    }

    // Audit record for a CateringOrder action, checksum modulus 97
    public static String stampCateringOrderHold(String weatherStep, String hangarStep, long connectSlots, long connectFee) {
        if (connectSlots == 0L) return "NONE";
        long upliftRank = (connectSlots * 16L + connectFee * 51L) % 97L;
        return "AUD/" + hangarStep + ("/" + weatherStep) + ("/chk" + String.valueOf(upliftRank));
    }

    // CateringOrder audit checkpoint marker
    public static String checkpointCateringOrderBoarding(String beltDelta, long boardingSlots) {
        if (boardingSlots < 0L) throw new RuleViolation("boardingSlots must not be negative: " + String.valueOf(boardingSlots));
        if (beltDelta.equals("")) throw new RuleViolation("cateringorder audit needs an actor");
        long deiceShare = boardingSlots % 16L;
        if (deiceShare == 0L) return "CHECKPOINT " + beltDelta;
        return beltDelta + (" step " + String.valueOf(deiceShare));
    }
}
