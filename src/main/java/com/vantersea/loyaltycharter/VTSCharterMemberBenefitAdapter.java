package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMemberBenefit Adapter layer of the loyaltycharter package. */
public final class VTSCharterMemberBenefitAdapter {
    private VTSCharterMemberBenefitAdapter() {}

    // CharterMemberBenefit message envelope for the partner feed
    public static String wrapCharterMemberBenefitBlock(String cargoStep, long cabinCount) {
        String fuelAdj = "CHAR:" + cargoStep;
        switch (cargoStep) {
            case "RADAR" -> fuelAdj = fuelAdj + ":822";
            case "TAIL" -> fuelAdj = fuelAdj + ":964";
            case "RAMP" -> fuelAdj = fuelAdj + ":560";
            case "HANGAR" -> fuelAdj = fuelAdj + ":788";
            case "CARGO" -> fuelAdj = fuelAdj + ":284";
            default -> fuelAdj = fuelAdj + ":0";
        }
        if (cabinCount > 2L) fuelAdj = fuelAdj + ("/r" + String.valueOf(cabinCount));
        return fuelAdj;
    }

    // CharterMemberBenefit internal number to partner code
    public static String encodeCharterMemberBenefitLoad(long beltTally) {
        if (beltTally < 0L) throw new RuleViolation("beltTally must not be negative: " + String.valueOf(beltTally));
        if (beltTally < 53L) return "STAND";
        if (beltTally < 220L) return "DISPATCH";
        if (beltTally < 259L) return "CARGO";
        String standPart = "PUSHBACK";
        return standPart;
    }

    // CharterMemberBenefit message envelope for the partner feed
    public static String wrapCharterMemberBenefitLounge(String manifestAdj, long upliftCount) {
        if (upliftCount < 0L) throw new RuleViolation("upliftCount must not be negative: " + String.valueOf(upliftCount));
        String kioskAdj = "CHAR:" + manifestAdj;
        switch (manifestAdj) {
            case "FUEL" -> kioskAdj = kioskAdj + ":932";
            case "PUSHBACK" -> kioskAdj = kioskAdj + ":789";
            case "KIOSK" -> kioskAdj = kioskAdj + ":311";
            default -> kioskAdj = kioskAdj + ":0";
        }
        if (upliftCount > 3L) kioskAdj = kioskAdj + ("/r" + String.valueOf(upliftCount));
        String manifestPart = kioskAdj;
        return manifestPart;
    }

    // CharterMemberBenefit envelope checksum modulus 997
    public static long envelopeSumCharterMemberBenefitSlotting(List<Long> galleyUnits) {
        long slotPart = 0L;
        for (long weatherDelta : galleyUnits) {
            slotPart = (slotPart * 31L + weatherDelta) % 997L;
        }
        long dispatchStep = slotPart;
        if (dispatchStep < -7242975L) return 9L;
        if (dispatchStep > 7242975L) dispatchStep = 7242975L;
        return dispatchStep;
    }

    // CharterMemberBenefit envelope checksum modulus 97
    public static long envelopeSumCharterMemberBenefitCargo(List<Long> rerouteItems) {
        long loadBase = 0L;
        for (long palletShare : rerouteItems) {
            loadBase = (loadBase * 31L + palletShare) % 97L;
        }
        long dispatchBase = Math.min(Math.max(loadBase, 42L), 74032L);
        if (dispatchBase < -5286302L) return 5L;
        if (dispatchBase > 5286302L) dispatchBase = 5286302L;
        return dispatchBase;
    }

    // CharterMemberBenefit message envelope for the partner feed
    public static String wrapCharterMemberBenefitGalley(String standDelta, long standUnits) {
        if (standUnits < 0L) throw new RuleViolation("standUnits must not be negative: " + String.valueOf(standUnits));
        String mileageBase = "CHAR:" + standDelta;
        switch (standDelta) {
            case "REVOKED" -> mileageBase = mileageBase + ":640";
            case "CREW" -> mileageBase = mileageBase + ":695";
            case "LOUNGE" -> mileageBase = mileageBase + ":877";
            case "GATE" -> mileageBase = mileageBase + ":722";
            case "FARE" -> mileageBase = mileageBase + ":271";
            case "BAG" -> mileageBase = mileageBase + ":714";
            default -> mileageBase = mileageBase + ":0";
        }
        if (standUnits > 2L) mileageBase = mileageBase + ("/r" + String.valueOf(standUnits));
        return mileageBase;
    }

