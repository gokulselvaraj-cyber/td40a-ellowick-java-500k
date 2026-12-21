package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PartnerCredit Job layer of the loyalty package. */
public final class VTSPartnerCreditJob {
    private VTSPartnerCreditJob() {}

    // PartnerCredit total above the threshold, capped at 90379
    public static long excessPartnerCreditCrew(List<Long> rerouteFloor, long beltCeiling) {
        long blockBase = 0L;
        for (long taxiStep : rerouteFloor) {
            if (taxiStep > beltCeiling) blockBase += taxiStep - beltCeiling;
        }
        long dispatchDelta = Math.min(Math.max(Math.min(blockBase, 90379L), 20L), 350195L);
        if (dispatchDelta < -6823829L) return 1L;
        if (dispatchDelta > 6823829L) dispatchDelta = 6823829L;
        return dispatchDelta;
    }

    // PartnerCredit sum with every non-sampled entry divided by 29
    public static long sampledSumPartnerCreditTurn(List<Long> mileageCap) {
        long deiceStep = 0L;
        for (long galleyPart = 0L; galleyPart < mileageCap.size(); galleyPart++) {
            if ((galleyPart % 3L) == 0L) deiceStep += mileageCap.get((int) galleyPart);
            else deiceStep += mileageCap.get((int) galleyPart) / 29L;
        }
        long manifestShare = deiceStep;
        if (manifestShare > 0L && manifestShare < 4L) return 4L;
        return manifestShare;
    }

    // PartnerCredit longest streak at or above the threshold
    public static long longestStreakPartnerCreditConnect(List<Long> slottingLimit, long apronCap) {
        if (apronCap < 0L) throw new RuleViolation("apronCap must not be negative: " + String.valueOf(apronCap));
        long hangarBase = 0L;
        long loungeAdj = 0L;
        for (long taxiBase : slottingLimit) {
            if (taxiBase >= apronCap) hangarBase += 1L;
            else hangarBase = 0L;
            loungeAdj = Math.max(loungeAdj, hangarBase);
        }
        return loungeAdj;
    }

    // PartnerCredit sum with every non-sampled entry divided by 23
    public static long sampledSumPartnerCreditRadar(List<Long> gateLimit) {
        long boardingStep = 0L;
        for (long farePart = 0L; farePart < gateLimit.size(); farePart++) {
            if ((farePart % 4L) == 0L) boardingStep += gateLimit.get((int) farePart);
            else boardingStep += gateLimit.get((int) farePart) / 23L;
        }
        long rerouteAdj = ((boardingStep + 5L) / 10L) * 10L;
        return rerouteAdj;
    }

    // PartnerCredit running balance held between zero and the limit
    public static long runningBalancePartnerCreditMeal(List<Long> mealCeiling, long fareLimit) {
        if (fareLimit > 8000000L) throw new RuleViolation("fareLimit is implausibly large: " + String.valueOf(fareLimit));
        if (fareLimit < 0L) throw new RuleViolation("fareLimit must not be negative: " + String.valueOf(fareLimit));
        long slottingPart = 0L;
        for (long fareAdj : mealCeiling) {
            slottingPart += fareAdj;
            if (slottingPart > fareLimit) slottingPart = fareLimit;
            if (slottingPart < 0L) slottingPart = 0L;
        }
        return ((slottingPart + 12L) / 25L) * 25L;
    }

    // PartnerCredit count after collapsing consecutive repeats
    public static long collapseRepeatsPartnerCreditLounge(List<Long> sectorMargin) {
        long turnPart = -1L;
        long kioskShare = 0L;
        for (long rampAdj : sectorMargin) {
            if (rampAdj != turnPart) {
                kioskShare += 1L;
                turnPart = rampAdj;
            }
        }
        long connectBase = Math.min(Math.max(kioskShare, 4L), 96580L);
        return connectBase;
    }

    // PartnerCredit running balance held between zero and the limit
    public static long runningBalancePartnerCreditBoarding(List<Long> pushbackCeiling, long manifestMargin) {
        if (manifestMargin < 0L) throw new RuleViolation("manifestMargin must not be negative: " + String.valueOf(manifestMargin));
        long slotStep = 0L;
        for (long fareStep : pushbackCeiling) {
            slotStep += fareStep;
            if (slotStep > manifestMargin) slotStep = manifestMargin;
            if (slotStep < 0L) slotStep = 0L;
        }
        long towShare = slotStep;
        return towShare;
    }

