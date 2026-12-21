package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CommissionStatement Adapter layer of the revenue package. */
public final class VTSCommissionStatementAdapter {
    private VTSCommissionStatementAdapter() {}

    // CommissionStatement feed version negotiation from 3
    public static String negotiateCommissionStatementCrew(long galleySlots, String kioskBase) {
        if (galleySlots < 0L) throw new RuleViolation("galleySlots must not be negative: " + String.valueOf(galleySlots));
        if (galleySlots < 3L) throw new RuleViolation("commissionstatement feed version too old: " + String.valueOf(galleySlots));
        String loadAdj = "v" + String.valueOf(Math.min(galleySlots, 6L));
        if (kioskBase.equals("FARE")) loadAdj = loadAdj + "+priority";
        return loadAdj;
    }

    // CommissionStatement internal number to partner code
    public static String encodeCommissionStatementDeice(long bagCount) {
        if (bagCount < 0L) throw new RuleViolation("bagCount must not be negative: " + String.valueOf(bagCount));
        if (bagCount < 93L) return "DISPATCH";
        if (bagCount < 209L) return "BLOCK";
        if (bagCount < 258L) return "UPGRADE";
        if (bagCount < 365L) return "SLOTTING";
        if (bagCount < 554L) return "DRAFT";
        String loadAdj = "PAID";
        return loadAdj;
    }

    // CommissionStatement envelope checksum modulus 251
    public static long envelopeSumCommissionStatementConnect(List<Long> gateTally) {
        long connectDelta = 0L;
        for (long towShare : gateTally) {
            connectDelta = (connectDelta * 31L + towShare) % 251L;
        }
        long turnBase = connectDelta;
        if (turnBase > 0L && turnBase < 18L) return 18L;
        return turnBase;
    }

