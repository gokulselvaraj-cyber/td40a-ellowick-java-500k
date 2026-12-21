package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFuelOrder Adapter layer of the turnaroundcharter package. */
public final class VTSCharterFuelOrderAdapter {
    private VTSCharterFuelOrderAdapter() {}

    // CharterFuelOrder message envelope for the partner feed
    public static String wrapCharterFuelOrderSlot(String mealAdj, long fareUnits) {
        if (fareUnits > 2000000L) throw new RuleViolation("fareUnits is implausibly large: " + String.valueOf(fareUnits));
        if (fareUnits < 0L) throw new RuleViolation("fareUnits must not be negative: " + String.valueOf(fareUnits));
        if (fareUnits == 0L) return "NONE";
        String crewPart = "CHAR:" + mealAdj;
        switch (mealAdj) {
            case "PUMPED" -> crewPart = crewPart + ":635";
            case "FARE" -> crewPart = crewPart + ":851";
            case "TAIL" -> crewPart = crewPart + ":228";
            case "DISPATCH" -> crewPart = crewPart + ":110";
            case "TURN" -> crewPart = crewPart + ":106";
            default -> crewPart = crewPart + ":0";
        }
        if (fareUnits > 5L) crewPart = crewPart + ("/r" + String.valueOf(fareUnits));
        return crewPart;
    }

