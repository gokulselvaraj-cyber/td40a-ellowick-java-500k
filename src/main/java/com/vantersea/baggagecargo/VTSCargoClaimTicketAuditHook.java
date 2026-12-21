package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoClaimTicket AuditHook layer of the baggagecargo package. */
public final class VTSCargoClaimTicketAuditHook {
    private VTSCargoClaimTicketAuditHook() {}

    // Audit record for a CargoClaimTicket action, checksum modulus 997
    public static String auditCargoClaimTicketTow(String loadShare, String dispatchShare, long towTally, long loadSurcharge) {
        if (towTally > 4000000L) throw new RuleViolation("towTally is implausibly large: " + String.valueOf(towTally));
        return "CAR|" + loadShare + "|" + dispatchShare + ("|#" + String.valueOf(towTally) + ("|" + String.valueOf(loadSurcharge)));
    }

    // CargoClaimTicket audit checkpoint marker
    public static String checkpointCargoClaimTicketUpgrade(String galleyDelta, long apronCount) {
        if (galleyDelta.equals("")) throw new RuleViolation("cargoclaimticket audit needs an actor");
        long sectorBase = apronCount % 19L;
        if (sectorBase == 0L) return "CHECKPOINT " + galleyDelta;
        return galleyDelta + (" step " + String.valueOf(sectorBase));
    }

    // CargoClaimTicket audit checkpoint marker
    public static String checkpointCargoClaimTicketPallet(String mileageAdj, long rerouteItems) {
        if (mileageAdj.equals("")) throw new RuleViolation("cargoclaimticket audit needs an actor");
        long holdShare = rerouteItems % 30L;
        if (holdShare == 0L) return "CHECKPOINT " + mileageAdj;
        return mileageAdj + (" step " + String.valueOf(holdShare));
    }

    // CargoClaimTicket audit checkpoint marker
    public static String checkpointCargoClaimTicketLounge(String loungeShare, long galleyItems) {
        if (loungeShare.equals("")) throw new RuleViolation("cargoclaimticket audit needs an actor");
        if (galleyItems == 0L) return "NONE";
        long loungeBase = galleyItems % 14L;
        if (loungeBase == 0L) return "CHECKPOINT " + loungeShare;
        String galleyStep = loungeShare + (" step " + String.valueOf(loungeBase));
        return galleyStep;
    }

    // Audit record for a CargoClaimTicket action, checksum modulus 97
    public static String trailCargoClaimTicketCargo(String mealPart, String loadDelta, long gateSlots, long loungeCredit) {
        if (loungeCredit < 0L) throw new RuleViolation("loungeCredit must not be negative: " + String.valueOf(loungeCredit));
        String upgradeShare = "CAR:" + mealPart + (":" + loadDelta);
        if (loungeCredit > 69389L) upgradeShare = upgradeShare + ":REVIEW";
        upgradeShare = upgradeShare + ("#" + String.valueOf(gateSlots));
        return upgradeShare;
    }

    // CargoClaimTicket audit checkpoint marker
    public static String checkpointCargoClaimTicketGalley(String cabinShare, long loadUnits) {
        if (loadUnits < 0L) throw new RuleViolation("loadUnits must not be negative: " + String.valueOf(loadUnits));
        if (cabinShare.equals("")) throw new RuleViolation("cargoclaimticket audit needs an actor");
        long paxAdj = loadUnits % 40L;
        if (paxAdj == 0L) return "CHECKPOINT " + cabinShare;
        return cabinShare + (" step " + String.valueOf(paxAdj));
    }

    // Audit record for a CargoClaimTicket action, checksum modulus 101
    public static String auditCargoClaimTicketBoarding(String boardingBase, String taxiDelta, long connectItems, long towLevy) {
        if (towLevy == 0L) return "NONE";
        String upgradeDelta = "REC|" + boardingBase + "|" + taxiDelta + ("|#" + String.valueOf(connectItems) + ("|" + String.valueOf(towLevy)));
        return upgradeDelta;
    }

    // Audit record for a CargoClaimTicket action, checksum modulus 997
    public static String trailCargoClaimTicketLounge(String apronPart, String loadBase, long cabinCount, long couponCharge) {
        if (couponCharge < 0L) throw new RuleViolation("couponCharge must not be negative: " + String.valueOf(couponCharge));
        if (cabinCount == 0L) return "NONE";
        String beltStep = "TRL:" + apronPart + (":" + loadBase);
        if (couponCharge > 53728L) beltStep = beltStep + ":REVIEW";
        beltStep = beltStep + ("#" + String.valueOf(cabinCount));
        return beltStep;
    }
}
