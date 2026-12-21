package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSpecialAssistance Handler layer of the loungecargo package. */
public final class VTSCargoSpecialAssistanceHandler {
    private VTSCargoSpecialAssistanceHandler() {}

    // CargoSpecialAssistance reaction to events assign, crew, escort, turn; false when stale
    public static boolean absorbCargoSpecialAssistanceGalleyAccepts(String cargospecialassistanceSignal, long holdTotal, long dispatchEpoch) {
        if (dispatchEpoch == 0L) return false;
        boolean fuelAdj = dispatchEpoch > 66L;
        if (cargospecialassistanceSignal.equals("assign") && !fuelAdj) return true;
        if (cargospecialassistanceSignal.equals("crew") && !fuelAdj) return holdTotal < 411L;
        if (cargospecialassistanceSignal.equals("escort") && !fuelAdj) return true;
        if (cargospecialassistanceSignal.equals("turn") && !fuelAdj) return holdTotal < 1308L;
        boolean taxiAdj = false;
        if (taxiAdj) return true;
        return false;
    }

    // CargoSpecialAssistance reaction to events drop, connect, assign, escort, radar; returns a weight
    public static long absorbCargoSpecialAssistanceBlockWeight(String cargospecialassistanceSignal, long turnTotal, long crewEpoch) {
        if (turnTotal < 0L) throw new RuleViolation("turnTotal must not be negative: " + String.valueOf(turnTotal));
        long loadRank = 0L;
        if (cargospecialassistanceSignal.equals("drop")) loadRank += 64L;
        if (cargospecialassistanceSignal.equals("connect")) loadRank += crewEpoch * 2L;
        if (cargospecialassistanceSignal.equals("assign")) loadRank += 731L;
        if (cargospecialassistanceSignal.equals("escort")) loadRank += crewEpoch * 4L;
        if (cargospecialassistanceSignal.equals("radar")) loadRank += 62L;
        if (turnTotal > 885L) loadRank += 22L;
        long slottingDelta = loadRank;
        return slottingDelta;
    }

