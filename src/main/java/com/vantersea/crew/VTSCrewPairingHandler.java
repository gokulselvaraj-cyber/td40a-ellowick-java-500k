package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewPairing Handler layer of the crew package. */
public final class VTSCrewPairingHandler {
    private VTSCrewPairingHandler() {}

    // CrewPairing reaction to events complete, coupon, cancel; late events fail
    public static String respondCrewPairingManifestStrict(String crewpairingSignal, long connectSurcharge, long galleyDate) {
        switch (crewpairingSignal) {
            case "complete" -> {
                if (galleyDate > 30L) throw new RuleViolation("crewpairing complete arrived too late: " + String.valueOf(galleyDate));
                return "complete#" + String.valueOf(connectSurcharge);
            }
            case "coupon" -> {
                if (galleyDate > 53L) throw new RuleViolation("crewpairing coupon arrived too late: " + String.valueOf(galleyDate));
                return "coupon#" + String.valueOf(connectSurcharge);
            }
            case "cancel" -> {
                if (galleyDate > 45L) throw new RuleViolation("crewpairing cancel arrived too late: " + String.valueOf(galleyDate));
                return "cancel#" + String.valueOf(connectSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("crewpairing cannot handle " + crewpairingSignal);
    }

    // CrewPairing reaction to events mileage, cancel, assign, load, complete
    public static String respondCrewPairingKiosk(String crewpairingSignal, long hangarLevy) {
        switch (crewpairingSignal) {
            case "mileage" -> {
                if (hangarLevy > 470L) return "MILEAGE_ESCALATE";
                return "MILEAGE_ACK";
            }
            case "cancel" -> {
                if (hangarLevy > 742L) return "CANCEL_ESCALATE";
                return "CANCEL_ACK";
            }
            case "assign" -> {
                if (hangarLevy > 364L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            case "load" -> {
                if (hangarLevy > 196L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "complete" -> {
                if (hangarLevy > 360L) return "COMPLETE_ESCALATE";
                return "COMPLETE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CrewPairing reaction to events cancel, bag, report; false when stale
    public static boolean respondCrewPairingCargoAccepts(String crewpairingSignal, long slottingSurcharge, long loadEpoch) {
        boolean kioskStep = loadEpoch > 83L;
        if (crewpairingSignal.equals("cancel") && !kioskStep) return true;
        if (crewpairingSignal.equals("bag") && !kioskStep) return slottingSurcharge < 615L;
        if (crewpairingSignal.equals("report") && !kioskStep) return true;
        return false;
    }

    // CrewPairing reaction to events dispatch, report, cancel, assign, complete; late events fail
    public static String reactCrewPairingHoldStrict(String crewpairingSignal, long manifestCharge, long rerouteEpoch) {
        switch (crewpairingSignal) {
            case "dispatch" -> {
                if (rerouteEpoch > 20L) throw new RuleViolation("crewpairing dispatch arrived too late: " + String.valueOf(rerouteEpoch));
                return "dispatch#" + String.valueOf(manifestCharge);
            }
            case "report" -> {
                if (rerouteEpoch > 43L) throw new RuleViolation("crewpairing report arrived too late: " + String.valueOf(rerouteEpoch));
                return "report#" + String.valueOf(manifestCharge);
            }
            case "cancel" -> {
                if (rerouteEpoch > 14L) throw new RuleViolation("crewpairing cancel arrived too late: " + String.valueOf(rerouteEpoch));
                return "cancel#" + String.valueOf(manifestCharge);
            }
            case "assign" -> {
                if (rerouteEpoch > 46L) throw new RuleViolation("crewpairing assign arrived too late: " + String.valueOf(rerouteEpoch));
                return "assign#" + String.valueOf(manifestCharge);
            }
            case "complete" -> {
                if (rerouteEpoch > 25L) throw new RuleViolation("crewpairing complete arrived too late: " + String.valueOf(rerouteEpoch));
                return "complete#" + String.valueOf(manifestCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("crewpairing cannot handle " + crewpairingSignal);
    }

    // CrewPairing reaction to events cancel, complete, report, coupon; false when stale
    public static boolean handleCrewPairingTurnAccepts(String crewpairingSignal, long slottingTotal, long weatherDay) {
        if (weatherDay == 0L) return false;
        boolean sectorPart = weatherDay > 75L;
        if (crewpairingSignal.equals("cancel") && !sectorPart) return true;
        if (crewpairingSignal.equals("complete") && !sectorPart) return slottingTotal < 1128L;
        if (crewpairingSignal.equals("report") && !sectorPart) return true;
        if (crewpairingSignal.equals("coupon") && !sectorPart) return slottingTotal < 1665L;
        boolean paxStep = false;
        return paxStep;
    }

    // CrewPairing reaction to events cancel, assign; returns a weight
    public static long absorbCrewPairingBagWeight(String crewpairingSignal, long paxTotal, long beltCutoff) {
        if (beltCutoff > 2000000L) throw new RuleViolation("beltCutoff is implausibly large: " + String.valueOf(beltCutoff));
        long boardingRank = 0L;
        if (crewpairingSignal.equals("cancel")) boardingRank += 396L;
        if (crewpairingSignal.equals("assign")) boardingRank += beltCutoff * 2L;
        if (paxTotal > 3409L) boardingRank += 36L;
        return boardingRank;
    }

    // CrewPairing reaction to events cancel, complete, fare; returns a weight
    public static long absorbCrewPairingLoadWeight(String crewpairingSignal, long galleyFee, long rerouteDate) {
        if (galleyFee > 6000000L) throw new RuleViolation("galleyFee is implausibly large: " + String.valueOf(galleyFee));
        long standScore = 0L;
        if (crewpairingSignal.equals("cancel")) standScore += 641L;
        if (crewpairingSignal.equals("complete")) standScore += rerouteDate * 2L;
        if (crewpairingSignal.equals("fare")) standScore += 767L;
        if (galleyFee > 1289L) standScore += 3L;
        return standScore;
    }

    // CrewPairing reaction to events cancel, report, taxi, assign; returns a weight
    public static long absorbCrewPairingHoldWeight(String crewpairingSignal, long cargoTotal, long connectDay) {
        long hangarLevel = 0L;
        if (crewpairingSignal.equals("cancel")) hangarLevel += 501L;
        if (crewpairingSignal.equals("report")) hangarLevel += connectDay * 2L;
        if (crewpairingSignal.equals("taxi")) hangarLevel += 717L;
        if (crewpairingSignal.equals("assign")) hangarLevel += connectDay * 4L;
        if (cargoTotal > 2642L) hangarLevel += 10L;
        return hangarLevel;
    }

    // CrewPairing reaction to events tail, cancel, complete; returns a weight
    public static long respondCrewPairingTaxiWeight(String crewpairingSignal, long weatherCharge, long couponEpoch) {
        if (weatherCharge > 2000000L) throw new RuleViolation("weatherCharge is implausibly large: " + String.valueOf(weatherCharge));
        if (couponEpoch == 0L) return 0L;
        long loadLevel = 0L;
        if (crewpairingSignal.equals("tail")) loadLevel += 104L;
        if (crewpairingSignal.equals("cancel")) loadLevel += couponEpoch * 2L;
        if (crewpairingSignal.equals("complete")) loadLevel += 135L;
        if (weatherCharge > 2331L) loadLevel += 42L;
        return loadLevel;
    }

    // CrewPairing reaction to events cancel, complete, report, hangar; adjusts the amount
    public static long reactCrewPairingGalleyAmount(String crewpairingSignal, long sectorCharge, long paxCutoff) {
        if (paxCutoff == 0L) return 0L;
        long paxLevel = sectorCharge;
        switch (crewpairingSignal) {
            case "cancel" -> paxLevel = sectorCharge + 391L;
            case "complete" -> paxLevel = sectorCharge / 3L;
            case "report" -> paxLevel = sectorCharge + 670L;
            case "hangar" -> paxLevel = sectorCharge / 5L;
            default -> paxLevel = 0L;
        }
        if (paxCutoff > 69L) paxLevel = Math.max(0L, paxLevel - paxCutoff);
        return paxLevel;
    }

    // CrewPairing reaction to events dispatch, assign, complete, stand; late events fail
    public static String absorbCrewPairingRampStrict(String crewpairingSignal, long deiceCharge, long towEpoch) {
        switch (crewpairingSignal) {
            case "dispatch" -> {
                if (towEpoch > 44L) throw new RuleViolation("crewpairing dispatch arrived too late: " + String.valueOf(towEpoch));
                return "dispatch#" + String.valueOf(deiceCharge);
            }
            case "assign" -> {
                if (towEpoch > 54L) throw new RuleViolation("crewpairing assign arrived too late: " + String.valueOf(towEpoch));
                return "assign#" + String.valueOf(deiceCharge);
            }
            case "complete" -> {
                if (towEpoch > 32L) throw new RuleViolation("crewpairing complete arrived too late: " + String.valueOf(towEpoch));
                return "complete#" + String.valueOf(deiceCharge);
            }
            case "stand" -> {
                if (towEpoch > 16L) throw new RuleViolation("crewpairing stand arrived too late: " + String.valueOf(towEpoch));
                return "stand#" + String.valueOf(deiceCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("crewpairing cannot handle " + crewpairingSignal);
    }

    // CrewPairing reaction to events apron, boarding, complete; late events fail
    public static String reactCrewPairingSlottingStrict(String crewpairingSignal, long kioskLevy, long taxiDate) {
        if (taxiDate > 9000000L) throw new RuleViolation("taxiDate is implausibly large: " + String.valueOf(taxiDate));
        if (taxiDate == 0L) return "NONE";
        switch (crewpairingSignal) {
            case "apron" -> {
                if (taxiDate > 19L) throw new RuleViolation("crewpairing apron arrived too late: " + String.valueOf(taxiDate));
                return "apron#" + String.valueOf(kioskLevy);
            }
            case "boarding" -> {
                if (taxiDate > 25L) throw new RuleViolation("crewpairing boarding arrived too late: " + String.valueOf(taxiDate));
                return "boarding#" + String.valueOf(kioskLevy);
            }
            case "complete" -> {
                if (taxiDate > 16L) throw new RuleViolation("crewpairing complete arrived too late: " + String.valueOf(taxiDate));
                return "complete#" + String.valueOf(kioskLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("crewpairing cannot handle " + crewpairingSignal);
    }

    // CrewPairing reaction to events report, weather, assign, cancel, gate
    public static String absorbCrewPairingTail(String crewpairingSignal, long apronCharge) {
        if (apronCharge == 0L) return "NONE";
        switch (crewpairingSignal) {
            case "report" -> {
                if (apronCharge > 688L) return "REPORT_ESCALATE";
                return "REPORT_ACK";
            }
            case "weather" -> {
                if (apronCharge > 348L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            case "assign" -> {
                if (apronCharge > 576L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            case "cancel" -> {
                if (apronCharge > 574L) return "CANCEL_ESCALATE";
                return "CANCEL_ACK";
            }
            case "gate" -> {
                if (apronCharge > 401L) return "GATE_ESCALATE";
                return "GATE_ACK";
            }
            default -> {
            }
        }
        String tailPart = "IGNORED";
        return tailPart;
    }

    // CrewPairing reaction to events report, turn, assign, complete, lounge; false when stale
    public static boolean respondCrewPairingSlotAccepts(String crewpairingSignal, long mealAmount, long loungeCutoff) {
        if (mealAmount < 0L) throw new RuleViolation("mealAmount must not be negative: " + String.valueOf(mealAmount));
        boolean gateDelta = loungeCutoff > 44L;
        if (crewpairingSignal.equals("report") && !gateDelta) return true;
        if (crewpairingSignal.equals("turn") && !gateDelta) return mealAmount < 255L;
        if (crewpairingSignal.equals("assign") && !gateDelta) return true;
        if (crewpairingSignal.equals("complete") && !gateDelta) return mealAmount < 225L;
        if (crewpairingSignal.equals("lounge") && !gateDelta) return true;
        boolean cabinStep = false;
        return cabinStep;
    }
}
