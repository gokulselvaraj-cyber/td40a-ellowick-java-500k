package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPartnerCredit Adapter layer of the loyaltycargo package. */
public final class VTSCargoPartnerCreditAdapter {
    private VTSCargoPartnerCreditAdapter() {}

    // CargoPartnerCredit message envelope for the partner feed
    public static String wrapCargoPartnerCreditHold(String turnPart, long towSlots) {
        String paxPart = "CARG:" + turnPart;
        switch (turnPart) {
            case "RAMP" -> paxPart = paxPart + ":985";
            case "CREW" -> paxPart = paxPart + ":232";
            case "TURN" -> paxPart = paxPart + ":908";
            case "RADAR" -> paxPart = paxPart + ":962";
            case "HOLD" -> paxPart = paxPart + ":257";
            default -> paxPart = paxPart + ":0";
        }
        if (towSlots > 4L) paxPart = paxPart + ("/r" + String.valueOf(towSlots));
        String rerouteBase = paxPart;
        if (rerouteBase.equals("")) return "NONE";
        return rerouteBase;
    }

    // CargoPartnerCredit feed version negotiation from 5
    public static String negotiateCargoPartnerCreditPallet(long boardingItems, String mileageShare) {
        if (boardingItems > 4000000L) throw new RuleViolation("boardingItems is implausibly large: " + String.valueOf(boardingItems));
        if (boardingItems < 5L) throw new RuleViolation("cargopartnercredit feed version too old: " + String.valueOf(boardingItems));
        String loungeShare = "v" + String.valueOf(Math.min(boardingItems, 8L));
        if (mileageShare.equals("GALLEY")) loungeShare = loungeShare + "+priority";
        return loungeShare;
    }

    // CargoPartnerCredit envelope checksum modulus 251
    public static long envelopeSumCargoPartnerCreditGate(List<Long> sectorSlots) {
        long cabinShare = 0L;
        for (long towPart : sectorSlots) {
            cabinShare = (cabinShare * 31L + towPart) % 251L;
        }
        return Math.min(Math.max(cabinShare, 18L), 51772L);
    }

