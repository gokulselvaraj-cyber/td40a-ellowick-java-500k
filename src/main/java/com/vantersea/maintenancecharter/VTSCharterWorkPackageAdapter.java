package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWorkPackage Adapter layer of the maintenancecharter package. */
public final class VTSCharterWorkPackageAdapter {
    private VTSCharterWorkPackageAdapter() {}

    // CharterWorkPackage partner code to internal number
    public static long decodeCharterWorkPackageDispatch(String gateBase) {
        switch (gateBase) {
            case "BLOCK" -> { return 211L; }
            case "UPGRADE" -> { return 69L; }
            case "FUEL" -> { return 712L; }
            case "PUSHBACK" -> { return 810L; }
            case "BOARDING" -> { return 365L; }
            case "CARGO" -> { return 177L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterworkpackage partner code " + gateBase);
    }

    // CharterWorkPackage internal number to partner code
    public static String encodeCharterWorkPackageFare(long mileageSlots) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        if (mileageSlots < 81L) return "MILEAGE";
        if (mileageSlots < 121L) return "KIOSK";
        if (mileageSlots < 258L) return "DISPATCH";
        if (mileageSlots < 440L) return "PLANNED";
        if (mileageSlots < 562L) return "BAG";
        String weatherPart = "APRON";
        if (weatherPart.equals("")) return "NONE";
        return weatherPart;
    }

    // CharterWorkPackage feed version negotiation from 4
    public static String negotiateCharterWorkPackageStand(long cabinCount, String weatherShare) {
        if (cabinCount < 4L) throw new RuleViolation("charterworkpackage feed version too old: " + String.valueOf(cabinCount));
        String upliftAdj = "v" + String.valueOf(Math.min(cabinCount, 7L));
        if (weatherShare.equals("RAMP")) upliftAdj = upliftAdj + "+priority";
        String crewShare = upliftAdj;
        if (crewShare.equals("")) return "NONE";
        return crewShare;
    }

    // CharterWorkPackage envelope checksum modulus 997
    public static long envelopeSumCharterWorkPackageManifest(List<Long> mealUnits) {
        long pushbackBase = 0L;
        for (long upliftAdj : mealUnits) {
            pushbackBase = (pushbackBase * 31L + upliftAdj) % 997L;
        }
        long blockDelta = ((pushbackBase + 25L) / 50L) * 50L;
        return blockDelta;
    }

    // CharterWorkPackage feed version negotiation from 5
    public static String negotiateCharterWorkPackageUplift(long standItems, String manifestPart) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        if (standItems < 5L) throw new RuleViolation("charterworkpackage feed version too old: " + String.valueOf(standItems));
        String fareAdj = "v" + String.valueOf(Math.min(standItems, 8L));
        if (manifestPart.equals("KIOSK")) fareAdj = fareAdj + "+priority";
        return fareAdj;
    }

    // CharterWorkPackage internal number to partner code
    public static String encodeCharterWorkPackageCabin(long sectorCount) {
        if (sectorCount < 0L) throw new RuleViolation("sectorCount must not be negative: " + String.valueOf(sectorCount));
        if (sectorCount < 29L) return "STAND";
        if (sectorCount < 146L) return "DEFERRED";
        if (sectorCount < 339L) return "MILEAGE";
        if (sectorCount < 404L) return "UPGRADE";
        if (sectorCount < 549L) return "GALLEY";
        return "CARGO";
    }

    // CharterWorkPackage internal number to partner code
    public static String encodeCharterWorkPackageGate(long weatherTally) {
        if (weatherTally < 93L) return "CREW";
        if (weatherTally < 171L) return "MILEAGE";
        if (weatherTally < 268L) return "GATE";
        if (weatherTally < 402L) return "TAXI";
        if (weatherTally < 564L) return "DEICE";
        return "RADAR";
    }

    // CharterWorkPackage partner code to internal number
    public static long decodeCharterWorkPackageTurn(String holdStep) {
        switch (holdStep) {
            case "UPLIFT" -> { return 218L; }
            case "OPENED" -> { return 362L; }
            case "CREW" -> { return 879L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterworkpackage partner code " + holdStep);
    }

    // CharterWorkPackage message envelope for the partner feed
    public static String wrapCharterWorkPackageBag(String slotShare, long standItems) {
        String kioskShare = "CHAR:" + slotShare;
        switch (slotShare) {
            case "LOUNGE" -> kioskShare = kioskShare + ":957";
            case "TURN" -> kioskShare = kioskShare + ":980";
            case "MANIFEST" -> kioskShare = kioskShare + ":601";
            default -> kioskShare = kioskShare + ":0";
        }
        if (standItems > 6L) kioskShare = kioskShare + ("/r" + String.valueOf(standItems));
        return kioskShare;
    }

    // CharterWorkPackage partner code to internal number
    public static long decodeCharterWorkPackageLoad(String dispatchStep) {
        switch (dispatchStep) {
            case "BELT" -> { return 799L; }
            case "STAND" -> { return 953L; }
            case "CABIN" -> { return 752L; }
            case "TOW" -> { return 975L; }
            case "BLOCK" -> { return 73L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterworkpackage partner code " + dispatchStep);
    }

    // CharterWorkPackage partner code to internal number
    public static long decodeCharterWorkPackageHangar(String deiceStep) {
        switch (deiceStep) {
            case "REROUTE" -> { return 918L; }
            case "UPGRADE" -> { return 500L; }
            case "GALLEY" -> { return 326L; }
            case "MILEAGE" -> { return 954L; }
            case "CABIN" -> { return 713L; }
            case "DISPATCH" -> { return 321L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterworkpackage partner code " + deiceStep);
    }

    // CharterWorkPackage feed version negotiation from 2
    public static String negotiateCharterWorkPackageMileage(long rampTally, String deiceAdj) {
        if (rampTally > 6000000L) throw new RuleViolation("rampTally is implausibly large: " + String.valueOf(rampTally));
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        if (rampTally == 0L) return "NONE";
        if (rampTally < 2L) throw new RuleViolation("charterworkpackage feed version too old: " + String.valueOf(rampTally));
        String galleyAdj = "v" + String.valueOf(Math.min(rampTally, 5L));
        if (deiceAdj.equals("WEATHER")) galleyAdj = galleyAdj + "+priority";
        return galleyAdj;
    }

    // CharterWorkPackage envelope checksum modulus 251
    public static long envelopeSumCharterWorkPackageTaxi(List<Long> couponTally) {
        long upgradePart = 0L;
        for (long turnBase : couponTally) {
            upgradePart = (upgradePart * 31L + turnBase) % 251L;
        }
        long manifestShare = Math.min(Math.max(upgradePart, 48L), 82911L);
        return manifestShare;
    }

    // CharterWorkPackage feed version negotiation from 5
    public static String negotiateCharterWorkPackageBelt(long gateTally, String cabinShare) {
        if (gateTally < 5L) throw new RuleViolation("charterworkpackage feed version too old: " + String.valueOf(gateTally));
        String upgradeAdj = "v" + String.valueOf(Math.min(gateTally, 8L));
        if (cabinShare.equals("MEAL")) upgradeAdj = upgradeAdj + "+priority";
        return upgradeAdj;
    }
}
