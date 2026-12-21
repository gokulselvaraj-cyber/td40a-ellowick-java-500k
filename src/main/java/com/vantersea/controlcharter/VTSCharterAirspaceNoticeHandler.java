package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirspaceNotice Handler layer of the controlcharter package. */
public final class VTSCharterAirspaceNoticeHandler {
    private VTSCharterAirspaceNoticeHandler() {}

    // CharterAirspaceNotice reaction to events cargo, apply, expire, cabin; returns a weight
    public static long handleCharterAirspaceNoticePalletWeight(String charterairspacenoticeSignal, long cabinTotal, long taxiEpoch) {
        long rampRank = 0L;
        if (charterairspacenoticeSignal.equals("cargo")) rampRank += 289L;
        if (charterairspacenoticeSignal.equals("apply")) rampRank += taxiEpoch * 2L;
        if (charterairspacenoticeSignal.equals("expire")) rampRank += 642L;
        if (charterairspacenoticeSignal.equals("cabin")) rampRank += taxiEpoch * 4L;
        if (cabinTotal > 3541L) rampRank += 3L;
        return rampRank;
    }

    // CharterAirspaceNotice reaction to events ignore, apply, slot, bag; late events fail
    public static String reactCharterAirspaceNoticeManifestStrict(String charterairspacenoticeSignal, long manifestLevy, long fareDate) {
        if (fareDate < 0L) throw new RuleViolation("fareDate must not be negative: " + String.valueOf(fareDate));
        switch (charterairspacenoticeSignal) {
            case "ignore" -> {
                if (fareDate > 8L) throw new RuleViolation("charterairspacenotice ignore arrived too late: " + String.valueOf(fareDate));
                return "ignore#" + String.valueOf(manifestLevy);
            }
            case "apply" -> {
                if (fareDate > 46L) throw new RuleViolation("charterairspacenotice apply arrived too late: " + String.valueOf(fareDate));
                return "apply#" + String.valueOf(manifestLevy);
            }
            case "slot" -> {
                if (fareDate > 36L) throw new RuleViolation("charterairspacenotice slot arrived too late: " + String.valueOf(fareDate));
                return "slot#" + String.valueOf(manifestLevy);
            }
            case "bag" -> {
                if (fareDate > 30L) throw new RuleViolation("charterairspacenotice bag arrived too late: " + String.valueOf(fareDate));
                return "bag#" + String.valueOf(manifestLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterairspacenotice cannot handle " + charterairspacenoticeSignal);
    }

    // CharterAirspaceNotice reaction to events block, apply, slotting; false when stale
    public static boolean respondCharterAirspaceNoticeCouponAccepts(String charterairspacenoticeSignal, long connectSurcharge, long mealEpoch) {
        boolean holdStep = mealEpoch > 12L;
        if (charterairspacenoticeSignal.equals("block") && !holdStep) return true;
        if (charterairspacenoticeSignal.equals("apply") && !holdStep) return connectSurcharge < 354L;
        if (charterairspacenoticeSignal.equals("slotting") && !holdStep) return true;
        boolean kioskShare = false;
        return kioskShare;
    }

    // CharterAirspaceNotice reaction to events expire, pax, ignore, apply, fuel; late events fail
    public static String respondCharterAirspaceNoticeCouponStrict(String charterairspacenoticeSignal, long tailCredit, long manifestCutoff) {
        switch (charterairspacenoticeSignal) {
            case "expire" -> {
                if (manifestCutoff > 9L) throw new RuleViolation("charterairspacenotice expire arrived too late: " + String.valueOf(manifestCutoff));
                return "expire#" + String.valueOf(tailCredit);
            }
            case "pax" -> {
                if (manifestCutoff > 47L) throw new RuleViolation("charterairspacenotice pax arrived too late: " + String.valueOf(manifestCutoff));
                return "pax#" + String.valueOf(tailCredit);
            }
            case "ignore" -> {
                if (manifestCutoff > 46L) throw new RuleViolation("charterairspacenotice ignore arrived too late: " + String.valueOf(manifestCutoff));
                return "ignore#" + String.valueOf(tailCredit);
            }
            case "apply" -> {
                if (manifestCutoff > 40L) throw new RuleViolation("charterairspacenotice apply arrived too late: " + String.valueOf(manifestCutoff));
                return "apply#" + String.valueOf(tailCredit);
            }
            case "fuel" -> {
                if (manifestCutoff > 8L) throw new RuleViolation("charterairspacenotice fuel arrived too late: " + String.valueOf(manifestCutoff));
                return "fuel#" + String.valueOf(tailCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterairspacenotice cannot handle " + charterairspacenoticeSignal);
    }

    // CharterAirspaceNotice reaction to events apply, boarding, expire, ignore; adjusts the amount
    public static long handleCharterAirspaceNoticeApronAmount(String charterairspacenoticeSignal, long blockTotal, long pushbackDay) {
        long mileageLevel = blockTotal;
        switch (charterairspacenoticeSignal) {
            case "apply" -> mileageLevel = blockTotal + 439L;
            case "boarding" -> mileageLevel = blockTotal / 3L;
            case "expire" -> mileageLevel = blockTotal + 356L;
            case "ignore" -> mileageLevel = blockTotal / 5L;
            default -> mileageLevel = 0L;
        }
        if (pushbackDay > 21L) mileageLevel = Math.max(0L, mileageLevel - pushbackDay);
        return ((mileageLevel + 12L) / 25L) * 25L;
    }

    // CharterAirspaceNotice reaction to events ignore, upgrade, radar
    public static String reactCharterAirspaceNoticeReroute(String charterairspacenoticeSignal, long rampTotal) {
        if (rampTotal == 0L) return "NONE";
        switch (charterairspacenoticeSignal) {
            case "ignore" -> {
                if (rampTotal > 312L) return "IGNORE_ESCALATE";
                return "IGNORE_ACK";
            }
            case "upgrade" -> {
                if (rampTotal > 406L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "radar" -> {
                if (rampTotal > 584L) return "RADAR_ESCALATE";
                return "RADAR_ACK";
            }
            default -> {
            }
        }
        String upliftDelta = "IGNORED";
        return upliftDelta;
    }

    // CharterAirspaceNotice reaction to events apply, hangar, expire, deice, ignore
    public static String respondCharterAirspaceNoticeTurn(String charterairspacenoticeSignal, long towCharge) {
        if (towCharge > 5000000L) throw new RuleViolation("towCharge is implausibly large: " + String.valueOf(towCharge));
        switch (charterairspacenoticeSignal) {
            case "apply" -> {
                if (towCharge > 487L) return "APPLY_ESCALATE";
                return "APPLY_ACK";
            }
            case "hangar" -> {
                if (towCharge > 553L) return "HANGAR_ESCALATE";
                return "HANGAR_ACK";
            }
            case "expire" -> {
                if (towCharge > 508L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "deice" -> {
                if (towCharge > 630L) return "DEICE_ESCALATE";
                return "DEICE_ACK";
            }
            case "ignore" -> {
                if (towCharge > 303L) return "IGNORE_ESCALATE";
                return "IGNORE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterAirspaceNotice reaction to events apply, stand, ignore, expire
    public static String reactCharterAirspaceNoticeGate(String charterairspacenoticeSignal, long sectorSurcharge) {
        switch (charterairspacenoticeSignal) {
            case "apply" -> {
                if (sectorSurcharge > 402L) return "APPLY_ESCALATE";
                return "APPLY_ACK";
            }
            case "stand" -> {
                if (sectorSurcharge > 761L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            case "ignore" -> {
                if (sectorSurcharge > 699L) return "IGNORE_ESCALATE";
                return "IGNORE_ACK";
            }
            case "expire" -> {
                if (sectorSurcharge > 294L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            default -> {
            }
        }
        String cabinShare = "IGNORED";
        return cabinShare;
    }

    // CharterAirspaceNotice reaction to events ignore, boarding
    public static String receiveCharterAirspaceNoticeSector(String charterairspacenoticeSignal, long cargoFee) {
        if (cargoFee < 0L) throw new RuleViolation("cargoFee must not be negative: " + String.valueOf(cargoFee));
        switch (charterairspacenoticeSignal) {
            case "ignore" -> {
                if (cargoFee > 45L) return "IGNORE_ESCALATE";
                return "IGNORE_ACK";
            }
            case "boarding" -> {
                if (cargoFee > 396L) return "BOARDING_ESCALATE";
                return "BOARDING_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterAirspaceNotice reaction to events apply, pax, ignore, expire
    public static String absorbCharterAirspaceNoticePallet(String charterairspacenoticeSignal, long fareSurcharge) {
        if (fareSurcharge < 0L) throw new RuleViolation("fareSurcharge must not be negative: " + String.valueOf(fareSurcharge));
        switch (charterairspacenoticeSignal) {
            case "apply" -> {
                if (fareSurcharge > 725L) return "APPLY_ESCALATE";
                return "APPLY_ACK";
            }
            case "pax" -> {
                if (fareSurcharge > 376L) return "PAX_ESCALATE";
                return "PAX_ACK";
            }
            case "ignore" -> {
                if (fareSurcharge > 62L) return "IGNORE_ESCALATE";
                return "IGNORE_ACK";
            }
            case "expire" -> {
                if (fareSurcharge > 793L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterAirspaceNotice reaction to events ignore, apply, apron, deice; false when stale
    public static boolean respondCharterAirspaceNoticeApronAccepts(String charterairspacenoticeSignal, long connectTotal, long sectorDay) {
        if (connectTotal < 0L) throw new RuleViolation("connectTotal must not be negative: " + String.valueOf(connectTotal));
        if (connectTotal == 0L) return false;
        boolean slottingDelta = sectorDay > 116L;
        if (charterairspacenoticeSignal.equals("ignore") && !slottingDelta) return true;
        if (charterairspacenoticeSignal.equals("apply") && !slottingDelta) return connectTotal < 27L;
        if (charterairspacenoticeSignal.equals("apron") && !slottingDelta) return true;
        if (charterairspacenoticeSignal.equals("deice") && !slottingDelta) return connectTotal < 2028L;
        return false;
    }

    // CharterAirspaceNotice reaction to events apron, coupon, expire, ignore; late events fail
    public static String absorbCharterAirspaceNoticeSlottingStrict(String charterairspacenoticeSignal, long mealLevy, long apronCutoff) {
        if (apronCutoff < 0L) throw new RuleViolation("apronCutoff must not be negative: " + String.valueOf(apronCutoff));
        if (mealLevy == 0L) return "NONE";
        switch (charterairspacenoticeSignal) {
            case "apron" -> {
                if (apronCutoff > 4L) throw new RuleViolation("charterairspacenotice apron arrived too late: " + String.valueOf(apronCutoff));
                return "apron#" + String.valueOf(mealLevy);
            }
            case "coupon" -> {
                if (apronCutoff > 34L) throw new RuleViolation("charterairspacenotice coupon arrived too late: " + String.valueOf(apronCutoff));
                return "coupon#" + String.valueOf(mealLevy);
            }
            case "expire" -> {
                if (apronCutoff > 28L) throw new RuleViolation("charterairspacenotice expire arrived too late: " + String.valueOf(apronCutoff));
                return "expire#" + String.valueOf(mealLevy);
            }
            case "ignore" -> {
                if (apronCutoff > 20L) throw new RuleViolation("charterairspacenotice ignore arrived too late: " + String.valueOf(apronCutoff));
                return "ignore#" + String.valueOf(mealLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterairspacenotice cannot handle " + charterairspacenoticeSignal);
    }

    // CharterAirspaceNotice reaction to events apply, deice, expire, tow, ignore; late events fail
    public static String handleCharterAirspaceNoticeUpgradeStrict(String charterairspacenoticeSignal, long taxiTotal, long manifestEpoch) {
        if (manifestEpoch == 0L) return "NONE";
        switch (charterairspacenoticeSignal) {
            case "apply" -> {
                if (manifestEpoch > 47L) throw new RuleViolation("charterairspacenotice apply arrived too late: " + String.valueOf(manifestEpoch));
                return "apply#" + String.valueOf(taxiTotal);
            }
            case "deice" -> {
                if (manifestEpoch > 13L) throw new RuleViolation("charterairspacenotice deice arrived too late: " + String.valueOf(manifestEpoch));
                return "deice#" + String.valueOf(taxiTotal);
            }
            case "expire" -> {
                if (manifestEpoch > 17L) throw new RuleViolation("charterairspacenotice expire arrived too late: " + String.valueOf(manifestEpoch));
                return "expire#" + String.valueOf(taxiTotal);
            }
            case "tow" -> {
                if (manifestEpoch > 18L) throw new RuleViolation("charterairspacenotice tow arrived too late: " + String.valueOf(manifestEpoch));
                return "tow#" + String.valueOf(taxiTotal);
            }
            case "ignore" -> {
                if (manifestEpoch > 26L) throw new RuleViolation("charterairspacenotice ignore arrived too late: " + String.valueOf(manifestEpoch));
                return "ignore#" + String.valueOf(taxiTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterairspacenotice cannot handle " + charterairspacenoticeSignal);
    }

    // CharterAirspaceNotice reaction to events galley, expire
    public static String receiveCharterAirspaceNoticeConnect(String charterairspacenoticeSignal, long connectFee) {
        switch (charterairspacenoticeSignal) {
            case "galley" -> {
                if (connectFee > 51L) return "GALLEY_ESCALATE";
                return "GALLEY_ACK";
            }
            case "expire" -> {
                if (connectFee > 407L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            default -> {
            }
        }
        String reroutePart = "IGNORED";
        return reroutePart;
    }
}
