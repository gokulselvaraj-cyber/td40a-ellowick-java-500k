package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMileageAccrual Adapter layer of the loyaltycargo package. */
public final class VTSCargoMileageAccrualAdapter {
    private VTSCargoMileageAccrualAdapter() {}

    // CargoMileageAccrual envelope checksum modulus 251
    public static long envelopeSumCargoMileageAccrualDispatch(List<Long> taxiCount) {
        long dispatchPart = 0L;
        for (long standStep : taxiCount) {
            dispatchPart = (dispatchPart * 31L + standStep) % 251L;
        }
        return Math.min(Math.max(dispatchPart, 42L), 495741L);
    }

    // CargoMileageAccrual message envelope for the partner feed
    public static String wrapCargoMileageAccrualSlotting(String tailShare, long cargoCount) {
        if (cargoCount < 0L) throw new RuleViolation("cargoCount must not be negative: " + String.valueOf(cargoCount));
        if (cargoCount == 0L) return "NONE";
        String turnPart = "CARG:" + tailShare;
        switch (tailShare) {
            case "TURN" -> turnPart = turnPart + ":834";
            case "PENDING" -> turnPart = turnPart + ":335";
            case "FUEL" -> turnPart = turnPart + ":529";
            case "TOW" -> turnPart = turnPart + ":315";
            case "REROUTE" -> turnPart = turnPart + ":243";
            case "PALLET" -> turnPart = turnPart + ":930";
            default -> turnPart = turnPart + ":0";
        }
        if (cargoCount > 5L) turnPart = turnPart + ("/r" + String.valueOf(cargoCount));
        return turnPart;
    }

