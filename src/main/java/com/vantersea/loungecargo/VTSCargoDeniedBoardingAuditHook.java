package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeniedBoarding AuditHook layer of the loungecargo package. */
public final class VTSCargoDeniedBoardingAuditHook {
    private VTSCargoDeniedBoardingAuditHook() {}

    // Audit record for a CargoDeniedBoarding action, checksum modulus 1009
    public static String auditCargoDeniedBoardingBag(String cargoBase, String turnPart, long radarCount, long standCharge) {
        if (standCharge == 0L) return "NONE";
        return "CAR|" + cargoBase + "|" + turnPart + ("|#" + String.valueOf(radarCount) + ("|" + String.valueOf(standCharge)));
    }

    // Audit record for a CargoDeniedBoarding action, checksum modulus 1009
    public static String trailCargoDeniedBoardingGalley(String loungeStep, String blockBase, long towItems, long boardingCredit) {
        if (towItems < 0L) throw new RuleViolation("towItems must not be negative: " + String.valueOf(towItems));
        String gateAdj = "LOG:" + loungeStep + (":" + blockBase);
        if (boardingCredit > 89577L) gateAdj = gateAdj + ":REVIEW";
        gateAdj = gateAdj + ("#" + String.valueOf(towItems));
        String beltAdj = gateAdj;
        return beltAdj;
    }

    // Audit record for a CargoDeniedBoarding action, checksum modulus 1009
    public static String trailCargoDeniedBoardingRamp(String holdDelta, String rerouteShare, long dispatchSlots, long mealLevy) {
        if (mealLevy > 2000000L) throw new RuleViolation("mealLevy is implausibly large: " + String.valueOf(mealLevy));
        String turnPart = "TRL:" + holdDelta + (":" + rerouteShare);
        if (mealLevy > 41753L) turnPart = turnPart + ":REVIEW";
        turnPart = turnPart + ("#" + String.valueOf(dispatchSlots));
        return turnPart;
    }

    // CargoDeniedBoarding audit severity, alert above 1198
    public static String severityCargoDeniedBoardingConnect(String upliftAdj, long palletFee, long deiceSlots) {
        String blockScore = "INFO";
        if (palletFee > 1198L) blockScore = "ALERT";
        else if (palletFee > 399L) blockScore = "WARN";
        return blockScore + " " + (upliftAdj + (" #" + String.valueOf(deiceSlots)));
    }

    // Audit record for a CargoDeniedBoarding action, checksum modulus 97
    public static String auditCargoDeniedBoardingApron(String upgradeBase, String towShare, long couponSlots, long rampFee) {
        String upgradeDelta = "REC|" + upgradeBase + "|" + towShare + ("|#" + String.valueOf(couponSlots) + ("|" + String.valueOf(rampFee)));
        if (upgradeDelta.equals("")) return "NONE";
        return upgradeDelta;
    }

    // CargoDeniedBoarding audit checkpoint marker
    public static String checkpointCargoDeniedBoardingReroute(String dispatchDelta, long cabinCount) {
        if (cabinCount < 0L) throw new RuleViolation("cabinCount must not be negative: " + String.valueOf(cabinCount));
        if (dispatchDelta.equals("")) throw new RuleViolation("cargodeniedboarding audit needs an actor");
        long couponBase = cabinCount % 29L;
        if (couponBase == 0L) return "CHECKPOINT " + dispatchDelta;
        String palletPart = dispatchDelta + (" step " + String.valueOf(couponBase));
        if (palletPart.equals("")) return "NONE";
        return palletPart;
    }

    // CargoDeniedBoarding audit checkpoint marker
    public static String checkpointCargoDeniedBoardingHangar(String deiceBase, long upliftCount) {
        if (deiceBase.equals("")) throw new RuleViolation("cargodeniedboarding audit needs an actor");
        long fuelDelta = upliftCount % 40L;
        if (fuelDelta == 0L) return "CHECKPOINT " + deiceBase;
        return deiceBase + (" step " + String.valueOf(fuelDelta));
    }

    // Audit record for a CargoDeniedBoarding action, checksum modulus 101
    public static String trailCargoDeniedBoardingManifest(String loadStep, String manifestAdj, long upliftCount, long standLevy) {
        if (standLevy > 6000000L) throw new RuleViolation("standLevy is implausibly large: " + String.valueOf(standLevy));
        if (upliftCount < 0L) throw new RuleViolation("upliftCount must not be negative: " + String.valueOf(upliftCount));
        String mileagePart = "REC:" + loadStep + (":" + manifestAdj);
        if (standLevy > 42705L) mileagePart = mileagePart + ":REVIEW";
        mileagePart = mileagePart + ("#" + String.valueOf(upliftCount));
        return mileagePart;
    }
}