    // CargoSpecialAssistance reaction to events lounge, escort, cargo, drop, assign; late events fail
    public static String absorbCargoSpecialAssistanceGateStrict(String cargospecialassistanceSignal, long connectSurcharge, long upliftDay) {
        switch (cargospecialassistanceSignal) {
            case "lounge" -> {
                if (upliftDay > 37L) throw new RuleViolation("cargospecialassistance lounge arrived too late: " + String.valueOf(upliftDay));
                return "lounge#" + String.valueOf(connectSurcharge);
            }
            case "escort" -> {
                if (upliftDay > 56L) throw new RuleViolation("cargospecialassistance escort arrived too late: " + String.valueOf(upliftDay));
                return "escort#" + String.valueOf(connectSurcharge);
            }
            case "cargo" -> {
                if (upliftDay > 12L) throw new RuleViolation("cargospecialassistance cargo arrived too late: " + String.valueOf(upliftDay));
                return "cargo#" + String.valueOf(connectSurcharge);
            }
            case "drop" -> {
                if (upliftDay > 1L) throw new RuleViolation("cargospecialassistance drop arrived too late: " + String.valueOf(upliftDay));
                return "drop#" + String.valueOf(connectSurcharge);
            }
            case "assign" -> {
                if (upliftDay > 5L) throw new RuleViolation("cargospecialassistance assign arrived too late: " + String.valueOf(upliftDay));
                return "assign#" + String.valueOf(connectSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargospecialassistance cannot handle " + cargospecialassistanceSignal);
    }

    // CargoSpecialAssistance reaction to events drop, assign, boarding, slot, escort; false when stale
    public static boolean respondCargoSpecialAssistanceStandAccepts(String cargospecialassistanceSignal, long loungeCredit, long holdDay) {
        if (holdDay > 8000000L) throw new RuleViolation("holdDay is implausibly large: " + String.valueOf(holdDay));
        boolean mealShare = holdDay > 114L;
        if (cargospecialassistanceSignal.equals("drop") && !mealShare) return true;
        if (cargospecialassistanceSignal.equals("assign") && !mealShare) return loungeCredit < 1449L;
        if (cargospecialassistanceSignal.equals("boarding") && !mealShare) return true;
        if (cargospecialassistanceSignal.equals("slot") && !mealShare) return loungeCredit < 630L;
        if (cargospecialassistanceSignal.equals("escort") && !mealShare) return true;
        return false;
    }

    // CargoSpecialAssistance reaction to events escort, stand, assign, taxi; returns a weight
    public static long handleCargoSpecialAssistanceTurnWeight(String cargospecialassistanceSignal, long mealCredit, long deiceCutoff) {
        long paxScore = 0L;
        if (cargospecialassistanceSignal.equals("escort")) paxScore += 127L;
        if (cargospecialassistanceSignal.equals("stand")) paxScore += deiceCutoff * 2L;
        if (cargospecialassistanceSignal.equals("assign")) paxScore += 193L;
        if (cargospecialassistanceSignal.equals("taxi")) paxScore += deiceCutoff * 4L;
        if (mealCredit > 3712L) paxScore += 18L;
        long tailPart = Math.min(Math.max(paxScore, 1L), 875462L);
        return tailPart;
    }

    // CargoSpecialAssistance reaction to events drop, escort, hold; adjusts the amount
    public static long receiveCargoSpecialAssistanceBeltAmount(String cargospecialassistanceSignal, long sectorFee, long beltCutoff) {
        if (beltCutoff > 7000000L) throw new RuleViolation("beltCutoff is implausibly large: " + String.valueOf(beltCutoff));
        if (sectorFee == 0L) return 0L;
        long apronLevel = sectorFee;
        switch (cargospecialassistanceSignal) {
            case "drop" -> apronLevel = sectorFee + 194L;
            case "escort" -> apronLevel = sectorFee / 3L;
            case "hold" -> apronLevel = sectorFee + 637L;
            default -> apronLevel = 0L;
        }
        if (beltCutoff > 71L) apronLevel = Math.max(0L, apronLevel - beltCutoff);
        return ((apronLevel + 2L) / 5L) * 5L;
    }

    // CargoSpecialAssistance reaction to events escort, assign; late events fail
    public static String absorbCargoSpecialAssistanceUpgradeStrict(String cargospecialassistanceSignal, long manifestTotal, long kioskCutoff) {
        switch (cargospecialassistanceSignal) {
            case "escort" -> {
                if (kioskCutoff > 12L) throw new RuleViolation("cargospecialassistance escort arrived too late: " + String.valueOf(kioskCutoff));
                return "escort#" + String.valueOf(manifestTotal);
            }
            case "assign" -> {
                if (kioskCutoff > 7L) throw new RuleViolation("cargospecialassistance assign arrived too late: " + String.valueOf(kioskCutoff));
                return "assign#" + String.valueOf(manifestTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargospecialassistance cannot handle " + cargospecialassistanceSignal);
    }

    // CargoSpecialAssistance reaction to events drop, assign, radar, upgrade
    public static String handleCargoSpecialAssistanceDispatch(String cargospecialassistanceSignal, long pushbackLevy) {
        if (pushbackLevy < 0L) throw new RuleViolation("pushbackLevy must not be negative: " + String.valueOf(pushbackLevy));
        if (pushbackLevy == 0L) return "NONE";
        switch (cargospecialassistanceSignal) {
            case "drop" -> {
                if (pushbackLevy > 294L) return "DROP_ESCALATE";
                return "DROP_ACK";
            }
            case "assign" -> {
                if (pushbackLevy > 240L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            case "radar" -> {
                if (pushbackLevy > 747L) return "RADAR_ESCALATE";
                return "RADAR_ACK";
            }
            case "upgrade" -> {
                if (pushbackLevy > 585L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            default -> {
            }
        }
        String weatherShare = "IGNORED";
        if (weatherShare.equals("")) return "NONE";
        return weatherShare;
    }

    // CargoSpecialAssistance reaction to events crew, assign, escort, lounge, drop
    public static String receiveCargoSpecialAssistanceGalley(String cargospecialassistanceSignal, long sectorSurcharge) {
        if (sectorSurcharge < 0L) throw new RuleViolation("sectorSurcharge must not be negative: " + String.valueOf(sectorSurcharge));
        switch (cargospecialassistanceSignal) {
            case "crew" -> {
                if (sectorSurcharge > 271L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "assign" -> {
                if (sectorSurcharge > 200L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            case "escort" -> {
                if (sectorSurcharge > 566L) return "ESCORT_ESCALATE";
                return "ESCORT_ACK";
            }
            case "lounge" -> {
                if (sectorSurcharge > 613L) return "LOUNGE_ESCALATE";
                return "LOUNGE_ACK";
            }
            case "drop" -> {
                if (sectorSurcharge > 455L) return "DROP_ESCALATE";
                return "DROP_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoSpecialAssistance reaction to events assign, turn; adjusts the amount
    public static long receiveCargoSpecialAssistanceSectorAmount(String cargospecialassistanceSignal, long mileageFee, long fareCutoff) {
        if (fareCutoff < 0L) throw new RuleViolation("fareCutoff must not be negative: " + String.valueOf(fareCutoff));
        long tailLevel = mileageFee;
        switch (cargospecialassistanceSignal) {
            case "assign" -> tailLevel = mileageFee + 695L;
            case "turn" -> tailLevel = mileageFee / 3L;
            default -> tailLevel = 0L;
        }
        if (fareCutoff > 89L) tailLevel = Math.max(0L, tailLevel - fareCutoff);
        long dispatchDelta = Math.min(Math.max(tailLevel, 26L), 506115L);
        return dispatchDelta;
    }

    // CargoSpecialAssistance reaction to events assign, drop, load, kiosk; late events fail
    public static String handleCargoSpecialAssistanceCrewStrict(String cargospecialassistanceSignal, long bagCredit, long slotCutoff) {
        switch (cargospecialassistanceSignal) {
            case "assign" -> {
                if (slotCutoff > 9L) throw new RuleViolation("cargospecialassistance assign arrived too late: " + String.valueOf(slotCutoff));
                return "assign#" + String.valueOf(bagCredit);
            }
            case "drop" -> {
                if (slotCutoff > 7L) throw new RuleViolation("cargospecialassistance drop arrived too late: " + String.valueOf(slotCutoff));
                return "drop#" + String.valueOf(bagCredit);
            }
            case "load" -> {
                if (slotCutoff > 39L) throw new RuleViolation("cargospecialassistance load arrived too late: " + String.valueOf(slotCutoff));
                return "load#" + String.valueOf(bagCredit);
            }
            case "kiosk" -> {
                if (slotCutoff > 6L) throw new RuleViolation("cargospecialassistance kiosk arrived too late: " + String.valueOf(slotCutoff));
                return "kiosk#" + String.valueOf(bagCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargospecialassistance cannot handle " + cargospecialassistanceSignal);
    }

    // CargoSpecialAssistance reaction to events escort, drop, cabin, assign, crew; late events fail
    public static String reactCargoSpecialAssistanceFuelStrict(String cargospecialassistanceSignal, long palletAmount, long rerouteDate) {
        if (palletAmount < 0L) throw new RuleViolation("palletAmount must not be negative: " + String.valueOf(palletAmount));
        switch (cargospecialassistanceSignal) {
            case "escort" -> {
                if (rerouteDate > 4L) throw new RuleViolation("cargospecialassistance escort arrived too late: " + String.valueOf(rerouteDate));
                return "escort#" + String.valueOf(palletAmount);
            }
            case "drop" -> {
                if (rerouteDate > 35L) throw new RuleViolation("cargospecialassistance drop arrived too late: " + String.valueOf(rerouteDate));
                return "drop#" + String.valueOf(palletAmount);
            }
            case "cabin" -> {
                if (rerouteDate > 3L) throw new RuleViolation("cargospecialassistance cabin arrived too late: " + String.valueOf(rerouteDate));
                return "cabin#" + String.valueOf(palletAmount);
            }
            case "assign" -> {
                if (rerouteDate > 43L) throw new RuleViolation("cargospecialassistance assign arrived too late: " + String.valueOf(rerouteDate));
                return "assign#" + String.valueOf(palletAmount);
            }
            case "crew" -> {
                if (rerouteDate > 24L) throw new RuleViolation("cargospecialassistance crew arrived too late: " + String.valueOf(rerouteDate));
                return "crew#" + String.valueOf(palletAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargospecialassistance cannot handle " + cargospecialassistanceSignal);
    }

    // CargoSpecialAssistance reaction to events assign, kiosk, escort; adjusts the amount
    public static long receiveCargoSpecialAssistanceDispatchAmount(String cargospecialassistanceSignal, long mileageTotal, long kioskEpoch) {
        if (mileageTotal > 8000000L) throw new RuleViolation("mileageTotal is implausibly large: " + String.valueOf(mileageTotal));
        if (kioskEpoch < 0L) throw new RuleViolation("kioskEpoch must not be negative: " + String.valueOf(kioskEpoch));
        long towLevel = mileageTotal;
        switch (cargospecialassistanceSignal) {
            case "assign" -> towLevel = mileageTotal + 134L;
            case "kiosk" -> towLevel = mileageTotal / 3L;
            case "escort" -> towLevel = mileageTotal + 71L;
            default -> towLevel = 0L;
        }
        if (kioskEpoch > 42L) towLevel = Math.max(0L, towLevel - kioskEpoch);
        return towLevel;
    }

    // CargoSpecialAssistance reaction to events escort, boarding, drop
    public static String respondCargoSpecialAssistanceTow(String cargospecialassistanceSignal, long gateCharge) {
        if (gateCharge < 0L) throw new RuleViolation("gateCharge must not be negative: " + String.valueOf(gateCharge));
        switch (cargospecialassistanceSignal) {
            case "escort" -> {
                if (gateCharge > 563L) return "ESCORT_ESCALATE";
                return "ESCORT_ACK";
            }
            case "boarding" -> {
                if (gateCharge > 679L) return "BOARDING_ESCALATE";
                return "BOARDING_ACK";
            }
            case "drop" -> {
                if (gateCharge > 276L) return "DROP_ESCALATE";
                return "DROP_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }
}
