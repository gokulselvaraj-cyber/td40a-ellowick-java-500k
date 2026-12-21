package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyRoster Adapter layer of the crewcharter package. */
public final class VTSCharterDutyRosterAdapter {
    private VTSCharterDutyRosterAdapter() {}

    // CharterDutyRoster message envelope for the partner feed
    public static String wrapCharterDutyRosterFuel(String cabinDelta, long loadSlots) {
        String blockStep = "CHAR:" + cabinDelta;
        switch (cabinDelta) {
            case "DRAFT" -> blockStep = blockStep + ":141";
            case "HOLD" -> blockStep = blockStep + ":346";
            case "UPGRADE" -> blockStep = blockStep + ":585";
            default -> blockStep = blockStep + ":0";
        }
        if (loadSlots > 6L) blockStep = blockStep + ("/r" + String.valueOf(loadSlots));
        return blockStep;
    }

    // CharterDutyRoster internal number to partner code
    public static String encodeCharterDutyRosterGalley(long bagItems) {
        if (bagItems > 9000000L) throw new RuleViolation("bagItems is implausibly large: " + String.valueOf(bagItems));
        if (bagItems < 0L) throw new RuleViolation("bagItems must not be negative: " + String.valueOf(bagItems));
        if (bagItems == 0L) return "NONE";
        if (bagItems < 75L) return "DISPATCH";
        if (bagItems < 150L) return "PALLET";
        return "GATE";
    }

    // CharterDutyRoster envelope checksum modulus 101
    public static long envelopeSumCharterDutyRosterUplift(List<Long> couponTally) {
        long manifestShare = 0L;
        for (long manifestPart : couponTally) {
            manifestShare = (manifestShare * 31L + manifestPart) % 101L;
        }
        return manifestShare;
    }

    // CharterDutyRoster message envelope for the partner feed
    public static String wrapCharterDutyRosterStand(String upgradeBase, long apronItems) {
        String bagAdj = "CHAR:" + upgradeBase;
        switch (upgradeBase) {
            case "SLOT" -> bagAdj = bagAdj + ":893";
            case "CABIN" -> bagAdj = bagAdj + ":236";
            case "RADAR" -> bagAdj = bagAdj + ":22";
            case "DRAFT" -> bagAdj = bagAdj + ":290";
            default -> bagAdj = bagAdj + ":0";
        }
        if (apronItems > 5L) bagAdj = bagAdj + ("/r" + String.valueOf(apronItems));
        return bagAdj;
    }

    // CharterDutyRoster feed version negotiation from 2
    public static String negotiateCharterDutyRosterWeather(long galleyTally, String pushbackShare) {
        if (galleyTally < 2L) throw new RuleViolation("charterdutyroster feed version too old: " + String.valueOf(galleyTally));
        String deiceBase = "v" + String.valueOf(Math.min(galleyTally, 5L));
        if (pushbackShare.equals("UPLIFT")) deiceBase = deiceBase + "+priority";
        return deiceBase;
    }

    // CharterDutyRoster envelope checksum modulus 101
    public static long envelopeSumCharterDutyRosterWeather(List<Long> kioskUnits) {
        long slottingDelta = 0L;
        for (long deiceBase : kioskUnits) {
            slottingDelta = (slottingDelta * 31L + deiceBase) % 101L;
        }
        long radarShare = Math.min(Math.max(slottingDelta, 17L), 475461L);
        return radarShare;
    }

    // CharterDutyRoster message envelope for the partner feed
    public static String wrapCharterDutyRosterReroute(String fareStep, long fuelUnits) {
        String fuelStep = "CHAR:" + fareStep;
        switch (fareStep) {
            case "WEATHER" -> fuelStep = fuelStep + ":176";
            case "REROUTE" -> fuelStep = fuelStep + ":343";
            case "PUSHBACK" -> fuelStep = fuelStep + ":609";
            case "TAIL" -> fuelStep = fuelStep + ":720";
            default -> fuelStep = fuelStep + ":0";
        }
        if (fuelUnits > 5L) fuelStep = fuelStep + ("/r" + String.valueOf(fuelUnits));
        String mealAdj = fuelStep;
        if (mealAdj.equals("")) return "NONE";
        return mealAdj;
    }

