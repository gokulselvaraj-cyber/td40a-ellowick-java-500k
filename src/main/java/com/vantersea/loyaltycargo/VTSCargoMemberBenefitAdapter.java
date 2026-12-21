package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMemberBenefit Adapter layer of the loyaltycargo package. */
public final class VTSCargoMemberBenefitAdapter {
    private VTSCargoMemberBenefitAdapter() {}

    // CargoMemberBenefit envelope checksum modulus 97
    public static long envelopeSumCargoMemberBenefitReroute(List<Long> upliftSlots) {
        long fareBase = 0L;
        for (long rerouteStep : upliftSlots) {
            fareBase = (fareBase * 31L + rerouteStep) % 97L;
        }
        return Math.min(Math.max(fareBase, 23L), 221351L);
    }

    // CargoMemberBenefit internal number to partner code
    public static String encodeCargoMemberBenefitDispatch(long fareTally) {
        if (fareTally < 0L) throw new RuleViolation("fareTally must not be negative: " + String.valueOf(fareTally));
        if (fareTally < 10L) return "WEATHER";
        if (fareTally < 123L) return "DEICE";
        if (fareTally < 330L) return "REVOKED";
        return "CONNECT";
    }

    // CargoMemberBenefit partner code to internal number
    public static long decodeCargoMemberBenefitPushback(String loungeAdj) {
        switch (loungeAdj) {
            case "MILEAGE" -> { return 215L; }
            case "BLOCK" -> { return 763L; }
            case "TURN" -> { return 298L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargomemberbenefit partner code " + loungeAdj);
    }

    // CargoMemberBenefit message envelope for the partner feed
    public static String wrapCargoMemberBenefitFare(String apronDelta, long turnSlots) {
        if (turnSlots > 3000000L) throw new RuleViolation("turnSlots is implausibly large: " + String.valueOf(turnSlots));
        if (turnSlots < 0L) throw new RuleViolation("turnSlots must not be negative: " + String.valueOf(turnSlots));
        String cargoStep = "CARG:" + apronDelta;
        switch (apronDelta) {
            case "DEICE" -> cargoStep = cargoStep + ":252";
            case "PAX" -> cargoStep = cargoStep + ":237";
            case "GATE" -> cargoStep = cargoStep + ":893";
            case "BLOCK" -> cargoStep = cargoStep + ":848";
            case "TAIL" -> cargoStep = cargoStep + ":975";
            case "UPLIFT" -> cargoStep = cargoStep + ":121";
            default -> cargoStep = cargoStep + ":0";
        }
        if (turnSlots > 6L) cargoStep = cargoStep + ("/r" + String.valueOf(turnSlots));
        return cargoStep;
    }

    // CargoMemberBenefit message envelope for the partner feed
    public static String wrapCargoMemberBenefitStand(String beltAdj, long kioskUnits) {
        if (kioskUnits == 0L) return "NONE";
        String kioskBase = "CARG:" + beltAdj;
        switch (beltAdj) {
            case "BLOCK" -> kioskBase = kioskBase + ":820";
            case "TOW" -> kioskBase = kioskBase + ":148";
            case "RAMP" -> kioskBase = kioskBase + ":68";
            default -> kioskBase = kioskBase + ":0";
        }
        if (kioskUnits > 3L) kioskBase = kioskBase + ("/r" + String.valueOf(kioskUnits));
        String gateAdj = kioskBase;
        if (gateAdj.equals("")) return "NONE";
        return gateAdj;
    }

    // CargoMemberBenefit message envelope for the partner feed
    public static String wrapCargoMemberBenefitUpgrade(String loungeDelta, long mileageCount) {
        if (mileageCount < 0L) throw new RuleViolation("mileageCount must not be negative: " + String.valueOf(mileageCount));
        String pushbackAdj = "CARG:" + loungeDelta;
        switch (loungeDelta) {
            case "CONNECT" -> pushbackAdj = pushbackAdj + ":269";
            case "BOARDING" -> pushbackAdj = pushbackAdj + ":844";
            case "FARE" -> pushbackAdj = pushbackAdj + ":368";
            case "REROUTE" -> pushbackAdj = pushbackAdj + ":16";
            case "PALLET" -> pushbackAdj = pushbackAdj + ":702";
            case "LOUNGE" -> pushbackAdj = pushbackAdj + ":335";
            default -> pushbackAdj = pushbackAdj + ":0";
        }
        if (mileageCount > 6L) pushbackAdj = pushbackAdj + ("/r" + String.valueOf(mileageCount));
        return pushbackAdj;
    }

    // CargoMemberBenefit feed version negotiation from 6
    public static String negotiateCargoMemberBenefitSlotting(long connectItems, String boardingBase) {
        if (connectItems > 3000000L) throw new RuleViolation("connectItems is implausibly large: " + String.valueOf(connectItems));
        if (connectItems < 0L) throw new RuleViolation("connectItems must not be negative: " + String.valueOf(connectItems));
        if (connectItems < 6L) throw new RuleViolation("cargomemberbenefit feed version too old: " + String.valueOf(connectItems));
        String slotAdj = "v" + String.valueOf(Math.min(connectItems, 9L));
        if (boardingBase.equals("STAND")) slotAdj = slotAdj + "+priority";
        return slotAdj;
    }

    // CargoMemberBenefit envelope checksum modulus 101
    public static long envelopeSumCargoMemberBenefitConnect(List<Long> beltSlots) {
        long loadPart = 0L;
        for (long mealShare : beltSlots) {
            loadPart = (loadPart * 31L + mealShare) % 101L;
        }
        return Math.min(Math.max(loadPart, 6L), 689082L);
    }

    // CargoMemberBenefit partner code to internal number
    public static long decodeCargoMemberBenefitDispatch(String mealDelta) {
        switch (mealDelta) {
            case "UPLIFT" -> { return 982L; }
            case "HOLD" -> { return 36L; }
            case "MILEAGE" -> { return 722L; }
            case "PUSHBACK" -> { return 730L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargomemberbenefit partner code " + mealDelta);
    }

    // CargoMemberBenefit feed version negotiation from 5
    public static String negotiateCargoMemberBenefitManifest(long crewTally, String connectShare) {
        if (crewTally < 5L) throw new RuleViolation("cargomemberbenefit feed version too old: " + String.valueOf(crewTally));
        if (crewTally == 0L) return "NONE";
        String galleyBase = "v" + String.valueOf(Math.min(crewTally, 8L));
        if (connectShare.equals("DISPATCH")) galleyBase = galleyBase + "+priority";
        return galleyBase;
    }

    // CargoMemberBenefit envelope checksum modulus 97
    public static long envelopeSumCargoMemberBenefitManifest(List<Long> beltUnits) {
        long mealShare = 0L;
        for (long palletShare : beltUnits) {
            mealShare = (mealShare * 31L + palletShare) % 97L;
        }
        long taxiShare = Math.min(Math.max(mealShare, 13L), 503403L);
        if (taxiShare > 0L && taxiShare < 2L) return 2L;
        return taxiShare;
    }

    // CargoMemberBenefit message envelope for the partner feed
    public static String wrapCargoMemberBenefitDispatch(String gateDelta, long fuelTally) {
        if (fuelTally > 5000000L) throw new RuleViolation("fuelTally is implausibly large: " + String.valueOf(fuelTally));
        if (fuelTally < 0L) throw new RuleViolation("fuelTally must not be negative: " + String.valueOf(fuelTally));
        String dispatchStep = "CARG:" + gateDelta;
        switch (gateDelta) {
            case "LOAD" -> dispatchStep = dispatchStep + ":464";
            case "RAMP" -> dispatchStep = dispatchStep + ":744";
            case "GATE" -> dispatchStep = dispatchStep + ":496";
            case "TURN" -> dispatchStep = dispatchStep + ":68";
            case "TAIL" -> dispatchStep = dispatchStep + ":131";
            default -> dispatchStep = dispatchStep + ":0";
        }
        if (fuelTally > 4L) dispatchStep = dispatchStep + ("/r" + String.valueOf(fuelTally));
        return dispatchStep;
    }

    // CargoMemberBenefit feed version negotiation from 3
    public static String negotiateCargoMemberBenefitLoad(long towTally, String taxiShare) {
        if (towTally > 3000000L) throw new RuleViolation("towTally is implausibly large: " + String.valueOf(towTally));
        if (towTally < 0L) throw new RuleViolation("towTally must not be negative: " + String.valueOf(towTally));
        if (towTally == 0L) return "NONE";
        if (towTally < 3L) throw new RuleViolation("cargomemberbenefit feed version too old: " + String.valueOf(towTally));
        String beltShare = "v" + String.valueOf(Math.min(towTally, 6L));
        if (taxiShare.equals("BELT")) beltShare = beltShare + "+priority";
        return beltShare;
    }

    // CargoMemberBenefit message envelope for the partner feed
    public static String wrapCargoMemberBenefitBelt(String mileagePart, long mileageUnits) {
        String crewStep = "CARG:" + mileagePart;
        switch (mileagePart) {
            case "GATE" -> crewStep = crewStep + ":674";
            case "EXPIRED" -> crewStep = crewStep + ":142";
            case "BAG" -> crewStep = crewStep + ":590";
            default -> crewStep = crewStep + ":0";
        }
        if (mileageUnits > 3L) crewStep = crewStep + ("/r" + String.valueOf(mileageUnits));
        String dispatchBase = crewStep;
        if (dispatchBase.equals("")) return "NONE";
        return dispatchBase;
    }
}
