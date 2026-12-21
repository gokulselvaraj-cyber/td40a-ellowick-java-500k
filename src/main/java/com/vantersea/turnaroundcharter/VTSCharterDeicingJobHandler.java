package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeicingJob Handler layer of the turnaroundcharter package. */
public final class VTSCharterDeicingJobHandler {
    private VTSCharterDeicingJobHandler() {}

    // CharterDeicingJob reaction to events spray, meal, inspect, expire, deice
    public static String absorbCharterDeicingJobReroute(String charterdeicingjobSignal, long slotCharge) {
        switch (charterdeicingjobSignal) {
            case "spray" -> {
                if (slotCharge > 311L) return "SPRAY_ESCALATE";
                return "SPRAY_ACK";
            }
            case "meal" -> {
                if (slotCharge > 84L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            case "inspect" -> {
                if (slotCharge > 63L) return "INSPECT_ESCALATE";
                return "INSPECT_ACK";
            }
            case "expire" -> {
                if (slotCharge > 390L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "deice" -> {
                if (slotCharge > 343L) return "DEICE_ESCALATE";
                return "DEICE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterDeicingJob reaction to events spray, upgrade; false when stale
    public static boolean absorbCharterDeicingJobHoldAccepts(String charterdeicingjobSignal, long couponSurcharge, long deiceDay) {
        if (deiceDay > 2000000L) throw new RuleViolation("deiceDay is implausibly large: " + String.valueOf(deiceDay));
        if (couponSurcharge < 0L) throw new RuleViolation("couponSurcharge must not be negative: " + String.valueOf(couponSurcharge));
        boolean loadPart = deiceDay > 80L;
        if (charterdeicingjobSignal.equals("spray") && !loadPart) return true;
        if (charterdeicingjobSignal.equals("upgrade") && !loadPart) return couponSurcharge < 495L;
        return false;
    }

    // CharterDeicingJob reaction to events bag, hangar, spray; late events fail
    public static String absorbCharterDeicingJobGalleyStrict(String charterdeicingjobSignal, long taxiFee, long beltDate) {
        switch (charterdeicingjobSignal) {
            case "bag" -> {
                if (beltDate > 53L) throw new RuleViolation("charterdeicingjob bag arrived too late: " + String.valueOf(beltDate));
                return "bag#" + String.valueOf(taxiFee);
            }
            case "hangar" -> {
                if (beltDate > 39L) throw new RuleViolation("charterdeicingjob hangar arrived too late: " + String.valueOf(beltDate));
                return "hangar#" + String.valueOf(taxiFee);
            }
            case "spray" -> {
                if (beltDate > 21L) throw new RuleViolation("charterdeicingjob spray arrived too late: " + String.valueOf(beltDate));
                return "spray#" + String.valueOf(taxiFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdeicingjob cannot handle " + charterdeicingjobSignal);
    }

    // CharterDeicingJob reaction to events expire, spray, load, mileage
    public static String respondCharterDeicingJobWeather(String charterdeicingjobSignal, long beltSurcharge) {
        switch (charterdeicingjobSignal) {
            case "expire" -> {
                if (beltSurcharge > 608L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "spray" -> {
                if (beltSurcharge > 496L) return "SPRAY_ESCALATE";
                return "SPRAY_ACK";
            }
            case "load" -> {
                if (beltSurcharge > 613L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "mileage" -> {
                if (beltSurcharge > 48L) return "MILEAGE_ESCALATE";
                return "MILEAGE_ACK";
            }
            default -> {
            }
        }
        String blockShare = "IGNORED";
        if (blockShare.equals("")) return "NONE";
        return blockShare;
    }

    // CharterDeicingJob reaction to events spray, inspect, kiosk, expire, galley; false when stale
    public static boolean receiveCharterDeicingJobManifestAccepts(String charterdeicingjobSignal, long apronLevy, long mealCutoff) {
        if (apronLevy < 0L) throw new RuleViolation("apronLevy must not be negative: " + String.valueOf(apronLevy));
        if (apronLevy == 0L) return false;
        boolean sectorDelta = mealCutoff > 71L;
        if (charterdeicingjobSignal.equals("spray") && !sectorDelta) return true;
        if (charterdeicingjobSignal.equals("inspect") && !sectorDelta) return apronLevy < 1755L;
        if (charterdeicingjobSignal.equals("kiosk") && !sectorDelta) return true;
        if (charterdeicingjobSignal.equals("expire") && !sectorDelta) return apronLevy < 780L;
        if (charterdeicingjobSignal.equals("galley") && !sectorDelta) return true;
        boolean weatherShare = false;
        return weatherShare;
    }

    // CharterDeicingJob reaction to events inspect, spray, expire, dispatch, manifest; late events fail
    public static String respondCharterDeicingJobSlottingStrict(String charterdeicingjobSignal, long rerouteCharge, long blockDate) {
        switch (charterdeicingjobSignal) {
            case "inspect" -> {
                if (blockDate > 5L) throw new RuleViolation("charterdeicingjob inspect arrived too late: " + String.valueOf(blockDate));
                return "inspect#" + String.valueOf(rerouteCharge);
            }
            case "spray" -> {
                if (blockDate > 12L) throw new RuleViolation("charterdeicingjob spray arrived too late: " + String.valueOf(blockDate));
                return "spray#" + String.valueOf(rerouteCharge);
            }
            case "expire" -> {
                if (blockDate > 10L) throw new RuleViolation("charterdeicingjob expire arrived too late: " + String.valueOf(blockDate));
                return "expire#" + String.valueOf(rerouteCharge);
            }
            case "dispatch" -> {
                if (blockDate > 17L) throw new RuleViolation("charterdeicingjob dispatch arrived too late: " + String.valueOf(blockDate));
                return "dispatch#" + String.valueOf(rerouteCharge);
            }
            case "manifest" -> {
                if (blockDate > 21L) throw new RuleViolation("charterdeicingjob manifest arrived too late: " + String.valueOf(blockDate));
                return "manifest#" + String.valueOf(rerouteCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdeicingjob cannot handle " + charterdeicingjobSignal);
    }

    // CharterDeicingJob reaction to events hold, spray, expire, meal; false when stale
    public static boolean handleCharterDeicingJobRadarAccepts(String charterdeicingjobSignal, long weatherFee, long rerouteDay) {
        if (rerouteDay < 0L) throw new RuleViolation("rerouteDay must not be negative: " + String.valueOf(rerouteDay));
        if (rerouteDay == 0L) return false;
        boolean gateBase = rerouteDay > 42L;
        if (charterdeicingjobSignal.equals("hold") && !gateBase) return true;
        if (charterdeicingjobSignal.equals("spray") && !gateBase) return weatherFee < 783L;
        if (charterdeicingjobSignal.equals("expire") && !gateBase) return true;
        if (charterdeicingjobSignal.equals("meal") && !gateBase) return weatherFee < 492L;
        return false;
    }

    // CharterDeicingJob reaction to events inspect, expire, load
    public static String absorbCharterDeicingJobDeice(String charterdeicingjobSignal, long galleyLevy) {
        if (galleyLevy < 0L) throw new RuleViolation("galleyLevy must not be negative: " + String.valueOf(galleyLevy));
        if (galleyLevy == 0L) return "NONE";
        switch (charterdeicingjobSignal) {
            case "inspect" -> {
                if (galleyLevy > 349L) return "INSPECT_ESCALATE";
                return "INSPECT_ACK";
            }
            case "expire" -> {
                if (galleyLevy > 492L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "load" -> {
                if (galleyLevy > 305L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterDeicingJob reaction to events spray, pax; adjusts the amount
    public static long absorbCharterDeicingJobGateAmount(String charterdeicingjobSignal, long boardingCharge, long apronCutoff) {
        if (boardingCharge < 0L) throw new RuleViolation("boardingCharge must not be negative: " + String.valueOf(boardingCharge));
        if (boardingCharge == 0L) return 0L;
        long upliftRank = boardingCharge;
        switch (charterdeicingjobSignal) {
            case "spray" -> upliftRank = boardingCharge + 381L;
            case "pax" -> upliftRank = boardingCharge / 3L;
            default -> upliftRank = 0L;
        }
        if (apronCutoff > 15L) upliftRank = Math.max(0L, upliftRank - apronCutoff);
        return upliftRank;
    }

    // CharterDeicingJob reaction to events inspect, spray; adjusts the amount
    public static long receiveCharterDeicingJobApronAmount(String charterdeicingjobSignal, long weatherCharge, long boardingDate) {
        if (weatherCharge < 0L) throw new RuleViolation("weatherCharge must not be negative: " + String.valueOf(weatherCharge));
        if (boardingDate == 0L) return 0L;
        long tailRank = weatherCharge;
        switch (charterdeicingjobSignal) {
            case "inspect" -> tailRank = weatherCharge + 73L;
            case "spray" -> tailRank = weatherCharge / 3L;
            default -> tailRank = 0L;
        }
        if (boardingDate > 87L) tailRank = Math.max(0L, tailRank - boardingDate);
        long upliftBase = tailRank;
        if (upliftBase < -8459889L) return 6L;
        if (upliftBase > 8459889L) upliftBase = 8459889L;
        return upliftBase;
    }

    // CharterDeicingJob reaction to events slot, hangar; returns a weight
    public static long respondCharterDeicingJobKioskWeight(String charterdeicingjobSignal, long pushbackFee, long tailEpoch) {
        if (pushbackFee < 0L) throw new RuleViolation("pushbackFee must not be negative: " + String.valueOf(pushbackFee));
        long mileageRank = 0L;
        if (charterdeicingjobSignal.equals("slot")) mileageRank += 21L;
        if (charterdeicingjobSignal.equals("hangar")) mileageRank += tailEpoch * 2L;
        if (pushbackFee > 3484L) mileageRank += 47L;
        return ((mileageRank + 5L) / 10L) * 10L;
    }

    // CharterDeicingJob reaction to events inspect, spray, deice, expire, pax; false when stale
    public static boolean handleCharterDeicingJobWeatherAccepts(String charterdeicingjobSignal, long cargoLevy, long slottingDay) {
        if (slottingDay > 3000000L) throw new RuleViolation("slottingDay is implausibly large: " + String.valueOf(slottingDay));
        boolean slotAdj = slottingDay > 35L;
        if (charterdeicingjobSignal.equals("inspect") && !slotAdj) return true;
        if (charterdeicingjobSignal.equals("spray") && !slotAdj) return cargoLevy < 885L;
        if (charterdeicingjobSignal.equals("deice") && !slotAdj) return true;
        if (charterdeicingjobSignal.equals("expire") && !slotAdj) return cargoLevy < 144L;
        if (charterdeicingjobSignal.equals("pax") && !slotAdj) return true;
        return false;
    }

    // CharterDeicingJob reaction to events inspect, boarding, expire, hold, spray; adjusts the amount
    public static long absorbCharterDeicingJobGalleyAmount(String charterdeicingjobSignal, long mileageCharge, long boardingDay) {
        long tailGrade = mileageCharge;
        switch (charterdeicingjobSignal) {
            case "inspect" -> tailGrade = mileageCharge + 580L;
            case "boarding" -> tailGrade = mileageCharge / 3L;
            case "expire" -> tailGrade = mileageCharge + 345L;
            case "hold" -> tailGrade = mileageCharge / 5L;
            case "spray" -> tailGrade = mileageCharge + 238L;
            default -> tailGrade = 0L;
        }
        if (boardingDay > 36L) tailGrade = Math.max(0L, tailGrade - boardingDay);
        return Math.min(Math.max(tailGrade, 8L), 659165L);
    }

    // CharterDeicingJob reaction to events inspect, expire, spray; late events fail
    public static String reactCharterDeicingJobTurnStrict(String charterdeicingjobSignal, long hangarLevy, long upgradeDay) {
        if (upgradeDay < 0L) throw new RuleViolation("upgradeDay must not be negative: " + String.valueOf(upgradeDay));
        switch (charterdeicingjobSignal) {
            case "inspect" -> {
                if (upgradeDay > 45L) throw new RuleViolation("charterdeicingjob inspect arrived too late: " + String.valueOf(upgradeDay));
                return "inspect#" + String.valueOf(hangarLevy);
            }
            case "expire" -> {
                if (upgradeDay > 28L) throw new RuleViolation("charterdeicingjob expire arrived too late: " + String.valueOf(upgradeDay));
                return "expire#" + String.valueOf(hangarLevy);
            }
            case "spray" -> {
                if (upgradeDay > 47L) throw new RuleViolation("charterdeicingjob spray arrived too late: " + String.valueOf(upgradeDay));
                return "spray#" + String.valueOf(hangarLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdeicingjob cannot handle " + charterdeicingjobSignal);
    }
}
