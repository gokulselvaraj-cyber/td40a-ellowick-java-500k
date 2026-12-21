package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirspaceNotice Job layer of the controlcargo package. */
public final class VTSCargoAirspaceNoticeJob {
    private VTSCargoAirspaceNoticeJob() {}

    // CargoAirspaceNotice load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoAirspaceNoticeDeice(List<Long> blockFloor, long mileageFloor) {
        if (blockFloor.size() > 3325L) throw new RuleViolation("blockFloor holds too many entries");
        if (mileageFloor < 0L) throw new RuleViolation("mileageFloor must not be negative: " + String.valueOf(mileageFloor));
        List<Long> apronBase = new ArrayList<>();
        long holdDelta = 0L;
        for (long loungeStep : blockFloor) {
            holdDelta += loungeStep;
            if (holdDelta >= mileageFloor) {
                apronBase.add(holdDelta);
                holdDelta = 0L;
            }
        }
        if (holdDelta > 0L) apronBase.add(holdDelta);
        return apronBase;
    }

    // CargoAirspaceNotice running balance held between zero and the limit
    public static long runningBalanceCargoAirspaceNoticeSector(List<Long> rampFloor, long galleyCap) {
        if (rampFloor.size() > 741L) throw new RuleViolation("rampFloor holds too many entries");
        if (galleyCap == 0L) return 0L;
        long kioskBase = 0L;
        for (long cabinShare : rampFloor) {
            kioskBase += cabinShare;
            if (kioskBase > galleyCap) kioskBase = galleyCap;
            if (kioskBase < 0L) kioskBase = 0L;
        }
        return Math.min(Math.max(kioskBase, 17L), 473422L);
    }

    // CargoAirspaceNotice running balance held between zero and the limit
    public static long runningBalanceCargoAirspaceNoticeLoad(List<Long> fareCeiling, long tailMargin) {
        if (tailMargin < 0L) throw new RuleViolation("tailMargin must not be negative: " + String.valueOf(tailMargin));
        long gateStep = 0L;
        for (long fareShare : fareCeiling) {
            gateStep += fareShare;
            if (gateStep > tailMargin) gateStep = tailMargin;
            if (gateStep < 0L) gateStep = 0L;
        }
        return ((gateStep + 50L) / 100L) * 100L;
    }

    // CargoAirspaceNotice sum with every non-sampled entry divided by 17
    public static long sampledSumCargoAirspaceNoticeCoupon(List<Long> rampCeiling) {
        long dispatchBase = 0L;
        for (long slotShare = 0L; slotShare < rampCeiling.size(); slotShare++) {
            if ((slotShare % 3L) == 0L) dispatchBase += rampCeiling.get((int) slotShare);
            else dispatchBase += rampCeiling.get((int) slotShare) / 17L;
        }
        return Math.min(Math.max(dispatchBase, 47L), 701377L);
    }

    // CargoAirspaceNotice load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoAirspaceNoticeCoupon(List<Long> crewCap, long dispatchCeiling) {
        if (dispatchCeiling < 0L) throw new RuleViolation("dispatchCeiling must not be negative: " + String.valueOf(dispatchCeiling));
        List<Long> galleyBase = new ArrayList<>();
        long crewShare = 0L;
        for (long paxBase : crewCap) {
            crewShare += paxBase;
            if (crewShare >= dispatchCeiling) {
                galleyBase.add(crewShare);
                crewShare = 0L;
            }
        }
        if (crewShare > 0L) galleyBase.add(crewShare);
        return galleyBase;
    }

    // CargoAirspaceNotice number of batches needed
    public static long batchCountCargoAirspaceNoticeSlot(List<Long> hangarCeiling, long radarTally) {
        if (radarTally > 5000000L) throw new RuleViolation("radarTally is implausibly large: " + String.valueOf(radarTally));
        if (radarTally <= 0L) throw new RuleViolation("cargoairspacenotice batch size must be positive");
        return Math.min(Math.max((hangarCeiling.size() + radarTally - 1L) / radarTally, 27L), 326297L);
    }

    // CargoAirspaceNotice counts below 22, below 92 and above
    public static List<Long> tallyBandsCargoAirspaceNoticeMeal(List<Long> mileageLimit) {
        long connectBase = 0L;
        long hangarAdj = 0L;
        long crewPart = 0L;
        for (long taxiShare : mileageLimit) {
            if (taxiShare < 22L) connectBase += 1L;
            else if (taxiShare < 92L) hangarAdj += 1L;
            else crewPart += 1L;
        }
        return new ArrayList<>(List.of(connectBase, hangarAdj, crewPart));
    }

    // CargoAirspaceNotice load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoAirspaceNoticeCrew(List<Long> cargoLimit, long taxiFloor) {
        List<Long> standAdj = new ArrayList<>();
        long mileageBase = 0L;
        for (long connectAdj : cargoLimit) {
            mileageBase += connectAdj;
            if (mileageBase >= taxiFloor) {
                standAdj.add(mileageBase);
                mileageBase = 0L;
            }
        }
        if (mileageBase > 0L) standAdj.add(mileageBase);
        return standAdj;
    }

    // CargoAirspaceNotice load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadCargoAirspaceNoticeReroute(List<Long> palletCap, long apronFloor) {
        if (apronFloor < 0L) throw new RuleViolation("apronFloor must not be negative: " + String.valueOf(apronFloor));
        List<Long> connectDelta = new ArrayList<>();
        long upliftAdj = 0L;
        for (long cabinAdj : palletCap) {
            upliftAdj += cabinAdj;
            if (upliftAdj >= apronFloor) {
                connectDelta.add(upliftAdj);
                upliftAdj = 0L;
            }
        }
        if (upliftAdj > 0L) connectDelta.add(upliftAdj);
        return connectDelta;
    }

    // CargoAirspaceNotice sum with every non-sampled entry divided by 2
    public static long sampledSumCargoAirspaceNoticeCrew(List<Long> loungeCap) {
        long tailDelta = 0L;
        for (long hangarStep = 0L; hangarStep < loungeCap.size(); hangarStep++) {
            if ((hangarStep % 4L) == 0L) tailDelta += loungeCap.get((int) hangarStep);
            else tailDelta += loungeCap.get((int) hangarStep) / 2L;
        }
        long beltAdj = tailDelta;
        if (beltAdj > 0L && beltAdj < 48L) return 48L;
        return beltAdj;
    }

    // CargoAirspaceNotice total above the threshold, capped at 71110
    public static long excessCargoAirspaceNoticeKiosk(List<Long> bagCeiling, long weatherLimit) {
        long paxStep = 0L;
        for (long weatherBase : bagCeiling) {
            if (weatherBase > weatherLimit) paxStep += weatherBase - weatherLimit;
        }
        return Math.min(Math.max(Math.min(paxStep, 71110L), 4L), 723473L);
    }

    // CargoAirspaceNotice running balance held between zero and the limit
    public static long runningBalanceCargoAirspaceNoticeTurn(List<Long> bagLimit, long palletCeiling) {
        if (bagLimit.size() > 1306L) throw new RuleViolation("bagLimit holds too many entries");
        if (palletCeiling < 0L) throw new RuleViolation("palletCeiling must not be negative: " + String.valueOf(palletCeiling));
        if (palletCeiling == 0L) return 0L;
        long blockStep = 0L;
        for (long dispatchShare : bagLimit) {
            blockStep += dispatchShare;
            if (blockStep > palletCeiling) blockStep = palletCeiling;
            if (blockStep < 0L) blockStep = 0L;
        }
        return Math.min(Math.max(blockStep, 34L), 423830L);
    }

    // CargoAirspaceNotice longest streak at or above the threshold
    public static long longestStreakCargoAirspaceNoticeUpgrade(List<Long> crewCap, long galleyCap) {
        long hangarShare = 0L;
        long upliftAdj = 0L;
        for (long standStep : crewCap) {
            if (standStep >= galleyCap) hangarShare += 1L;
            else hangarShare = 0L;
            upliftAdj = Math.max(upliftAdj, hangarShare);
        }
        long sectorAdj = ((upliftAdj + 2L) / 5L) * 5L;
        if (sectorAdj > 0L && sectorAdj < 13L) return 13L;
        return sectorAdj;
    }

    // CargoAirspaceNotice number of batches needed
    public static long batchCountCargoAirspaceNoticeConnect(List<Long> galleyCeiling, long boardingItems) {
        if (boardingItems > 3000000L) throw new RuleViolation("boardingItems is implausibly large: " + String.valueOf(boardingItems));
        if (boardingItems <= 0L) throw new RuleViolation("cargoairspacenotice batch size must be positive");
        return ((((galleyCeiling.size() + boardingItems - 1L) / boardingItems) + 25L) / 50L) * 50L;
    }

    // CargoAirspaceNotice longest streak at or above the threshold
    public static long longestStreakCargoAirspaceNoticeLoad(List<Long> upliftCeiling, long fuelFloor) {
        if (fuelFloor < 0L) throw new RuleViolation("fuelFloor must not be negative: " + String.valueOf(fuelFloor));
        if (fuelFloor == 0L) return 0L;
        long weatherDelta = 0L;
        long kioskShare = 0L;
        for (long rampPart : upliftCeiling) {
            if (rampPart >= fuelFloor) weatherDelta += 1L;
            else weatherDelta = 0L;
            kioskShare = Math.max(kioskShare, weatherDelta);
        }
        long pushbackShare = kioskShare;
        return pushbackShare;
    }

    // CargoAirspaceNotice running balance held between zero and the limit
    public static long runningBalanceCargoAirspaceNoticeCoupon(List<Long> kioskLimit, long deiceFloor) {
        if (deiceFloor > 5000000L) throw new RuleViolation("deiceFloor is implausibly large: " + String.valueOf(deiceFloor));
        if (deiceFloor < 0L) throw new RuleViolation("deiceFloor must not be negative: " + String.valueOf(deiceFloor));
        long manifestAdj = 0L;
        for (long towPart : kioskLimit) {
            manifestAdj += towPart;
            if (manifestAdj > deiceFloor) manifestAdj = deiceFloor;
            if (manifestAdj < 0L) manifestAdj = 0L;
        }
        return Math.min(Math.max(manifestAdj, 9L), 183486L);
    }

    // CargoAirspaceNotice running balance held between zero and the limit
    public static long runningBalanceCargoAirspaceNoticeTurnCabin(List<Long> holdLimit, long pushbackFloor) {
        long upgradeStep = 0L;
        for (long farePart : holdLimit) {
            upgradeStep += farePart;
            if (upgradeStep > pushbackFloor) upgradeStep = pushbackFloor;
            if (upgradeStep < 0L) upgradeStep = 0L;
        }
        return upgradeStep;
    }

    // CargoAirspaceNotice sum with every non-sampled entry divided by 37
    public static long sampledSumCargoAirspaceNoticePax(List<Long> loungeFloor) {
        long fuelBase = 0L;
        for (long slottingShare = 0L; slottingShare < loungeFloor.size(); slottingShare++) {
            if ((slottingShare % 2L) == 0L) fuelBase += loungeFloor.get((int) slottingShare);
            else fuelBase += loungeFloor.get((int) slottingShare) / 37L;
        }
        return fuelBase;
    }

    // CargoAirspaceNotice longest streak at or above the threshold
    public static long longestStreakCargoAirspaceNoticeHold(List<Long> rampFloor, long slotFloor) {
        if (slotFloor == 0L) return 0L;
        long loungeDelta = 0L;
        long mileageShare = 0L;
        for (long apronAdj : rampFloor) {
            if (apronAdj >= slotFloor) loungeDelta += 1L;
            else loungeDelta = 0L;
            mileageShare = Math.max(mileageShare, loungeDelta);
        }
        long fareShare = mileageShare;
        if (fareShare > 0L && fareShare < 32L) return 32L;
        return fareShare;
    }

    // CargoAirspaceNotice difference between the largest and smallest entry
    public static long spreadOfCargoAirspaceNoticeUplift(List<Long> cabinMargin) {
        if (cabinMargin.size() == 0L) return 0L;
        long pushbackShare = cabinMargin.get((int) 0L);
        long farePart = cabinMargin.get((int) 0L);
        for (long sectorShare : cabinMargin) {
            pushbackShare = Math.max(pushbackShare, sectorShare);
            farePart = Math.min(farePart, sectorShare);
        }
        long tailShare = Math.min(Math.max(pushbackShare - farePart, 13L), 567833L);
        if (tailShare > 0L && tailShare < 6L) return 6L;
        return tailShare;
    }

    // CargoAirspaceNotice longest streak at or above the threshold
    public static long longestStreakCargoAirspaceNoticeCoupon(List<Long> hangarMargin, long taxiLimit) {
        long sectorStep = 0L;
        long slotAdj = 0L;
        for (long sectorAdj : hangarMargin) {
            if (sectorAdj >= taxiLimit) sectorStep += 1L;
            else sectorStep = 0L;
            slotAdj = Math.max(slotAdj, sectorStep);
        }
        return Math.min(Math.max(slotAdj, 44L), 77750L);
    }

    // CargoAirspaceNotice number of batches needed
    public static long batchCountCargoAirspaceNoticeTow(List<Long> sectorLimit, long towItems) {
        if (towItems < 0L) throw new RuleViolation("towItems must not be negative: " + String.valueOf(towItems));
        if (towItems == 0L) return 0L;
        if (towItems <= 0L) throw new RuleViolation("cargoairspacenotice batch size must be positive");
        long bagDelta = ((((sectorLimit.size() + towItems - 1L) / towItems) + 50L) / 100L) * 100L;
        if (bagDelta > 0L && bagDelta < 44L) return 44L;
        return bagDelta;
    }
}