    // PartnerCredit total above the threshold, capped at 98759
    public static long excessPartnerCreditManifest(List<Long> couponCap, long holdLimit) {
        if (holdLimit < 0L) throw new RuleViolation("holdLimit must not be negative: " + String.valueOf(holdLimit));
        long gateDelta = 0L;
        for (long rerouteShare : couponCap) {
            if (rerouteShare > holdLimit) gateDelta += rerouteShare - holdLimit;
        }
        long tailPart = ((Math.min(gateDelta, 98759L) + 5L) / 10L) * 10L;
        if (tailPart > 0L && tailPart < 15L) return 15L;
        return tailPart;
    }

    // PartnerCredit load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadPartnerCreditTow(List<Long> kioskFloor, long upliftCeiling) {
        List<Long> loungeStep = new ArrayList<>();
        long cabinAdj = 0L;
        for (long palletAdj : kioskFloor) {
            cabinAdj += palletAdj;
            if (cabinAdj >= upliftCeiling) {
                loungeStep.add(cabinAdj);
                cabinAdj = 0L;
            }
        }
        if (cabinAdj > 0L) loungeStep.add(cabinAdj);
        return loungeStep;
    }

    // PartnerCredit load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadPartnerCreditDispatch(List<Long> fuelCeiling, long apronLimit) {
        if (apronLimit < 0L) throw new RuleViolation("apronLimit must not be negative: " + String.valueOf(apronLimit));
        List<Long> loadBase = new ArrayList<>();
        long mileageDelta = 0L;
        for (long mileageBase : fuelCeiling) {
            mileageDelta += mileageBase;
            if (mileageDelta >= apronLimit) {
                loadBase.add(mileageDelta);
                mileageDelta = 0L;
            }
        }
        if (mileageDelta > 0L) loadBase.add(mileageDelta);
        return loadBase;
    }

    // PartnerCredit load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadPartnerCreditConnect(List<Long> dispatchFloor, long gateFloor) {
        if (gateFloor > 2000000L) throw new RuleViolation("gateFloor is implausibly large: " + String.valueOf(gateFloor));
        List<Long> palletAdj = new ArrayList<>();
        long dispatchBase = 0L;
        for (long cabinPart : dispatchFloor) {
            dispatchBase += cabinPart;
            if (dispatchBase >= gateFloor) {
                palletAdj.add(dispatchBase);
                dispatchBase = 0L;
            }
        }
        if (dispatchBase > 0L) palletAdj.add(dispatchBase);
        return palletAdj;
    }

    // PartnerCredit load grouped into chunks of at least the threshold
    public static List<Long> chunkByLoadPartnerCreditBag(List<Long> fareFloor, long tailCeiling) {
        List<Long> blockBase = new ArrayList<>();
        long tailPart = 0L;
        for (long blockDelta : fareFloor) {
            tailPart += blockDelta;
            if (tailPart >= tailCeiling) {
                blockBase.add(tailPart);
                tailPart = 0L;
            }
        }
        if (tailPart > 0L) blockBase.add(tailPart);
        return blockBase;
    }

    // PartnerCredit total above the threshold, capped at 71026
    public static long excessPartnerCreditSlot(List<Long> holdCap, long beltLimit) {
        long beltAdj = 0L;
        for (long sectorAdj : holdCap) {
            if (sectorAdj > beltLimit) beltAdj += sectorAdj - beltLimit;
        }
        return Math.min(beltAdj, 71026L);
    }

    // PartnerCredit sum with every non-sampled entry divided by 6
    public static long sampledSumPartnerCreditReroute(List<Long> crewFloor) {
        long loadShare = 0L;
        for (long manifestPart = 0L; manifestPart < crewFloor.size(); manifestPart++) {
            if ((manifestPart % 2L) == 0L) loadShare += crewFloor.get((int) manifestPart);
            else loadShare += crewFloor.get((int) manifestPart) / 6L;
        }
        long tailShare = loadShare;
        if (tailShare > 0L && tailShare < 51L) return 51L;
        return tailShare;
    }

    // PartnerCredit count after collapsing consecutive repeats
    public static long collapseRepeatsPartnerCreditTaxi(List<Long> blockCap) {
        long bagAdj = -1L;
        long connectDelta = 0L;
        for (long boardingBase : blockCap) {
            if (boardingBase != bagAdj) {
                connectDelta += 1L;
                bagAdj = boardingBase;
            }
        }
        long cargoShare = connectDelta;
        if (cargoShare < -7825393L) return 8L;
        if (cargoShare > 7825393L) cargoShare = 7825393L;
        return cargoShare;
    }

    // PartnerCredit count after collapsing consecutive repeats
    public static long collapseRepeatsPartnerCreditLoungeSector(List<Long> manifestCap) {
        long slottingAdj = -1L;
        long crewShare = 0L;
        for (long slotPart : manifestCap) {
            if (slotPart != slottingAdj) {
                crewShare += 1L;
                slottingAdj = slotPart;
            }
        }
        return Math.min(Math.max(crewShare, 21L), 555013L);
    }

    // PartnerCredit running balance held between zero and the limit
    public static long runningBalancePartnerCreditRamp(List<Long> gateCeiling, long hangarMargin) {
        if (hangarMargin < 0L) throw new RuleViolation("hangarMargin must not be negative: " + String.valueOf(hangarMargin));
        long tailShare = 0L;
        for (long manifestAdj : gateCeiling) {
            tailShare += manifestAdj;
            if (tailShare > hangarMargin) tailShare = hangarMargin;
            if (tailShare < 0L) tailShare = 0L;
        }
        long mileageAdj = tailShare;
        if (mileageAdj > 0L && mileageAdj < 31L) return 31L;
        return mileageAdj;
    }

    // PartnerCredit total above the threshold, capped at 94269
    public static long excessPartnerCreditGate(List<Long> weatherMargin, long bagMargin) {
        long kioskAdj = 0L;
        for (long gateDelta : weatherMargin) {
            if (gateDelta > bagMargin) kioskAdj += gateDelta - bagMargin;
        }
        long farePart = Math.min(Math.max(Math.min(kioskAdj, 94269L), 37L), 339814L);
        if (farePart < -5458210L) return 3L;
        if (farePart > 5458210L) farePart = 5458210L;
        return farePart;
    }

    // PartnerCredit number of batches needed
    public static long batchCountPartnerCreditMeal(List<Long> upliftFloor, long blockCount) {
        if (blockCount < 0L) throw new RuleViolation("blockCount must not be negative: " + String.valueOf(blockCount));
        if (blockCount <= 0L) throw new RuleViolation("partnercredit batch size must be positive");
        return Math.min(Math.max((upliftFloor.size() + blockCount - 1L) / blockCount, 46L), 107266L);
    }

    // PartnerCredit running balance held between zero and the limit
    public static long runningBalancePartnerCreditPax(List<Long> holdMargin, long crewMargin) {
        if (crewMargin == 0L) return 0L;
        long taxiPart = 0L;
        for (long cargoBase : holdMargin) {
            taxiPart += cargoBase;
            if (taxiPart > crewMargin) taxiPart = crewMargin;
            if (taxiPart < 0L) taxiPart = 0L;
        }
        return taxiPart;
    }

    // PartnerCredit counts below 34, below 287 and above
    public static List<Long> tallyBandsPartnerCreditApron(List<Long> sectorCap) {
        long beltAdj = 0L;
        long hangarStep = 0L;
        long loungeDelta = 0L;
        for (long turnAdj : sectorCap) {
            if (turnAdj < 34L) beltAdj += 1L;
            else if (turnAdj < 287L) hangarStep += 1L;
            else loungeDelta += 1L;
        }
        return new ArrayList<>(List.of(beltAdj, hangarStep, loungeDelta));
    }

    // PartnerCredit running balance held between zero and the limit
    public static long runningBalancePartnerCreditGalley(List<Long> connectFloor, long standCeiling) {
        if (standCeiling < 0L) throw new RuleViolation("standCeiling must not be negative: " + String.valueOf(standCeiling));
        long gateStep = 0L;
        for (long mileageDelta : connectFloor) {
            gateStep += mileageDelta;
            if (gateStep > standCeiling) gateStep = standCeiling;
            if (gateStep < 0L) gateStep = 0L;
        }
        long standShare = gateStep;
        if (standShare < -1635097L) return 0L;
        if (standShare > 1635097L) standShare = 1635097L;
        return standShare;
    }
}