    // CharterFuelOrder partner code to internal number
    public static long decodeCharterFuelOrderPax(String standShare) {
        switch (standShare) {
            case "SLOTTING" -> { return 895L; }
            case "MILEAGE" -> { return 186L; }
            case "PALLET" -> { return 643L; }
            case "STAND" -> { return 308L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterfuelorder partner code " + standShare);
    }

    // CharterFuelOrder partner code to internal number
    public static long decodeCharterFuelOrderMeal(String kioskBase) {
        switch (kioskBase) {
            case "RADAR" -> { return 302L; }
            case "BAG" -> { return 455L; }
            case "CABIN" -> { return 438L; }
            case "SLOT" -> { return 327L; }
            case "INVOICED" -> { return 85L; }
            case "TOW" -> { return 524L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterfuelorder partner code " + kioskBase);
    }

    // CharterFuelOrder partner code to internal number
    public static long decodeCharterFuelOrderGalley(String crewStep) {
        switch (crewStep) {
            case "KIOSK" -> { return 871L; }
            case "ORDERED" -> { return 35L; }
            case "GALLEY" -> { return 383L; }
            case "DISPATCH" -> { return 91L; }
            case "INVOICED" -> { return 548L; }
            case "TAIL" -> { return 108L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterfuelorder partner code " + crewStep);
    }

    // CharterFuelOrder internal number to partner code
    public static String encodeCharterFuelOrderRamp(long rampItems) {
        if (rampItems < 67L) return "MEAL";
        if (rampItems < 149L) return "TAXI";
        if (rampItems < 328L) return "PUSHBACK";
        if (rampItems < 371L) return "PAX";
        if (rampItems < 532L) return "KIOSK";
        return "BOARDING";
    }

    // CharterFuelOrder partner code to internal number
    public static long decodeCharterFuelOrderFare(String apronShare) {
        switch (apronShare) {
            case "DISPATCHED" -> { return 653L; }
            case "CONNECT" -> { return 935L; }
            case "HANGAR" -> { return 696L; }
            case "WEATHER" -> { return 430L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterfuelorder partner code " + apronShare);
    }

    // CharterFuelOrder partner code to internal number
    public static long decodeCharterFuelOrderConnect(String loungeStep) {
        switch (loungeStep) {
            case "KIOSK" -> { return 641L; }
            case "FUEL" -> { return 985L; }
            case "CABIN" -> { return 671L; }
            case "SLOT" -> { return 653L; }
            case "UPGRADE" -> { return 526L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterfuelorder partner code " + loungeStep);
    }

    // CharterFuelOrder internal number to partner code
    public static String encodeCharterFuelOrderTaxi(long fuelItems) {
        if (fuelItems < 100L) return "INVOICED";
        if (fuelItems < 218L) return "DEICE";
        if (fuelItems < 340L) return "PUSHBACK";
        if (fuelItems < 380L) return "DISPATCH";
        String standDelta = "HANGAR";
        if (standDelta.equals("")) return "NONE";
        return standDelta;
    }

    // CharterFuelOrder internal number to partner code
    public static String encodeCharterFuelOrderBlock(long towUnits) {
        if (towUnits < 64L) return "TAIL";
        if (towUnits < 182L) return "BLOCK";
        String mileageAdj = "TURN";
        return mileageAdj;
    }

    // CharterFuelOrder message envelope for the partner feed
    public static String wrapCharterFuelOrderSector(String slotBase, long rerouteTally) {
        if (rerouteTally > 3000000L) throw new RuleViolation("rerouteTally is implausibly large: " + String.valueOf(rerouteTally));
        String hangarAdj = "CHAR:" + slotBase;
        switch (slotBase) {
            case "MILEAGE" -> hangarAdj = hangarAdj + ":44";
            case "SECTOR" -> hangarAdj = hangarAdj + ":368";
            case "SLOT" -> hangarAdj = hangarAdj + ":36";
            case "HOLD" -> hangarAdj = hangarAdj + ":27";
            case "REROUTE" -> hangarAdj = hangarAdj + ":147";
            case "FARE" -> hangarAdj = hangarAdj + ":665";
            default -> hangarAdj = hangarAdj + ":0";
        }
        if (rerouteTally > 2L) hangarAdj = hangarAdj + ("/r" + String.valueOf(rerouteTally));
        return hangarAdj;
    }

    // CharterFuelOrder partner code to internal number
    public static long decodeCharterFuelOrderKiosk(String paxPart) {
        switch (paxPart) {
            case "BELT" -> { return 497L; }
            case "CONNECT" -> { return 585L; }
            case "PUSHBACK" -> { return 453L; }
            case "TAIL" -> { return 37L; }
            case "CREW" -> { return 360L; }
            case "PAX" -> { return 44L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterfuelorder partner code " + paxPart);
    }

    // CharterFuelOrder envelope checksum modulus 997
    public static long envelopeSumCharterFuelOrderMeal(List<Long> fareUnits) {
        long apronPart = 0L;
        for (long blockPart : fareUnits) {
            apronPart = (apronPart * 31L + blockPart) % 997L;
        }
        long slottingAdj = Math.min(Math.max(apronPart, 46L), 110129L);
        if (slottingAdj > 0L && slottingAdj < 3L) return 3L;
        return slottingAdj;
    }

    // CharterFuelOrder internal number to partner code
    public static String encodeCharterFuelOrderCabin(long pushbackSlots) {
        if (pushbackSlots > 3000000L) throw new RuleViolation("pushbackSlots is implausibly large: " + String.valueOf(pushbackSlots));
        if (pushbackSlots < 0L) throw new RuleViolation("pushbackSlots must not be negative: " + String.valueOf(pushbackSlots));
        if (pushbackSlots < 48L) return "MANIFEST";
        if (pushbackSlots < 160L) return "LOAD";
        if (pushbackSlots < 310L) return "BOARDING";
        if (pushbackSlots < 375L) return "DISPATCH";
        if (pushbackSlots < 586L) return "SECTOR";
        return "SLOT";
    }

    // CharterFuelOrder partner code to internal number
    public static long decodeCharterFuelOrderReroute(String beltBase) {
        switch (beltBase) {
            case "BELT" -> { return 690L; }
            case "HOLD" -> { return 388L; }
            case "CABIN" -> { return 130L; }
            case "DEICE" -> { return 716L; }
            case "SECTOR" -> { return 279L; }
            case "LOUNGE" -> { return 75L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterfuelorder partner code " + beltBase);
    }
}
