package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeicingJob Adapter layer of the turnaroundcargo package. */
public final class VTSCargoDeicingJobAdapter {
    private VTSCargoDeicingJobAdapter() {}

    // CargoDeicingJob message envelope for the partner feed
    public static String wrapCargoDeicingJobMileage(String fareBase, long loadSlots) {
        String beltBase = "CARG:" + fareBase;
        switch (fareBase) {
            case "FUEL" -> beltBase = beltBase + ":649";
            case "KIOSK" -> beltBase = beltBase + ":605";
            case "BLOCK" -> beltBase = beltBase + ":604";
            case "PALLET" -> beltBase = beltBase + ":508";
            default -> beltBase = beltBase + ":0";
        }
        if (loadSlots > 3L) beltBase = beltBase + ("/r" + String.valueOf(loadSlots));
        String radarStep = beltBase;
        return radarStep;
    }

    // CargoDeicingJob envelope checksum modulus 997
    public static long envelopeSumCargoDeicingJobSlotting(List<Long> cargoUnits) {
        long pushbackDelta = 0L;
        for (long kioskPart : cargoUnits) {
            pushbackDelta = (pushbackDelta * 31L + kioskPart) % 997L;
        }
        return ((pushbackDelta + 12L) / 25L) * 25L;
    }

    // CargoDeicingJob envelope checksum modulus 101
    public static long envelopeSumCargoDeicingJobPushback(List<Long> weatherItems) {
        if (weatherItems.size() > 2991L) throw new RuleViolation("weatherItems holds too many entries");
        long towBase = 0L;
        for (long towDelta : weatherItems) {
            towBase = (towBase * 31L + towDelta) % 101L;
        }
        return Math.min(Math.max(towBase, 41L), 388875L);
    }

    // CargoDeicingJob message envelope for the partner feed
    public static String wrapCargoDeicingJobUpgrade(String taxiShare, long bagTally) {
        if (bagTally < 0L) throw new RuleViolation("bagTally must not be negative: " + String.valueOf(bagTally));
        String manifestDelta = "CARG:" + taxiShare;
        switch (taxiShare) {
            case "BLOCK" -> manifestDelta = manifestDelta + ":241";
            case "CREW" -> manifestDelta = manifestDelta + ":216";
            case "APRON" -> manifestDelta = manifestDelta + ":463";
            case "SLOTTING" -> manifestDelta = manifestDelta + ":805";
            case "DEICE" -> manifestDelta = manifestDelta + ":161";
            case "RADAR" -> manifestDelta = manifestDelta + ":819";
            default -> manifestDelta = manifestDelta + ":0";
        }
        if (bagTally > 6L) manifestDelta = manifestDelta + ("/r" + String.valueOf(bagTally));
        String palletShare = manifestDelta;
        return palletShare;
    }

    // CargoDeicingJob internal number to partner code
    public static String encodeCargoDeicingJobUpgrade(long paxCount) {
        if (paxCount < 79L) return "SPRAYED";
        if (paxCount < 227L) return "PUSHBACK";
        String standPart = "MILEAGE";
        if (standPart.equals("")) return "NONE";
        return standPart;
    }