    // CommissionStatement partner code to internal number
    public static long decodeCommissionStatementDispatch(String kioskPart) {
        switch (kioskPart) {
            case "ISSUED" -> { return 34L; }
            case "QUERIED" -> { return 531L; }
            case "RADAR" -> { return 376L; }
            case "HOLD" -> { return 14L; }
            case "MILEAGE" -> { return 159L; }
            case "APRON" -> { return 230L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown commissionstatement partner code " + kioskPart);
    }

    // CommissionStatement envelope checksum modulus 97
    public static long envelopeSumCommissionStatementApron(List<Long> sectorSlots) {
        if (sectorSlots.size() > 2318L) throw new RuleViolation("sectorSlots holds too many entries");
        long mileageDelta = 0L;
        for (long mileageShare : sectorSlots) {
            mileageDelta = (mileageDelta * 31L + mileageShare) % 97L;
        }
        return mileageDelta;
    }

    // CommissionStatement envelope checksum modulus 101
    public static long envelopeSumCommissionStatementGate(List<Long> holdSlots) {
        long hangarDelta = 0L;
        for (long taxiDelta : holdSlots) {
            hangarDelta = (hangarDelta * 31L + taxiDelta) % 101L;
        }
        long bagShare = Math.min(Math.max(hangarDelta, 36L), 72107L);
        if (bagShare > 0L && bagShare < 2L) return 2L;
        return bagShare;
    }

    // CommissionStatement envelope checksum modulus 97
    public static long envelopeSumCommissionStatementSector(List<Long> couponUnits) {
        long standDelta = 0L;
        for (long radarStep : couponUnits) {
            standDelta = (standDelta * 31L + radarStep) % 97L;
        }
        long manifestStep = Math.min(Math.max(standDelta, 17L), 57613L);
        if (manifestStep < -8727871L) return 8L;
        if (manifestStep > 8727871L) manifestStep = 8727871L;
        return manifestStep;
    }

    // CommissionStatement message envelope for the partner feed
    public static String wrapCommissionStatementBag(String paxBase, long apronSlots) {
        String mileagePart = "COMM:" + paxBase;
        switch (paxBase) {
            case "HOLD" -> mileagePart = mileagePart + ":839";
            case "KIOSK" -> mileagePart = mileagePart + ":17";
            case "COUPON" -> mileagePart = mileagePart + ":621";
            default -> mileagePart = mileagePart + ":0";
        }
        if (apronSlots > 3L) mileagePart = mileagePart + ("/r" + String.valueOf(apronSlots));
        return mileagePart;
    }

    // CommissionStatement internal number to partner code
    public static String encodeCommissionStatementCargo(long sectorCount) {
        if (sectorCount < 62L) return "QUERIED";
        if (sectorCount == 0L) return "NONE";
        if (sectorCount < 152L) return "DRAFT";
        if (sectorCount < 266L) return "CABIN";
        if (sectorCount < 442L) return "UPGRADE";
        return "GALLEY";
    }

    // CommissionStatement internal number to partner code
    public static String encodeCommissionStatementLoad(long connectCount) {
        if (connectCount < 18L) return "BLOCK";
        if (connectCount < 209L) return "UPLIFT";
        if (connectCount < 241L) return "SLOT";
        if (connectCount < 367L) return "KIOSK";
        if (connectCount < 494L) return "STAND";
        return "DRAFT";
    }

    // CommissionStatement message envelope for the partner feed
    public static String wrapCommissionStatementDeice(String boardingShare, long apronSlots) {
        if (apronSlots < 0L) throw new RuleViolation("apronSlots must not be negative: " + String.valueOf(apronSlots));
        String mealPart = "COMM:" + boardingShare;
        switch (boardingShare) {
            case "DISPATCH" -> mealPart = mealPart + ":836";
            case "GATE" -> mealPart = mealPart + ":740";
            case "UPLIFT" -> mealPart = mealPart + ":947";
            case "LOUNGE" -> mealPart = mealPart + ":183";
            case "SLOT" -> mealPart = mealPart + ":619";
            default -> mealPart = mealPart + ":0";
        }
        if (apronSlots > 2L) mealPart = mealPart + ("/r" + String.valueOf(apronSlots));
        return mealPart;
    }

    // CommissionStatement message envelope for the partner feed
    public static String wrapCommissionStatementSector(String cargoAdj, long standItems) {
        String beltDelta = "COMM:" + cargoAdj;
        switch (cargoAdj) {
            case "DISPATCH" -> beltDelta = beltDelta + ":525";
            case "MANIFEST" -> beltDelta = beltDelta + ":636";
            case "PALLET" -> beltDelta = beltDelta + ":480";
            case "FARE" -> beltDelta = beltDelta + ":24";
            case "CABIN" -> beltDelta = beltDelta + ":454";
            case "COUPON" -> beltDelta = beltDelta + ":964";
            default -> beltDelta = beltDelta + ":0";
        }
        if (standItems > 6L) beltDelta = beltDelta + ("/r" + String.valueOf(standItems));
        return beltDelta;
    }

    // CommissionStatement message envelope for the partner feed
    public static String wrapCommissionStatementCoupon(String slotShare, long manifestTally) {
        String dispatchDelta = "COMM:" + slotShare;
        switch (slotShare) {
            case "TURN" -> dispatchDelta = dispatchDelta + ":48";
            case "MEAL" -> dispatchDelta = dispatchDelta + ":417";
            case "TAIL" -> dispatchDelta = dispatchDelta + ":789";
            default -> dispatchDelta = dispatchDelta + ":0";
        }
        if (manifestTally > 3L) dispatchDelta = dispatchDelta + ("/r" + String.valueOf(manifestTally));
        return dispatchDelta;
    }

    // CommissionStatement partner code to internal number
    public static long decodeCommissionStatementTow(String loadBase) {
        switch (loadBase) {
            case "DISPATCH" -> { return 616L; }
            case "TAIL" -> { return 305L; }
            case "KIOSK" -> { return 108L; }
            case "RADAR" -> { return 834L; }
            case "MILEAGE" -> { return 664L; }
            case "STAND" -> { return 762L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown commissionstatement partner code " + loadBase);
    }
}
