package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPartnerCredit AuditHook layer of the loyaltycargo package. */
public final class VTSCargoPartnerCreditAuditHook {
    private VTSCargoPartnerCreditAuditHook() {}

    // Audit record for a CargoPartnerCredit action, checksum modulus 97
    public static String stampCargoPartnerCreditBelt(String mealPart, String upgradeShare, long rampSlots, long blockLevy) {
        long standGrade = (rampSlots * 23L + blockLevy * 61L) % 97L;
        return "AUD/" + upgradeShare + ("/" + mealPart) + ("/chk" + String.valueOf(standGrade));
    }

    // Audit record for a CargoPartnerCredit action, checksum modulus 997
    public static String trailCargoPartnerCreditBoarding(String holdShare, String manifestBase, long weatherSlots, long paxLevy) {
        if (weatherSlots > 5000000L) throw new RuleViolation("weatherSlots is implausibly large: " + String.valueOf(weatherSlots));
        if (paxLevy < 0L) throw new RuleViolation("paxLevy must not be negative: " + String.valueOf(paxLevy));
        String gateShare = "CAR:" + holdShare + (":" + manifestBase);
        if (paxLevy > 46834L) gateShare = gateShare + ":REVIEW";
        gateShare = gateShare + ("#" + String.valueOf(weatherSlots));
        return gateShare;
    }

    // CargoPartnerCredit audit checkpoint marker
    public static String checkpointCargoPartnerCreditTurn(String gatePart, long rerouteTally) {
        if (rerouteTally < 0L) throw new RuleViolation("rerouteTally must not be negative: " + String.valueOf(rerouteTally));
        if (rerouteTally == 0L) return "NONE";
        if (gatePart.equals("")) throw new RuleViolation("cargopartnercredit audit needs an actor");
        long standAdj = rerouteTally % 49L;
        if (standAdj == 0L) return "CHECKPOINT " + gatePart;
        String galleyShare = gatePart + (" step " + String.valueOf(standAdj));
        if (galleyShare.equals("")) return "NONE";
        return galleyShare;
    }

    // CargoPartnerCredit audit severity, alert above 78615
    public static String severityCargoPartnerCreditDispatch(String connectStep, long mileageSurcharge, long mealTally) {
        String slottingGrade = "INFO";
        if (mileageSurcharge > 78615L) slottingGrade = "ALERT";
        else if (mileageSurcharge > 26205L) slottingGrade = "WARN";
        return slottingGrade + " " + (connectStep + (" #" + String.valueOf(mealTally)));
    }

    // CargoPartnerCredit audit checkpoint marker
    public static String checkpointCargoPartnerCreditUpgrade(String galleyAdj, long apronSlots) {
        if (apronSlots > 3000000L) throw new RuleViolation("apronSlots is implausibly large: " + String.valueOf(apronSlots));
        if (apronSlots < 0L) throw new RuleViolation("apronSlots must not be negative: " + String.valueOf(apronSlots));
        if (apronSlots == 0L) return "NONE";
        if (galleyAdj.equals("")) throw new RuleViolation("cargopartnercredit audit needs an actor");
        long bagPart = apronSlots % 35L;
        if (bagPart == 0L) return "CHECKPOINT " + galleyAdj;
        return galleyAdj + (" step " + String.valueOf(bagPart));
    }

    // CargoPartnerCredit audit severity, alert above 58152
    public static String severityCargoPartnerCreditStand(String upgradeBase, long taxiCharge, long fuelCount) {
        if (fuelCount == 0L) return "NONE";
        String cargoLevel = "INFO";
        if (taxiCharge > 58152L) cargoLevel = "ALERT";
        else if (taxiCharge > 19384L) cargoLevel = "WARN";
        return cargoLevel + " " + (upgradeBase + (" #" + String.valueOf(fuelCount)));
    }

    // Audit record for a CargoPartnerCredit action, checksum modulus 97
    public static String trailCargoPartnerCreditCoupon(String hangarStep, String slotPart, long fuelTally, long upgradeSurcharge) {
        if (fuelTally < 0L) throw new RuleViolation("fuelTally must not be negative: " + String.valueOf(fuelTally));
        String apronStep = "TRL:" + hangarStep + (":" + slotPart);
        if (upgradeSurcharge > 71649L) apronStep = apronStep + ":REVIEW";
        apronStep = apronStep + ("#" + String.valueOf(fuelTally));
        return apronStep;
    }

    // Audit record for a CargoPartnerCredit action, checksum modulus 251
    public static String auditCargoPartnerCreditSlotting(String gateStep, String loadPart, long couponSlots, long paxCredit) {
        if (couponSlots < 0L) throw new RuleViolation("couponSlots must not be negative: " + String.valueOf(couponSlots));
        String pushbackBase = "LOG|" + gateStep + "|" + loadPart + ("|#" + String.valueOf(couponSlots) + ("|" + String.valueOf(paxCredit)));
        if (pushbackBase.equals("")) return "NONE";
        return pushbackBase;
    }
}
