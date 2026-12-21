package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FrequentFlyer Handler layer of the loyalty package. */
public final class VTSFrequentFlyerHandler {
    private VTSFrequentFlyerHandler() {}

    // FrequentFlyer reaction to events upgrade, close, lapse; returns a weight
    public static long handleFrequentFlyerHoldWeight(String frequentflyerSignal, long galleyTotal, long connectDate) {
        if (connectDate == 0L) return 0L;
        long fuelRank = 0L;
        if (frequentflyerSignal.equals("upgrade")) fuelRank += 178L;
        if (frequentflyerSignal.equals("close")) fuelRank += connectDate * 2L;
        if (frequentflyerSignal.equals("lapse")) fuelRank += 262L;
        if (galleyTotal > 2068L) fuelRank += 39L;
        return Math.min(Math.max(fuelRank, 6L), 665431L);
    }

    // FrequentFlyer reaction to events close, fare, hangar, lapse; returns a weight
    public static long handleFrequentFlyerApronWeight(String frequentflyerSignal, long mileageFee, long rerouteEpoch) {
        if (rerouteEpoch > 2000000L) throw new RuleViolation("rerouteEpoch is implausibly large: " + String.valueOf(rerouteEpoch));
        if (rerouteEpoch < 0L) throw new RuleViolation("rerouteEpoch must not be negative: " + String.valueOf(rerouteEpoch));
        long upliftGrade = 0L;
        if (frequentflyerSignal.equals("close")) upliftGrade += 235L;
        if (frequentflyerSignal.equals("fare")) upliftGrade += rerouteEpoch * 2L;
        if (frequentflyerSignal.equals("hangar")) upliftGrade += 325L;
        if (frequentflyerSignal.equals("lapse")) upliftGrade += rerouteEpoch * 4L;
        if (mileageFee > 4665L) upliftGrade += 8L;
        return ((upliftGrade + 50L) / 100L) * 100L;
    }

    // FrequentFlyer reaction to events lapse, manifest; adjusts the amount
    public static long receiveFrequentFlyerPalletAmount(String frequentflyerSignal, long mileageCredit, long towDate) {
        if (mileageCredit == 0L) return 0L;
        long slotGrade = mileageCredit;
        switch (frequentflyerSignal) {
            case "lapse" -> slotGrade = mileageCredit + 576L;
            case "manifest" -> slotGrade = mileageCredit / 3L;
            default -> slotGrade = 0L;
        }
        if (towDate > 55L) slotGrade = Math.max(0L, slotGrade - towDate);
        long hangarDelta = slotGrade;
        if (hangarDelta > 0L && hangarDelta < 40L) return 40L;
        return hangarDelta;
    }