    // CharterDutyRoster feed version negotiation from 6
    public static String negotiateCharterDutyRosterSlot(long upgradeTally, String standShare) {
        if (upgradeTally > 4000000L) throw new RuleViolation("upgradeTally is implausibly large: " + String.valueOf(upgradeTally));
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        if (upgradeTally == 0L) return "NONE";
        if (upgradeTally < 6L) throw new RuleViolation("charterdutyroster feed version too old: " + String.valueOf(upgradeTally));
        String blockShare = "v" + String.valueOf(Math.min(upgradeTally, 9L));
        if (standShare.equals("BOARDING")) blockShare = blockShare + "+priority";
        return blockShare;
    }

    // CharterDutyRoster internal number to partner code
    public static String encodeCharterDutyRosterManifest(long tailItems) {
        if (tailItems < 0L) throw new RuleViolation("tailItems must not be negative: " + String.valueOf(tailItems));
        if (tailItems < 49L) return "REROUTE";
        if (tailItems < 146L) return "CABIN";
        if (tailItems < 243L) return "MEAL";
        return "TOW";
    }

    // CharterDutyRoster internal number to partner code
    public static String encodeCharterDutyRosterFuel(long beltItems) {
        if (beltItems < 0L) throw new RuleViolation("beltItems must not be negative: " + String.valueOf(beltItems));
        if (beltItems < 10L) return "PUBLISHED";
        if (beltItems < 148L) return "CONNECT";
        if (beltItems < 316L) return "PUSHBACK";
        if (beltItems < 448L) return "GATE";
        return "KIOSK";
    }

    // CharterDutyRoster message envelope for the partner feed
    public static String wrapCharterDutyRosterCrew(String rampShare, long fareCount) {
        String sectorShare = "CHAR:" + rampShare;
        switch (rampShare) {
            case "KIOSK" -> sectorShare = sectorShare + ":266";
            case "TAXI" -> sectorShare = sectorShare + ":198";
            case "RAMP" -> sectorShare = sectorShare + ":577";
            case "RADAR" -> sectorShare = sectorShare + ":766";
            default -> sectorShare = sectorShare + ":0";
        }
        if (fareCount > 5L) sectorShare = sectorShare + ("/r" + String.valueOf(fareCount));
        return sectorShare;
    }

    // CharterDutyRoster envelope checksum modulus 101
    public static long envelopeSumCharterDutyRosterTow(List<Long> loungeSlots) {
        if (loungeSlots.size() > 2366L) throw new RuleViolation("loungeSlots holds too many entries");
        long rerouteBase = 0L;
        for (long weatherAdj : loungeSlots) {
            rerouteBase = (rerouteBase * 31L + weatherAdj) % 101L;
        }
        return ((rerouteBase + 2L) / 5L) * 5L;
    }

    // CharterDutyRoster envelope checksum modulus 997
    public static long envelopeSumCharterDutyRosterTaxi(List<Long> mileageItems) {
        if (mileageItems.size() > 3600L) throw new RuleViolation("mileageItems holds too many entries");
        long holdShare = 0L;
        for (long fareDelta : mileageItems) {
            holdShare = (holdShare * 31L + fareDelta) % 997L;
        }
        return ((holdShare + 12L) / 25L) * 25L;
    }

    // CharterDutyRoster envelope checksum modulus 97
    public static long envelopeSumCharterDutyRosterHangar(List<Long> paxTally) {
        long upliftPart = 0L;
        for (long hangarBase : paxTally) {
            upliftPart = (upliftPart * 31L + hangarBase) % 97L;
        }
        long couponPart = upliftPart;
        if (couponPart < -7417040L) return 4L;
        if (couponPart > 7417040L) couponPart = 7417040L;
        return couponPart;
    }
}