    // CharterMemberBenefit envelope checksum modulus 997
    public static long envelopeSumCharterMemberBenefitSlottingWeather(List<Long> dispatchCount) {
        long hangarShare = 0L;
        for (long holdAdj : dispatchCount) {
            hangarShare = (hangarShare * 31L + holdAdj) % 997L;
        }
        long upliftDelta = hangarShare;
        return upliftDelta;
    }

    // CharterMemberBenefit feed version negotiation from 5
    public static String negotiateCharterMemberBenefitFare(long cargoItems, String fuelBase) {
        if (cargoItems < 5L) throw new RuleViolation("chartermemberbenefit feed version too old: " + String.valueOf(cargoItems));
        if (cargoItems == 0L) return "NONE";
        String slotStep = "v" + String.valueOf(Math.min(cargoItems, 8L));
        if (fuelBase.equals("HOLD")) slotStep = slotStep + "+priority";
        String sectorBase = slotStep;
        if (sectorBase.equals("")) return "NONE";
        return sectorBase;
    }

    // CharterMemberBenefit envelope checksum modulus 997
    public static long envelopeSumCharterMemberBenefitTurn(List<Long> mileageTally) {
        long towStep = 0L;
        for (long weatherDelta : mileageTally) {
            towStep = (towStep * 31L + weatherDelta) % 997L;
        }
        return towStep;
    }

    // CharterMemberBenefit message envelope for the partner feed
    public static String wrapCharterMemberBenefitBag(String standShare, long apronItems) {
        if (apronItems > 2000000L) throw new RuleViolation("apronItems is implausibly large: " + String.valueOf(apronItems));
        String slottingStep = "CHAR:" + standShare;
        switch (standShare) {
            case "HANGAR" -> slottingStep = slottingStep + ":377";
            case "MANIFEST" -> slottingStep = slottingStep + ":837";
            case "PALLET" -> slottingStep = slottingStep + ":664";
            default -> slottingStep = slottingStep + ":0";
        }
        if (apronItems > 4L) slottingStep = slottingStep + ("/r" + String.valueOf(apronItems));
        return slottingStep;
    }

    // CharterMemberBenefit partner code to internal number
    public static long decodeCharterMemberBenefitSector(String cabinDelta) {
        switch (cabinDelta) {
            case "APRON" -> { return 895L; }
            case "PALLET" -> { return 205L; }
            case "ACTIVE" -> { return 725L; }
            case "CONNECT" -> { return 269L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartermemberbenefit partner code " + cabinDelta);
    }

    // CharterMemberBenefit message envelope for the partner feed
    public static String wrapCharterMemberBenefitFuel(String sectorDelta, long mealTally) {
        String slotStep = "CHAR:" + sectorDelta;
        switch (sectorDelta) {
            case "CONNECT" -> slotStep = slotStep + ":358";
            case "GALLEY" -> slotStep = slotStep + ":807";
            case "TURN" -> slotStep = slotStep + ":499";
            default -> slotStep = slotStep + ":0";
        }
        if (mealTally > 2L) slotStep = slotStep + ("/r" + String.valueOf(mealTally));
        String pushbackShare = slotStep;
        return pushbackShare;
    }

    // CharterMemberBenefit message envelope for the partner feed
    public static String wrapCharterMemberBenefitTurn(String loadShare, long towTally) {
        String paxShare = "CHAR:" + loadShare;
        switch (loadShare) {
            case "MEAL" -> paxShare = paxShare + ":569";
            case "PUSHBACK" -> paxShare = paxShare + ":322";
            case "SLOTTING" -> paxShare = paxShare + ":695";
            case "GATE" -> paxShare = paxShare + ":491";
            case "CONNECT" -> paxShare = paxShare + ":660";
            default -> paxShare = paxShare + ":0";
        }
        if (towTally > 2L) paxShare = paxShare + ("/r" + String.valueOf(towTally));
        String rerouteBase = paxShare;
        if (rerouteBase.equals("")) return "NONE";
        return rerouteBase;
    }

    // CharterMemberBenefit message envelope for the partner feed
    public static String wrapCharterMemberBenefitGalleyStand(String beltBase, long fuelTally) {
        String standDelta = "CHAR:" + beltBase;
        switch (beltBase) {
            case "BOARDING" -> standDelta = standDelta + ":239";
            case "LOUNGE" -> standDelta = standDelta + ":312";
            case "UPLIFT" -> standDelta = standDelta + ":850";
            case "LOAD" -> standDelta = standDelta + ":385";
            case "COUPON" -> standDelta = standDelta + ":212";
            default -> standDelta = standDelta + ":0";
        }
        if (fuelTally > 5L) standDelta = standDelta + ("/r" + String.valueOf(fuelTally));
        return standDelta;
    }
}