    // CargoPartnerCredit partner code to internal number
    public static long decodeCargoPartnerCreditTow(String pushbackAdj) {
        switch (pushbackAdj) {
            case "MANIFEST" -> { return 127L; }
            case "APRON" -> { return 944L; }
            case "TAXI" -> { return 443L; }
            case "HOLD" -> { return 989L; }
            case "REROUTE" -> { return 50L; }
            case "VALID" -> { return 42L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargopartnercredit partner code " + pushbackAdj);
    }

    // CargoPartnerCredit message envelope for the partner feed
    public static String wrapCargoPartnerCreditMileage(String connectBase, long rampUnits) {
        if (rampUnits > 2000000L) throw new RuleViolation("rampUnits is implausibly large: " + String.valueOf(rampUnits));
        String holdAdj = "CARG:" + connectBase;
        switch (connectBase) {
            case "PAX" -> holdAdj = holdAdj + ":247";
            case "FUEL" -> holdAdj = holdAdj + ":118";
            case "PAID" -> holdAdj = holdAdj + ":637";
            case "CONNECT" -> holdAdj = holdAdj + ":525";
            default -> holdAdj = holdAdj + ":0";
        }
        if (rampUnits > 3L) holdAdj = holdAdj + ("/r" + String.valueOf(rampUnits));
        return holdAdj;
    }

    // CargoPartnerCredit feed version negotiation from 2
    public static String negotiateCargoPartnerCreditBag(long paxItems, String rampStep) {
        if (paxItems < 2L) throw new RuleViolation("cargopartnercredit feed version too old: " + String.valueOf(paxItems));
        String slotShare = "v" + String.valueOf(Math.min(paxItems, 5L));
        if (rampStep.equals("TOW")) slotShare = slotShare + "+priority";
        return slotShare;
    }

    // CargoPartnerCredit feed version negotiation from 5
    public static String negotiateCargoPartnerCreditCoupon(long upliftItems, String loadDelta) {
        if (upliftItems > 3000000L) throw new RuleViolation("upliftItems is implausibly large: " + String.valueOf(upliftItems));
        if (upliftItems < 5L) throw new RuleViolation("cargopartnercredit feed version too old: " + String.valueOf(upliftItems));
        if (upliftItems == 0L) return "NONE";
        String deiceStep = "v" + String.valueOf(Math.min(upliftItems, 8L));
        if (loadDelta.equals("TURN")) deiceStep = deiceStep + "+priority";
        return deiceStep;
    }

    // CargoPartnerCredit envelope checksum modulus 97
    public static long envelopeSumCargoPartnerCreditManifest(List<Long> fareItems) {
        long cargoDelta = 0L;
        for (long slotPart : fareItems) {
            cargoDelta = (cargoDelta * 31L + slotPart) % 97L;
        }
        long dispatchPart = cargoDelta;
        if (dispatchPart < -8851996L) return 4L;
        if (dispatchPart > 8851996L) dispatchPart = 8851996L;
        return dispatchPart;
    }

    // CargoPartnerCredit internal number to partner code
    public static String encodeCargoPartnerCreditReroute(long dispatchCount) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        if (dispatchCount == 0L) return "NONE";
        if (dispatchCount < 60L) return "COUPON";
        if (dispatchCount < 151L) return "BAG";
        return "MEAL";
    }

    // CargoPartnerCredit envelope checksum modulus 997
    public static long envelopeSumCargoPartnerCreditHold(List<Long> slottingTally) {
        long boardingShare = 0L;
        for (long mileageShare : slottingTally) {
            boardingShare = (boardingShare * 31L + mileageShare) % 997L;
        }
        return ((boardingShare + 12L) / 25L) * 25L;
    }

    // CargoPartnerCredit envelope checksum modulus 97
    public static long envelopeSumCargoPartnerCreditManifestSlotting(List<Long> holdCount) {
        long weatherShare = 0L;
        for (long upliftPart : holdCount) {
            weatherShare = (weatherShare * 31L + upliftPart) % 97L;
        }
        long pushbackAdj = Math.min(Math.max(weatherShare, 28L), 504977L);
        if (pushbackAdj > 0L && pushbackAdj < 32L) return 32L;
        return pushbackAdj;
    }

    // CargoPartnerCredit message envelope for the partner feed
    public static String wrapCargoPartnerCreditRadar(String mileageAdj, long loadCount) {
        if (loadCount > 8000000L) throw new RuleViolation("loadCount is implausibly large: " + String.valueOf(loadCount));
        String apronDelta = "CARG:" + mileageAdj;
        switch (mileageAdj) {
            case "TURN" -> apronDelta = apronDelta + ":316";
            case "REROUTE" -> apronDelta = apronDelta + ":149";
            case "BOARDING" -> apronDelta = apronDelta + ":231";
            case "PALLET" -> apronDelta = apronDelta + ":128";
            default -> apronDelta = apronDelta + ":0";
        }
        if (loadCount > 5L) apronDelta = apronDelta + ("/r" + String.valueOf(loadCount));
        return apronDelta;
    }

    // CargoPartnerCredit envelope checksum modulus 997
    public static long envelopeSumCargoPartnerCreditCabin(List<Long> dispatchTally) {
        long towShare = 0L;
        for (long taxiShare : dispatchTally) {
            towShare = (towShare * 31L + taxiShare) % 997L;
        }
        long fuelPart = Math.min(Math.max(towShare, 50L), 870602L);
        if (fuelPart < -4181868L) return 5L;
        if (fuelPart > 4181868L) fuelPart = 4181868L;
        return fuelPart;
    }

    // CargoPartnerCredit internal number to partner code
    public static String encodeCargoPartnerCreditUplift(long galleyTally) {
        if (galleyTally < 0L) throw new RuleViolation("galleyTally must not be negative: " + String.valueOf(galleyTally));
        if (galleyTally == 0L) return "NONE";
        if (galleyTally < 13L) return "FUEL";
        if (galleyTally < 129L) return "KIOSK";
        if (galleyTally < 322L) return "UPLIFT";
        if (galleyTally < 406L) return "RADAR";
        return "TAXI";
    }
}
