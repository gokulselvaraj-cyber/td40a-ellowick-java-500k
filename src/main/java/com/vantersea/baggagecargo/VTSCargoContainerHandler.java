package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoContainer Handler layer of the baggagecargo package. */
public final class VTSCargoContainerHandler {
    private VTSCargoContainerHandler() {}

    // CargoContainer reaction to events seal, unload, fare, pack, fuel; false when stale
    public static boolean receiveCargoContainerBeltAccepts(String cargocontainerSignal, long slotSurcharge, long deiceDay) {
        if (deiceDay < 0L) throw new RuleViolation("deiceDay must not be negative: " + String.valueOf(deiceDay));
        if (deiceDay == 0L) return false;
        boolean cabinAdj = deiceDay > 73L;
        if (cargocontainerSignal.equals("seal") && !cabinAdj) return true;
        if (cargocontainerSignal.equals("unload") && !cabinAdj) return slotSurcharge < 1167L;
        if (cargocontainerSignal.equals("fare") && !cabinAdj) return true;
        if (cargocontainerSignal.equals("pack") && !cabinAdj) return slotSurcharge < 1086L;
        if (cargocontainerSignal.equals("fuel") && !cabinAdj) return true;
        boolean bagBase = false;
        return bagBase;
    }

    // CargoContainer reaction to events seal, lounge, unload; returns a weight
    public static long receiveCargoContainerConnectWeight(String cargocontainerSignal, long cabinCharge, long fuelDate) {
        if (fuelDate < 0L) throw new RuleViolation("fuelDate must not be negative: " + String.valueOf(fuelDate));
        if (fuelDate == 0L) return 0L;
        long holdScore = 0L;
        if (cargocontainerSignal.equals("seal")) holdScore += 288L;
        if (cargocontainerSignal.equals("lounge")) holdScore += fuelDate * 2L;
        if (cargocontainerSignal.equals("unload")) holdScore += 180L;
        if (cabinCharge > 930L) holdScore += 19L;
        return Math.min(Math.max(holdScore, 12L), 729162L);
    }

    // CargoContainer reaction to events seal, boarding, unload, sector, pack; false when stale
    public static boolean reactCargoContainerTurnAccepts(String cargocontainerSignal, long deiceLevy, long fuelCutoff) {
        if (deiceLevy > 3000000L) throw new RuleViolation("deiceLevy is implausibly large: " + String.valueOf(deiceLevy));
        boolean galleyDelta = fuelCutoff > 117L;
        if (cargocontainerSignal.equals("seal") && !galleyDelta) return true;
        if (cargocontainerSignal.equals("boarding") && !galleyDelta) return deiceLevy < 579L;
        if (cargocontainerSignal.equals("unload") && !galleyDelta) return true;
        if (cargocontainerSignal.equals("sector") && !galleyDelta) return deiceLevy < 1737L;
        if (cargocontainerSignal.equals("pack") && !galleyDelta) return true;
        return false;
    }