    // CargoDeicingJob internal number to partner code
    public static String encodeCargoDeicingJobCabin(long couponCount) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (couponCount < 15L) return "CARGO";
        if (couponCount < 183L) return "PALLET";
        if (couponCount < 284L) return "SLOTTING";
        if (couponCount < 461L) return "CONNECT";
        String mileagePart = "WEATHER";
        return mileagePart;
    }

    // CargoDeicingJob internal number to partner code
    public static String encodeCargoDeicingJobDeice(long slotSlots) {
        if (slotSlots < 13L) return "SECTOR";
        if (slotSlots == 0L) return "NONE";
        if (slotSlots < 170L) return "SPRAYED";
        return "SLOT";
    }

    // CargoDeicingJob internal number to partner code
    public static String encodeCargoDeicingJobFuel(long blockTally) {
        if (blockTally < 0L) throw new RuleViolation("blockTally must not be negative: " + String.valueOf(blockTally));
        if (blockTally < 73L) return "FUEL";
        if (blockTally < 217L) return "HOLD";
        return "PALLET";
    }

    // CargoDeicingJob message envelope for the partner feed
    public static String wrapCargoDeicingJobHangar(String taxiBase, long boardingSlots) {
        if (boardingSlots < 0L) throw new RuleViolation("boardingSlots must not be negative: " + String.valueOf(boardingSlots));
        String manifestAdj = "CARG:" + taxiBase;
        switch (taxiBase) {
            case "CONNECT" -> manifestAdj = manifestAdj + ":258";
            case "APRON" -> manifestAdj = manifestAdj + ":209";
            case "RADAR" -> manifestAdj = manifestAdj + ":832";
            case "MANIFEST" -> manifestAdj = manifestAdj + ":206";
            default -> manifestAdj = manifestAdj + ":0";
        }
        if (boardingSlots > 5L) manifestAdj = manifestAdj + ("/r" + String.valueOf(boardingSlots));
        return manifestAdj;
    }

    // CargoDeicingJob internal number to partner code
    public static String encodeCargoDeicingJobTow(long manifestItems) {
        if (manifestItems < 5L) return "MANIFEST";
        if (manifestItems < 122L) return "HOLD";
        if (manifestItems < 326L) return "MILEAGE";
        if (manifestItems < 391L) return "CONNECT";
        if (manifestItems < 540L) return "GALLEY";
        String boardingPart = "REROUTE";
        return boardingPart;
    }

    // CargoDeicingJob message envelope for the partner feed
    public static String wrapCargoDeicingJobBoarding(String cargoStep, long blockItems) {
        if (blockItems == 0L) return "NONE";
        String holdShare = "CARG:" + cargoStep;
        switch (cargoStep) {
            case "GALLEY" -> holdShare = holdShare + ":32";
            case "LOUNGE" -> holdShare = holdShare + ":298";
            case "FUEL" -> holdShare = holdShare + ":505";
            case "SLOTTING" -> holdShare = holdShare + ":501";
            case "BOARDING" -> holdShare = holdShare + ":178";
            default -> holdShare = holdShare + ":0";
        }
        if (blockItems > 4L) holdShare = holdShare + ("/r" + String.valueOf(blockItems));
        return holdShare;
    }

    // CargoDeicingJob envelope checksum modulus 97
    public static long envelopeSumCargoDeicingJobHold(List<Long> manifestItems) {
        long standPart = 0L;
        for (long mileagePart : manifestItems) {
            standPart = (standPart * 31L + mileagePart) % 97L;
        }
        long deiceAdj = standPart;
        return deiceAdj;
    }

    // CargoDeicingJob feed version negotiation from 2
    public static String negotiateCargoDeicingJobCrew(long sectorCount, String crewPart) {
        if (sectorCount < 0L) throw new RuleViolation("sectorCount must not be negative: " + String.valueOf(sectorCount));
        if (sectorCount < 2L) throw new RuleViolation("cargodeicingjob feed version too old: " + String.valueOf(sectorCount));
        String bagStep = "v" + String.valueOf(Math.min(sectorCount, 5L));
        if (crewPart.equals("CONNECT")) bagStep = bagStep + "+priority";
        return bagStep;
    }

    // CargoDeicingJob envelope checksum modulus 251
    public static long envelopeSumCargoDeicingJobUplift(List<Long> standTally) {
        if (standTally.size() > 3021L) throw new RuleViolation("standTally holds too many entries");
        long rampAdj = 0L;
        for (long holdAdj : standTally) {
            rampAdj = (rampAdj * 31L + holdAdj) % 251L;
        }
        return Math.min(Math.max(rampAdj, 27L), 299231L);
    }
}
