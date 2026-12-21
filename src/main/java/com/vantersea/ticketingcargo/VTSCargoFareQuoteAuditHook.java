package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFareQuote AuditHook layer of the ticketingcargo package. */
public final class VTSCargoFareQuoteAuditHook {
    private VTSCargoFareQuoteAuditHook() {}

    // CargoFareQuote audit checkpoint marker
    public static String checkpointCargoFareQuoteHangar(String tailAdj, long deiceSlots) {
        if (deiceSlots < 0L) throw new RuleViolation("deiceSlots must not be negative: " + String.valueOf(deiceSlots));
        if (deiceSlots == 0L) return "NONE";
        if (tailAdj.equals("")) throw new RuleViolation("cargofarequote audit needs an actor");
        long couponBase = deiceSlots % 27L;
        if (couponBase == 0L) return "CHECKPOINT " + tailAdj;
        return tailAdj + (" step " + String.valueOf(couponBase));
    }

    // CargoFareQuote audit checkpoint marker
    public static String checkpointCargoFareQuoteCabin(String slotStep, long tailTally) {
        if (slotStep.equals("")) throw new RuleViolation("cargofarequote audit needs an actor");
        long paxDelta = tailTally % 14L;
        if (paxDelta == 0L) return "CHECKPOINT " + slotStep;
        String deiceAdj = slotStep + (" step " + String.valueOf(paxDelta));
        return deiceAdj;
    }

    // Audit record for a CargoFareQuote action, checksum modulus 97
    public static String stampCargoFareQuoteHangar(String slottingAdj, String rerouteAdj, long sectorUnits, long blockAmount) {
        if (sectorUnits > 5000000L) throw new RuleViolation("sectorUnits is implausibly large: " + String.valueOf(sectorUnits));
        if (sectorUnits == 0L) return "NONE";
        long holdRank = (sectorUnits * 9L + blockAmount * 89L) % 97L;
        return "REC/" + rerouteAdj + ("/" + slottingAdj) + ("/chk" + String.valueOf(holdRank));
    }

    // Audit record for a CargoFareQuote action, checksum modulus 1009
    public static String stampCargoFareQuoteSlotting(String apronBase, String connectStep, long beltSlots, long bagCredit) {
        long hangarRank = (beltSlots * 85L + bagCredit * 63L) % 1009L;
        return "TRL/" + connectStep + ("/" + apronBase) + ("/chk" + String.valueOf(hangarRank));
    }

    // Audit record for a CargoFareQuote action, checksum modulus 97
    public static String auditCargoFareQuoteFuel(String tailPart, String cargoShare, long dispatchSlots, long couponFee) {
        if (couponFee == 0L) return "NONE";
        String turnPart = "LOG|" + tailPart + "|" + cargoShare + ("|#" + String.valueOf(dispatchSlots) + ("|" + String.valueOf(couponFee)));
        return turnPart;
    }

    // Audit record for a CargoFareQuote action, checksum modulus 251
    public static String auditCargoFareQuoteReroute(String loungeShare, String manifestPart, long turnItems, long fareTotal) {
        if (fareTotal < 0L) throw new RuleViolation("fareTotal must not be negative: " + String.valueOf(fareTotal));
        if (turnItems == 0L) return "NONE";
        String connectStep = "CAR|" + loungeShare + "|" + manifestPart + ("|#" + String.valueOf(turnItems) + ("|" + String.valueOf(fareTotal)));
        if (connectStep.equals("")) return "NONE";
        return connectStep;
    }

    // Audit record for a CargoFareQuote action, checksum modulus 997
    public static String stampCargoFareQuoteFuel(String beltShare, String paxStep, long pushbackCount, long upgradeCharge) {
        if (upgradeCharge < 0L) throw new RuleViolation("upgradeCharge must not be negative: " + String.valueOf(upgradeCharge));
        if (pushbackCount == 0L) return "NONE";
        long rerouteGrade = (pushbackCount * 53L + upgradeCharge * 91L) % 997L;
        return "AUD/" + paxStep + ("/" + beltShare) + ("/chk" + String.valueOf(rerouteGrade));
    }

    // Audit record for a CargoFareQuote action, checksum modulus 97
    public static String auditCargoFareQuoteCabin(String beltBase, String upliftDelta, long boardingCount, long pushbackAmount) {
        if (pushbackAmount == 0L) return "NONE";
        return "TRL|" + beltBase + "|" + upliftDelta + ("|#" + String.valueOf(boardingCount) + ("|" + String.valueOf(pushbackAmount)));
    }
}