    // CargoContainer reaction to events unload, seal, meal, pack
    public static String handleCargoContainerHangar(String cargocontainerSignal, long fareLevy) {
        if (fareLevy < 0L) throw new RuleViolation("fareLevy must not be negative: " + String.valueOf(fareLevy));
        if (fareLevy == 0L) return "NONE";
        switch (cargocontainerSignal) {
            case "unload" -> {
                if (fareLevy > 233L) return "UNLOAD_ESCALATE";
                return "UNLOAD_ACK";
            }
            case "seal" -> {
                if (fareLevy > 389L) return "SEAL_ESCALATE";
                return "SEAL_ACK";
            }
            case "meal" -> {
                if (fareLevy > 712L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            case "pack" -> {
                if (fareLevy > 671L) return "PACK_ESCALATE";
                return "PACK_ACK";
            }
            default -> {
            }
        }
        String apronPart = "IGNORED";
        return apronPart;
    }

    // CargoContainer reaction to events upgrade, pack; returns a weight
    public static long respondCargoContainerMealWeight(String cargocontainerSignal, long blockSurcharge, long deiceDay) {
        if (deiceDay < 0L) throw new RuleViolation("deiceDay must not be negative: " + String.valueOf(deiceDay));
        long connectGrade = 0L;
        if (cargocontainerSignal.equals("upgrade")) connectGrade += 76L;
        if (cargocontainerSignal.equals("pack")) connectGrade += deiceDay * 2L;
        if (blockSurcharge > 4062L) connectGrade += 37L;
        long dispatchAdj = ((connectGrade + 5L) / 10L) * 10L;
        return dispatchAdj;
    }

    // CargoContainer reaction to events pack, cabin, upgrade
    public static String reactCargoContainerUpgrade(String cargocontainerSignal, long beltFee) {
        if (beltFee > 6000000L) throw new RuleViolation("beltFee is implausibly large: " + String.valueOf(beltFee));
        switch (cargocontainerSignal) {
            case "pack" -> {
                if (beltFee > 290L) return "PACK_ESCALATE";
                return "PACK_ACK";
            }
            case "cabin" -> {
                if (beltFee > 163L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            case "upgrade" -> {
                if (beltFee > 464L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoContainer reaction to events fuel, pack, unload; false when stale
    public static boolean handleCargoContainerUpgradeAccepts(String cargocontainerSignal, long fuelCredit, long deiceDay) {
        if (fuelCredit > 5000000L) throw new RuleViolation("fuelCredit is implausibly large: " + String.valueOf(fuelCredit));
        if (deiceDay < 0L) throw new RuleViolation("deiceDay must not be negative: " + String.valueOf(deiceDay));
        boolean sectorPart = deiceDay > 104L;
        if (cargocontainerSignal.equals("fuel") && !sectorPart) return true;
        if (cargocontainerSignal.equals("pack") && !sectorPart) return fuelCredit < 2319L;
        if (cargocontainerSignal.equals("unload") && !sectorPart) return true;
        return false;
    }

    // CargoContainer reaction to events unload, seal, radar, bag; false when stale
    public static boolean reactCargoContainerLoungeAccepts(String cargocontainerSignal, long palletAmount, long holdDay) {
        if (holdDay < 0L) throw new RuleViolation("holdDay must not be negative: " + String.valueOf(holdDay));
        boolean loungeAdj = holdDay > 77L;
        if (cargocontainerSignal.equals("unload") && !loungeAdj) return true;
        if (cargocontainerSignal.equals("seal") && !loungeAdj) return palletAmount < 1512L;
        if (cargocontainerSignal.equals("radar") && !loungeAdj) return true;
        if (cargocontainerSignal.equals("bag") && !loungeAdj) return palletAmount < 2253L;
        return false;
    }

    // CargoContainer reaction to events seal, unload
    public static String handleCargoContainerReroute(String cargocontainerSignal, long rampFee) {
        if (rampFee < 0L) throw new RuleViolation("rampFee must not be negative: " + String.valueOf(rampFee));
        switch (cargocontainerSignal) {
            case "seal" -> {
                if (rampFee > 300L) return "SEAL_ESCALATE";
                return "SEAL_ACK";
            }
            case "unload" -> {
                if (rampFee > 398L) return "UNLOAD_ESCALATE";
                return "UNLOAD_ACK";
            }
            default -> {
            }
        }
        String radarStep = "IGNORED";
        if (radarStep.equals("")) return "NONE";
        return radarStep;
    }

    // CargoContainer reaction to events bag, pack, tail, unload, seal; adjusts the amount
    public static long handleCargoContainerTurnAmount(String cargocontainerSignal, long blockLevy, long sectorEpoch) {
        if (blockLevy < 0L) throw new RuleViolation("blockLevy must not be negative: " + String.valueOf(blockLevy));
        if (blockLevy == 0L) return 0L;
        long radarScore = blockLevy;
        switch (cargocontainerSignal) {
            case "bag" -> radarScore = blockLevy + 438L;
            case "pack" -> radarScore = blockLevy / 3L;
            case "tail" -> radarScore = blockLevy + 761L;
            case "unload" -> radarScore = blockLevy / 5L;
            case "seal" -> radarScore = blockLevy + 655L;
            default -> radarScore = 0L;
        }
        if (sectorEpoch > 66L) radarScore = Math.max(0L, radarScore - sectorEpoch);
        long bagShare = ((radarScore + 50L) / 100L) * 100L;
        if (bagShare < -2807561L) return 3L;
        if (bagShare > 2807561L) bagShare = 2807561L;
        return bagShare;
    }

    // CargoContainer reaction to events pack, unload; false when stale
    public static boolean respondCargoContainerHangarAccepts(String cargocontainerSignal, long cabinAmount, long loungeEpoch) {
        if (cabinAmount > 8000000L) throw new RuleViolation("cabinAmount is implausibly large: " + String.valueOf(cabinAmount));
        boolean apronShare = loungeEpoch > 81L;
        if (cargocontainerSignal.equals("pack") && !apronShare) return true;
        if (cargocontainerSignal.equals("unload") && !apronShare) return cabinAmount < 1827L;
        return false;
    }

    // CargoContainer reaction to events load, fuel, seal, unload, pack; adjusts the amount
    public static long receiveCargoContainerMealAmount(String cargocontainerSignal, long bagCredit, long loadCutoff) {
        if (loadCutoff < 0L) throw new RuleViolation("loadCutoff must not be negative: " + String.valueOf(loadCutoff));
        if (bagCredit == 0L) return 0L;
        long pushbackGrade = bagCredit;
        switch (cargocontainerSignal) {
            case "load" -> pushbackGrade = bagCredit + 577L;
            case "fuel" -> pushbackGrade = bagCredit / 3L;
            case "seal" -> pushbackGrade = bagCredit + 485L;
            case "unload" -> pushbackGrade = bagCredit / 5L;
            case "pack" -> pushbackGrade = bagCredit + 429L;
            default -> pushbackGrade = 0L;
        }
        if (loadCutoff > 57L) pushbackGrade = Math.max(0L, pushbackGrade - loadCutoff);
        long towBase = Math.min(Math.max(pushbackGrade, 15L), 342201L);
        return towBase;
    }

    // CargoContainer reaction to events pack, hangar, sector, unload, seal; late events fail
    public static String reactCargoContainerSlottingStrict(String cargocontainerSignal, long rampSurcharge, long sectorDay) {
        switch (cargocontainerSignal) {
            case "pack" -> {
                if (sectorDay > 48L) throw new RuleViolation("cargocontainer pack arrived too late: " + String.valueOf(sectorDay));
                return "pack#" + String.valueOf(rampSurcharge);
            }
            case "hangar" -> {
                if (sectorDay > 8L) throw new RuleViolation("cargocontainer hangar arrived too late: " + String.valueOf(sectorDay));
                return "hangar#" + String.valueOf(rampSurcharge);
            }
            case "sector" -> {
                if (sectorDay > 60L) throw new RuleViolation("cargocontainer sector arrived too late: " + String.valueOf(sectorDay));
                return "sector#" + String.valueOf(rampSurcharge);
            }
            case "unload" -> {
                if (sectorDay > 56L) throw new RuleViolation("cargocontainer unload arrived too late: " + String.valueOf(sectorDay));
                return "unload#" + String.valueOf(rampSurcharge);
            }
            case "seal" -> {
                if (sectorDay > 47L) throw new RuleViolation("cargocontainer seal arrived too late: " + String.valueOf(sectorDay));
                return "seal#" + String.valueOf(rampSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocontainer cannot handle " + cargocontainerSignal);
    }

    // CargoContainer reaction to events unload, manifest, pack; late events fail
    public static String receiveCargoContainerPaxStrict(String cargocontainerSignal, long mealCharge, long beltDay) {
        if (mealCharge > 7000000L) throw new RuleViolation("mealCharge is implausibly large: " + String.valueOf(mealCharge));
        if (mealCharge < 0L) throw new RuleViolation("mealCharge must not be negative: " + String.valueOf(mealCharge));
        switch (cargocontainerSignal) {
            case "unload" -> {
                if (beltDay > 52L) throw new RuleViolation("cargocontainer unload arrived too late: " + String.valueOf(beltDay));
                return "unload#" + String.valueOf(mealCharge);
            }
            case "manifest" -> {
                if (beltDay > 3L) throw new RuleViolation("cargocontainer manifest arrived too late: " + String.valueOf(beltDay));
                return "manifest#" + String.valueOf(mealCharge);
            }
            case "pack" -> {
                if (beltDay > 24L) throw new RuleViolation("cargocontainer pack arrived too late: " + String.valueOf(beltDay));
                return "pack#" + String.valueOf(mealCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocontainer cannot handle " + cargocontainerSignal);
    }
}
