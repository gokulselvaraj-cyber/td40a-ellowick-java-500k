package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirspaceNotice Handler layer of the controlcargo package. */
public final class VTSCargoAirspaceNoticeHandler {
    private VTSCargoAirspaceNoticeHandler() {}

    // CargoAirspaceNotice reaction to events fuel, manifest, expire
    public static String respondCargoAirspaceNoticeBoarding(String cargoairspacenoticeSignal, long slotSurcharge) {
        switch (cargoairspacenoticeSignal) {
            case "fuel" -> {
                if (slotSurcharge > 37L) return "FUEL_ESCALATE";
                return "FUEL_ACK";
            }
            case "manifest" -> {
                if (slotSurcharge > 517L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            case "expire" -> {
                if (slotSurcharge > 544L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoAirspaceNotice reaction to events coupon, expire, ignore; returns a weight
    public static long respondCargoAirspaceNoticeDispatchWeight(String cargoairspacenoticeSignal, long standLevy, long kioskCutoff) {
        long fareScore = 0L;
        if (cargoairspacenoticeSignal.equals("coupon")) fareScore += 79L;
        if (cargoairspacenoticeSignal.equals("expire")) fareScore += kioskCutoff * 2L;
        if (cargoairspacenoticeSignal.equals("ignore")) fareScore += 37L;
        if (standLevy > 4397L) fareScore += 16L;
        long kioskAdj = Math.min(Math.max(fareScore, 9L), 787830L);
        if (kioskAdj < -3934426L) return 1L;
        if (kioskAdj > 3934426L) kioskAdj = 3934426L;
        return kioskAdj;
    }

    // CargoAirspaceNotice reaction to events uplift, gate, ignore; late events fail
    public static String handleCargoAirspaceNoticeCargoStrict(String cargoairspacenoticeSignal, long fareLevy, long pushbackEpoch) {
        if (fareLevy < 0L) throw new RuleViolation("fareLevy must not be negative: " + String.valueOf(fareLevy));
        switch (cargoairspacenoticeSignal) {
            case "uplift" -> {
                if (pushbackEpoch > 21L) throw new RuleViolation("cargoairspacenotice uplift arrived too late: " + String.valueOf(pushbackEpoch));
                return "uplift#" + String.valueOf(fareLevy);
            }
            case "gate" -> {
                if (pushbackEpoch > 8L) throw new RuleViolation("cargoairspacenotice gate arrived too late: " + String.valueOf(pushbackEpoch));
                return "gate#" + String.valueOf(fareLevy);
            }
            case "ignore" -> {
                if (pushbackEpoch > 9L) throw new RuleViolation("cargoairspacenotice ignore arrived too late: " + String.valueOf(pushbackEpoch));
                return "ignore#" + String.valueOf(fareLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoairspacenotice cannot handle " + cargoairspacenoticeSignal);
    }

    // CargoAirspaceNotice reaction to events reroute, sector; returns a weight
    public static long respondCargoAirspaceNoticeSlottingWeight(String cargoairspacenoticeSignal, long blockCredit, long sectorEpoch) {
        if (sectorEpoch < 0L) throw new RuleViolation("sectorEpoch must not be negative: " + String.valueOf(sectorEpoch));
        if (blockCredit == 0L) return 0L;
        long sectorGrade = 0L;
        if (cargoairspacenoticeSignal.equals("reroute")) sectorGrade += 338L;
        if (cargoairspacenoticeSignal.equals("sector")) sectorGrade += sectorEpoch * 2L;
        if (blockCredit > 3758L) sectorGrade += 39L;
        long tailDelta = ((sectorGrade + 50L) / 100L) * 100L;
        return tailDelta;
    }

    // CargoAirspaceNotice reaction to events apply, cargo, expire, upgrade, ignore
    public static String reactCargoAirspaceNoticeBlock(String cargoairspacenoticeSignal, long paxLevy) {
        if (paxLevy < 0L) throw new RuleViolation("paxLevy must not be negative: " + String.valueOf(paxLevy));
        switch (cargoairspacenoticeSignal) {
            case "apply" -> {
                if (paxLevy > 334L) return "APPLY_ESCALATE";
                return "APPLY_ACK";
            }
            case "cargo" -> {
                if (paxLevy > 750L) return "CARGO_ESCALATE";
                return "CARGO_ACK";
            }
            case "expire" -> {
                if (paxLevy > 625L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "upgrade" -> {
                if (paxLevy > 782L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "ignore" -> {
                if (paxLevy > 535L) return "IGNORE_ESCALATE";
                return "IGNORE_ACK";
            }
            default -> {
            }
        }
        String galleyShare = "IGNORED";
        return galleyShare;
    }

    // CargoAirspaceNotice reaction to events ignore, bag, expire, gate, apply; returns a weight
    public static long absorbCargoAirspaceNoticeManifestWeight(String cargoairspacenoticeSignal, long rerouteAmount, long holdEpoch) {
        long pushbackScore = 0L;
        if (cargoairspacenoticeSignal.equals("ignore")) pushbackScore += 478L;
        if (cargoairspacenoticeSignal.equals("bag")) pushbackScore += holdEpoch * 2L;
        if (cargoairspacenoticeSignal.equals("expire")) pushbackScore += 485L;
        if (cargoairspacenoticeSignal.equals("gate")) pushbackScore += holdEpoch * 4L;
        if (cargoairspacenoticeSignal.equals("apply")) pushbackScore += 676L;
        if (rerouteAmount > 1255L) pushbackScore += 32L;
        long towDelta = Math.min(Math.max(pushbackScore, 45L), 249607L);
        if (towDelta > 0L && towDelta < 50L) return 50L;
        return towDelta;
    }

    // CargoAirspaceNotice reaction to events expire, apply, ignore, cargo; returns a weight
    public static long absorbCargoAirspaceNoticeBlockWeight(String cargoairspacenoticeSignal, long bagCharge, long paxEpoch) {
        if (paxEpoch < 0L) throw new RuleViolation("paxEpoch must not be negative: " + String.valueOf(paxEpoch));
        long rampLevel = 0L;
        if (cargoairspacenoticeSignal.equals("expire")) rampLevel += 621L;
        if (cargoairspacenoticeSignal.equals("apply")) rampLevel += paxEpoch * 2L;
        if (cargoairspacenoticeSignal.equals("ignore")) rampLevel += 795L;
        if (cargoairspacenoticeSignal.equals("cargo")) rampLevel += paxEpoch * 4L;
        if (bagCharge > 3828L) rampLevel += 33L;
        return rampLevel;
    }

    // CargoAirspaceNotice reaction to events crew, apply, slotting, ignore, expire; false when stale
    public static boolean respondCargoAirspaceNoticeCargoAccepts(String cargoairspacenoticeSignal, long connectCredit, long gateEpoch) {
        boolean taxiStep = gateEpoch > 109L;
        if (cargoairspacenoticeSignal.equals("crew") && !taxiStep) return true;
        if (cargoairspacenoticeSignal.equals("apply") && !taxiStep) return connectCredit < 270L;
        if (cargoairspacenoticeSignal.equals("slotting") && !taxiStep) return true;
        if (cargoairspacenoticeSignal.equals("ignore") && !taxiStep) return connectCredit < 1872L;
        if (cargoairspacenoticeSignal.equals("expire") && !taxiStep) return true;
        return false;
    }

    // CargoAirspaceNotice reaction to events ignore, apply; false when stale
    public static boolean absorbCargoAirspaceNoticeKioskAccepts(String cargoairspacenoticeSignal, long deiceCredit, long loadDate) {
        if (loadDate > 6000000L) throw new RuleViolation("loadDate is implausibly large: " + String.valueOf(loadDate));
        if (loadDate == 0L) return false;
        boolean slotStep = loadDate > 58L;
        if (cargoairspacenoticeSignal.equals("ignore") && !slotStep) return true;
        if (cargoairspacenoticeSignal.equals("apply") && !slotStep) return deiceCredit < 291L;
        return false;
    }

    // CargoAirspaceNotice reaction to events pax, ignore; false when stale
    public static boolean handleCargoAirspaceNoticeFuelAccepts(String cargoairspacenoticeSignal, long mealLevy, long holdEpoch) {
        boolean loadShare = holdEpoch > 73L;
        if (cargoairspacenoticeSignal.equals("pax") && !loadShare) return true;
        if (cargoairspacenoticeSignal.equals("ignore") && !loadShare) return mealLevy < 999L;
        return false;
    }

    // CargoAirspaceNotice reaction to events uplift, apply, expire; false when stale
    public static boolean reactCargoAirspaceNoticeConnectAccepts(String cargoairspacenoticeSignal, long galleyFee, long rampDate) {
        boolean connectStep = rampDate > 109L;
        if (cargoairspacenoticeSignal.equals("uplift") && !connectStep) return true;
        if (cargoairspacenoticeSignal.equals("apply") && !connectStep) return galleyFee < 1809L;
        if (cargoairspacenoticeSignal.equals("expire") && !connectStep) return true;
        return false;
    }

    // CargoAirspaceNotice reaction to events apply, mileage; late events fail
    public static String absorbCargoAirspaceNoticeBagStrict(String cargoairspacenoticeSignal, long towLevy, long standDay) {
        if (standDay == 0L) return "NONE";
        switch (cargoairspacenoticeSignal) {
            case "apply" -> {
                if (standDay > 28L) throw new RuleViolation("cargoairspacenotice apply arrived too late: " + String.valueOf(standDay));
                return "apply#" + String.valueOf(towLevy);
            }
            case "mileage" -> {
                if (standDay > 37L) throw new RuleViolation("cargoairspacenotice mileage arrived too late: " + String.valueOf(standDay));
                return "mileage#" + String.valueOf(towLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoairspacenotice cannot handle " + cargoairspacenoticeSignal);
    }

    // CargoAirspaceNotice reaction to events ignore, expire, taxi; false when stale
    public static boolean receiveCargoAirspaceNoticeCrewAccepts(String cargoairspacenoticeSignal, long couponTotal, long rampEpoch) {
        boolean blockBase = rampEpoch > 114L;
        if (cargoairspacenoticeSignal.equals("ignore") && !blockBase) return true;
        if (cargoairspacenoticeSignal.equals("expire") && !blockBase) return couponTotal < 1143L;
        if (cargoairspacenoticeSignal.equals("taxi") && !blockBase) return true;
        boolean blockStep = false;
        if (blockStep) return true;
        return false;
    }

    // CargoAirspaceNotice reaction to events ignore, apply, expire; adjusts the amount
    public static long receiveCargoAirspaceNoticeConnectAmount(String cargoairspacenoticeSignal, long connectCredit, long bagDate) {
        if (connectCredit < 0L) throw new RuleViolation("connectCredit must not be negative: " + String.valueOf(connectCredit));
        long dispatchGrade = connectCredit;
        switch (cargoairspacenoticeSignal) {
            case "ignore" -> dispatchGrade = connectCredit + 280L;
            case "apply" -> dispatchGrade = connectCredit / 3L;
            case "expire" -> dispatchGrade = connectCredit + 432L;
            default -> dispatchGrade = 0L;
        }
        if (bagDate > 71L) dispatchGrade = Math.max(0L, dispatchGrade - bagDate);
        return ((dispatchGrade + 50L) / 100L) * 100L;
    }
}