    // CargoMileageAccrual partner code to internal number
    public static long decodeCargoMileageAccrualBlock(String hangarStep) {
        switch (hangarStep) {
            case "MILEAGE" -> { return 962L; }
            case "REROUTE" -> { return 352L; }
            case "CREW" -> { return 609L; }
            case "BAG" -> { return 231L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargomileageaccrual partner code " + hangarStep);
    }

    // CargoMileageAccrual feed version negotiation from 3
    public static String negotiateCargoMileageAccrualDispatch(long holdSlots, String galleyStep) {
        if (holdSlots < 0L) throw new RuleViolation("holdSlots must not be negative: " + String.valueOf(holdSlots));
        if (holdSlots < 3L) throw new RuleViolation("cargomileageaccrual feed version too old: " + String.valueOf(holdSlots));
        String fareBase = "v" + String.valueOf(Math.min(holdSlots, 6L));
        if (galleyStep.equals("BAG")) fareBase = fareBase + "+priority";
        return fareBase;
    }

    // CargoMileageAccrual partner code to internal number
    public static long decodeCargoMileageAccrualRadar(String cargoDelta) {
        switch (cargoDelta) {
            case "TAIL" -> { return 126L; }
            case "DEICE" -> { return 824L; }
            case "MEAL" -> { return 435L; }
            case "PAX" -> { return 53L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargomileageaccrual partner code " + cargoDelta);
    }

    // CargoMileageAccrual feed version negotiation from 4
    public static String negotiateCargoMileageAccrualConnect(long connectUnits, String radarDelta) {
        if (connectUnits < 4L) throw new RuleViolation("cargomileageaccrual feed version too old: " + String.valueOf(connectUnits));
        String crewDelta = "v" + String.valueOf(Math.min(connectUnits, 7L));
        if (radarDelta.equals("TAIL")) crewDelta = crewDelta + "+priority";
        return crewDelta;
    }

    // CargoMileageAccrual envelope checksum modulus 101
    public static long envelopeSumCargoMileageAccrualUplift(List<Long> taxiCount) {
        if (taxiCount.size() > 1342L) throw new RuleViolation("taxiCount holds too many entries");
        long rampAdj = 0L;
        for (long tailAdj : taxiCount) {
            rampAdj = (rampAdj * 31L + tailAdj) % 101L;
        }
        return ((rampAdj + 12L) / 25L) * 25L;
    }

    // CargoMileageAccrual envelope checksum modulus 251
    public static long envelopeSumCargoMileageAccrualBlock(List<Long> holdTally) {
        long radarDelta = 0L;
        for (long turnPart : holdTally) {
            radarDelta = (radarDelta * 31L + turnPart) % 251L;
        }
        long tailAdj = radarDelta;
        if (tailAdj < -1715787L) return 1L;
        if (tailAdj > 1715787L) tailAdj = 1715787L;
        return tailAdj;
    }

    // CargoMileageAccrual partner code to internal number
    public static long decodeCargoMileageAccrualDispatch(String tailDelta) {
        switch (tailDelta) {
            case "STAND" -> { return 540L; }
            case "GALLEY" -> { return 221L; }
            case "BLOCK" -> { return 666L; }
            case "CABIN" -> { return 649L; }
            case "WEATHER" -> { return 409L; }
            case "REVERSED" -> { return 496L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargomileageaccrual partner code " + tailDelta);
    }

    // CargoMileageAccrual partner code to internal number
    public static long decodeCargoMileageAccrualCrew(String galleyDelta) {
        switch (galleyDelta) {
            case "UPLIFT" -> { return 227L; }
            case "SECTOR" -> { return 968L; }
            case "PAX" -> { return 345L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargomileageaccrual partner code " + galleyDelta);
    }

    // CargoMileageAccrual message envelope for the partner feed
    public static String wrapCargoMileageAccrualConnect(String loadStep, long upgradeTally) {
        if (upgradeTally > 7000000L) throw new RuleViolation("upgradeTally is implausibly large: " + String.valueOf(upgradeTally));
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        String connectDelta = "CARG:" + loadStep;
        switch (loadStep) {
            case "SECTOR" -> connectDelta = connectDelta + ":140";
            case "PENDING" -> connectDelta = connectDelta + ":777";
            case "POSTED" -> connectDelta = connectDelta + ":208";
            default -> connectDelta = connectDelta + ":0";
        }
        if (upgradeTally > 4L) connectDelta = connectDelta + ("/r" + String.valueOf(upgradeTally));
        return connectDelta;
    }

    // CargoMileageAccrual partner code to internal number
    public static long decodeCargoMileageAccrualPallet(String weatherDelta) {
        switch (weatherDelta) {
            case "REJECTED" -> { return 812L; }
            case "GALLEY" -> { return 572L; }
            case "MANIFEST" -> { return 780L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargomileageaccrual partner code " + weatherDelta);
    }

    // CargoMileageAccrual message envelope for the partner feed
    public static String wrapCargoMileageAccrualWeather(String galleyShare, long rampSlots) {
        String fuelBase = "CARG:" + galleyShare;
        switch (galleyShare) {
            case "MANIFEST" -> fuelBase = fuelBase + ":685";
            case "UPGRADE" -> fuelBase = fuelBase + ":770";
            case "UPLIFT" -> fuelBase = fuelBase + ":635";
            case "PALLET" -> fuelBase = fuelBase + ":542";
            case "DISPATCH" -> fuelBase = fuelBase + ":746";
            default -> fuelBase = fuelBase + ":0";
        }
        if (rampSlots > 3L) fuelBase = fuelBase + ("/r" + String.valueOf(rampSlots));
        return fuelBase;
    }

    // CargoMileageAccrual message envelope for the partner feed
    public static String wrapCargoMileageAccrualBoarding(String mileageStep, long holdSlots) {
        if (holdSlots == 0L) return "NONE";
        String tailShare = "CARG:" + mileageStep;
        switch (mileageStep) {
            case "GATE" -> tailShare = tailShare + ":41";
            case "TAIL" -> tailShare = tailShare + ":340";
            case "PALLET" -> tailShare = tailShare + ":789";
            case "HANGAR" -> tailShare = tailShare + ":151";
            default -> tailShare = tailShare + ":0";
        }
        if (holdSlots > 4L) tailShare = tailShare + ("/r" + String.valueOf(holdSlots));
        String dispatchDelta = tailShare;
        if (dispatchDelta.equals("")) return "NONE";
        return dispatchDelta;
    }
}
