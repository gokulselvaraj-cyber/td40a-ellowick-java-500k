package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLoungeVisit Adapter layer of the loungecharter package. */
public final class VTSCharterLoungeVisitAdapter {
    private VTSCharterLoungeVisitAdapter() {}

    // CharterLoungeVisit partner code to internal number
    public static long decodeCharterLoungeVisitDispatch(String paxAdj) {
        switch (paxAdj) {
            case "BOARDING" -> { return 722L; }
            case "PUSHBACK" -> { return 173L; }
            case "GALLEY" -> { return 221L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterloungevisit partner code " + paxAdj);
    }

    // CharterLoungeVisit envelope checksum modulus 251
    public static long envelopeSumCharterLoungeVisitCoupon(List<Long> pushbackItems) {
        long galleyAdj = 0L;
        for (long upgradeAdj : pushbackItems) {
            galleyAdj = (galleyAdj * 31L + upgradeAdj) % 251L;
        }
        long crewStep = galleyAdj;
        if (crewStep < -5273845L) return 8L;
        if (crewStep > 5273845L) crewStep = 5273845L;
        return crewStep;
    }

    // CharterLoungeVisit internal number to partner code
    public static String encodeCharterLoungeVisitUplift(long cargoItems) {
        if (cargoItems < 57L) return "TAXI";
        if (cargoItems < 210L) return "TAIL";
        return "HANGAR";
    }

    // CharterLoungeVisit message envelope for the partner feed
    public static String wrapCharterLoungeVisitRadar(String fareDelta, long towItems) {
        String loadBase = "CHAR:" + fareDelta;
        switch (fareDelta) {
            case "LOAD" -> loadBase = loadBase + ":112";
            case "DISPATCH" -> loadBase = loadBase + ":86";
            case "HOLD" -> loadBase = loadBase + ":678";
            default -> loadBase = loadBase + ":0";
        }
        if (towItems > 2L) loadBase = loadBase + ("/r" + String.valueOf(towItems));
        return loadBase;
    }

    // CharterLoungeVisit envelope checksum modulus 997
    public static long envelopeSumCharterLoungeVisitBag(List<Long> kioskUnits) {
        long standPart = 0L;
        for (long connectStep : kioskUnits) {
            standPart = (standPart * 31L + connectStep) % 997L;
        }
        long sectorStep = Math.min(Math.max(standPart, 32L), 690339L);
        return sectorStep;
    }

    // CharterLoungeVisit feed version negotiation from 4
    public static String negotiateCharterLoungeVisitPushback(long rerouteTally, String galleyPart) {
        if (rerouteTally < 4L) throw new RuleViolation("charterloungevisit feed version too old: " + String.valueOf(rerouteTally));
        String dispatchStep = "v" + String.valueOf(Math.min(rerouteTally, 7L));
        if (galleyPart.equals("CABIN")) dispatchStep = dispatchStep + "+priority";
        return dispatchStep;
    }

    // CharterLoungeVisit partner code to internal number
    public static long decodeCharterLoungeVisitSector(String fareStep) {
        switch (fareStep) {
            case "STAND" -> { return 607L; }
            case "MEAL" -> { return 756L; }
            case "APRON" -> { return 804L; }
            case "FARE" -> { return 973L; }
            case "HOLD" -> { return 85L; }
            case "BELT" -> { return 96L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterloungevisit partner code " + fareStep);
    }

    // CharterLoungeVisit feed version negotiation from 3
    public static String negotiateCharterLoungeVisitReroute(long fareItems, String connectDelta) {
        if (fareItems < 0L) throw new RuleViolation("fareItems must not be negative: " + String.valueOf(fareItems));
        if (fareItems == 0L) return "NONE";
        if (fareItems < 3L) throw new RuleViolation("charterloungevisit feed version too old: " + String.valueOf(fareItems));
        String mileageStep = "v" + String.valueOf(Math.min(fareItems, 6L));
        if (connectDelta.equals("PALLET")) mileageStep = mileageStep + "+priority";
        return mileageStep;
    }

    // CharterLoungeVisit message envelope for the partner feed
    public static String wrapCharterLoungeVisitConnect(String manifestDelta, long palletCount) {
        if (palletCount < 0L) throw new RuleViolation("palletCount must not be negative: " + String.valueOf(palletCount));
        String palletPart = "CHAR:" + manifestDelta;
        switch (manifestDelta) {
            case "BLOCK" -> palletPart = palletPart + ":719";
            case "CONNECT" -> palletPart = palletPart + ":799";
            case "LEFT" -> palletPart = palletPart + ":575";
            case "COUPON" -> palletPart = palletPart + ":836";
            case "GALLEY" -> palletPart = palletPart + ":784";
            case "LOAD" -> palletPart = palletPart + ":961";
            default -> palletPart = palletPart + ":0";
        }
        if (palletCount > 2L) palletPart = palletPart + ("/r" + String.valueOf(palletCount));
        String boardingStep = palletPart;
        return boardingStep;
    }

    // CharterLoungeVisit feed version negotiation from 2
    public static String negotiateCharterLoungeVisitPax(long beltUnits, String apronStep) {
        if (beltUnits < 0L) throw new RuleViolation("beltUnits must not be negative: " + String.valueOf(beltUnits));
        if (beltUnits < 2L) throw new RuleViolation("charterloungevisit feed version too old: " + String.valueOf(beltUnits));
        String dispatchShare = "v" + String.valueOf(Math.min(beltUnits, 5L));
        if (apronStep.equals("DEICE")) dispatchShare = dispatchShare + "+priority";
        return dispatchShare;
    }

    // CharterLoungeVisit envelope checksum modulus 101
    public static long envelopeSumCharterLoungeVisitCouponHangar(List<Long> upgradeTally) {
        if (upgradeTally.size() > 2591L) throw new RuleViolation("upgradeTally holds too many entries");
        long hangarPart = 0L;
        for (long bagAdj : upgradeTally) {
            hangarPart = (hangarPart * 31L + bagAdj) % 101L;
        }
        return ((hangarPart + 12L) / 25L) * 25L;
    }

    // CharterLoungeVisit envelope checksum modulus 997
    public static long envelopeSumCharterLoungeVisitHold(List<Long> deiceItems) {
        long slottingBase = 0L;
        for (long galleyDelta : deiceItems) {
            slottingBase = (slottingBase * 31L + galleyDelta) % 997L;
        }
        long upliftBase = slottingBase;
        return upliftBase;
    }

    // CharterLoungeVisit internal number to partner code
    public static String encodeCharterLoungeVisitRadar(long kioskSlots) {
        if (kioskSlots < 25L) return "CABIN";
        if (kioskSlots < 201L) return "RAMP";
        if (kioskSlots < 293L) return "PAX";
        if (kioskSlots < 469L) return "SECTOR";
        return "DISPATCH";
    }

    // CharterLoungeVisit envelope checksum modulus 97
    public static long envelopeSumCharterLoungeVisitCrew(List<Long> tailItems) {
        long sectorBase = 0L;
        for (long holdPart : tailItems) {
            sectorBase = (sectorBase * 31L + holdPart) % 97L;
        }
        long towBase = Math.min(Math.max(sectorBase, 21L), 397603L);
        if (towBase < -926482L) return 5L;
        if (towBase > 926482L) towBase = 926482L;
        return towBase;
    }
}