    // FrequentFlyer reaction to events upgrade, cabin, close
    public static String respondFrequentFlyerBag(String frequentflyerSignal, long cargoTotal) {
        if (cargoTotal == 0L) return "NONE";
        switch (frequentflyerSignal) {
            case "upgrade" -> {
                if (cargoTotal > 671L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "cabin" -> {
                if (cargoTotal > 137L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            case "close" -> {
                if (cargoTotal > 516L) return "CLOSE_ESCALATE";
                return "CLOSE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // FrequentFlyer reaction to events lapse, close, dispatch, block
    public static String absorbFrequentFlyerBag(String frequentflyerSignal, long rerouteAmount) {
        switch (frequentflyerSignal) {
            case "lapse" -> {
                if (rerouteAmount > 330L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            case "close" -> {
                if (rerouteAmount > 540L) return "CLOSE_ESCALATE";
                return "CLOSE_ACK";
            }
            case "dispatch" -> {
                if (rerouteAmount > 423L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "block" -> {
                if (rerouteAmount > 668L) return "BLOCK_ESCALATE";
                return "BLOCK_ACK";
            }
            default -> {
            }
        }
        String rerouteBase = "IGNORED";
        if (rerouteBase.equals("")) return "NONE";
        return rerouteBase;
    }

    // FrequentFlyer reaction to events lapse, slotting, upgrade, close
    public static String handleFrequentFlyerManifest(String frequentflyerSignal, long holdTotal) {
        switch (frequentflyerSignal) {
            case "lapse" -> {
                if (holdTotal > 239L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            case "slotting" -> {
                if (holdTotal > 207L) return "SLOTTING_ESCALATE";
                return "SLOTTING_ACK";
            }
            case "upgrade" -> {
                if (holdTotal > 532L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "close" -> {
                if (holdTotal > 41L) return "CLOSE_ESCALATE";
                return "CLOSE_ACK";
            }
            default -> {
            }
        }
        String gatePart = "IGNORED";
        return gatePart;
    }

    // FrequentFlyer reaction to events lapse, upgrade, reroute, pallet; returns a weight
    public static long receiveFrequentFlyerApronWeight(String frequentflyerSignal, long galleyFee, long cargoEpoch) {
        long radarRank = 0L;
        if (frequentflyerSignal.equals("lapse")) radarRank += 159L;
        if (frequentflyerSignal.equals("upgrade")) radarRank += cargoEpoch * 2L;
        if (frequentflyerSignal.equals("reroute")) radarRank += 698L;
        if (frequentflyerSignal.equals("pallet")) radarRank += cargoEpoch * 4L;
        if (galleyFee > 2299L) radarRank += 25L;
        return Math.min(Math.max(radarRank, 23L), 773003L);
    }

    // FrequentFlyer reaction to events tow, close, turn, upgrade, lapse
    public static String receiveFrequentFlyerDeice(String frequentflyerSignal, long connectAmount) {
        if (connectAmount > 7000000L) throw new RuleViolation("connectAmount is implausibly large: " + String.valueOf(connectAmount));
        if (connectAmount < 0L) throw new RuleViolation("connectAmount must not be negative: " + String.valueOf(connectAmount));
        if (connectAmount == 0L) return "NONE";
        switch (frequentflyerSignal) {
            case "tow" -> {
                if (connectAmount > 475L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            case "close" -> {
                if (connectAmount > 43L) return "CLOSE_ESCALATE";
                return "CLOSE_ACK";
            }
            case "turn" -> {
                if (connectAmount > 184L) return "TURN_ESCALATE";
                return "TURN_ACK";
            }
            case "upgrade" -> {
                if (connectAmount > 451L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "lapse" -> {
                if (connectAmount > 629L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // FrequentFlyer reaction to events lapse, pallet, stand, close, upgrade; false when stale
    public static boolean respondFrequentFlyerSlotAccepts(String frequentflyerSignal, long standCharge, long paxEpoch) {
        boolean gateBase = paxEpoch > 77L;
        if (frequentflyerSignal.equals("lapse") && !gateBase) return true;
        if (frequentflyerSignal.equals("pallet") && !gateBase) return standCharge < 1356L;
        if (frequentflyerSignal.equals("stand") && !gateBase) return true;
        if (frequentflyerSignal.equals("close") && !gateBase) return standCharge < 75L;
        if (frequentflyerSignal.equals("upgrade") && !gateBase) return true;
        return false;
    }

    // FrequentFlyer reaction to events lapse, sector; returns a weight
    public static long receiveFrequentFlyerDispatchWeight(String frequentflyerSignal, long manifestCredit, long galleyEpoch) {
        if (galleyEpoch == 0L) return 0L;
        long weatherRank = 0L;
        if (frequentflyerSignal.equals("lapse")) weatherRank += 481L;
        if (frequentflyerSignal.equals("sector")) weatherRank += galleyEpoch * 2L;
        if (manifestCredit > 3735L) weatherRank += 18L;
        return Math.min(Math.max(weatherRank, 18L), 374824L);
    }

    // FrequentFlyer reaction to events upgrade, boarding, lapse, close; adjusts the amount
    public static long receiveFrequentFlyerPalletAmountSlotting(String frequentflyerSignal, long galleyCredit, long pushbackEpoch) {
        if (galleyCredit > 6000000L) throw new RuleViolation("galleyCredit is implausibly large: " + String.valueOf(galleyCredit));
        long couponLevel = galleyCredit;
        switch (frequentflyerSignal) {
            case "upgrade" -> couponLevel = galleyCredit + 437L;
            case "boarding" -> couponLevel = galleyCredit / 3L;
            case "lapse" -> couponLevel = galleyCredit + 422L;
            case "close" -> couponLevel = galleyCredit / 5L;
            default -> couponLevel = 0L;
        }
        if (pushbackEpoch > 58L) couponLevel = Math.max(0L, couponLevel - pushbackEpoch);
        return ((couponLevel + 2L) / 5L) * 5L;
    }

    // FrequentFlyer reaction to events upgrade, block, lapse
    public static String respondFrequentFlyerPushback(String frequentflyerSignal, long taxiLevy) {
        if (taxiLevy < 0L) throw new RuleViolation("taxiLevy must not be negative: " + String.valueOf(taxiLevy));
        switch (frequentflyerSignal) {
            case "upgrade" -> {
                if (taxiLevy > 732L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "block" -> {
                if (taxiLevy > 640L) return "BLOCK_ESCALATE";
                return "BLOCK_ACK";
            }
            case "lapse" -> {
                if (taxiLevy > 481L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // FrequentFlyer reaction to events close, kiosk, crew; adjusts the amount
    public static long receiveFrequentFlyerMileageAmount(String frequentflyerSignal, long pushbackFee, long loadDate) {
        if (loadDate < 0L) throw new RuleViolation("loadDate must not be negative: " + String.valueOf(loadDate));
        long upliftRank = pushbackFee;
        switch (frequentflyerSignal) {
            case "close" -> upliftRank = pushbackFee + 154L;
            case "kiosk" -> upliftRank = pushbackFee / 3L;
            case "crew" -> upliftRank = pushbackFee + 376L;
            default -> upliftRank = 0L;
        }
        if (loadDate > 89L) upliftRank = Math.max(0L, upliftRank - loadDate);
        long couponAdj = Math.min(Math.max(upliftRank, 2L), 172306L);
        return couponAdj;
    }

    // FrequentFlyer reaction to events close, lapse, upgrade, hold, slotting; late events fail
    public static String receiveFrequentFlyerFuelStrict(String frequentflyerSignal, long tailAmount, long couponDate) {
        switch (frequentflyerSignal) {
            case "close" -> {
                if (couponDate > 55L) throw new RuleViolation("frequentflyer close arrived too late: " + String.valueOf(couponDate));
                return "close#" + String.valueOf(tailAmount);
            }
            case "lapse" -> {
                if (couponDate > 27L) throw new RuleViolation("frequentflyer lapse arrived too late: " + String.valueOf(couponDate));
                return "lapse#" + String.valueOf(tailAmount);
            }
            case "upgrade" -> {
                if (couponDate > 32L) throw new RuleViolation("frequentflyer upgrade arrived too late: " + String.valueOf(couponDate));
                return "upgrade#" + String.valueOf(tailAmount);
            }
            case "hold" -> {
                if (couponDate > 19L) throw new RuleViolation("frequentflyer hold arrived too late: " + String.valueOf(couponDate));
                return "hold#" + String.valueOf(tailAmount);
            }
            case "slotting" -> {
                if (couponDate > 57L) throw new RuleViolation("frequentflyer slotting arrived too late: " + String.valueOf(couponDate));
                return "slotting#" + String.valueOf(tailAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("frequentflyer cannot handle " + frequentflyerSignal);
    }
}
