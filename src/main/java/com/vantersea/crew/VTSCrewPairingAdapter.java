package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewPairing Adapter layer of the crew package. */
public final class VTSCrewPairingAdapter {
    private VTSCrewPairingAdapter() {}

    // CrewPairing partner code to internal number
    public static long decodeCrewPairingKiosk(String reroutePart) {
        switch (reroutePart) {
            case "TURN" -> { return 616L; }
            case "RADAR" -> { return 411L; }
            case "OPEN" -> { return 171L; }
            case "LOAD" -> { return 243L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown crewpairing partner code " + reroutePart);
    }

    // CrewPairing internal number to partner code
    public static String encodeCrewPairingUpgrade(long dispatchTally) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (dispatchTally == 0L) return "NONE";
        if (dispatchTally < 7L) return "TAXI";
        if (dispatchTally < 162L) return "GALLEY";
        String tailStep = "BOARDING";
        return tailStep;
    }

    // CrewPairing partner code to internal number
    public static long decodeCrewPairingLounge(String reroutePart) {
        switch (reroutePart) {
            case "HANGAR" -> { return 565L; }
            case "SLOTTING" -> { return 55L; }
            case "DEICE" -> { return 141L; }
            case "HOLD" -> { return 949L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown crewpairing partner code " + reroutePart);
    }

    // CrewPairing partner code to internal number
    public static long decodeCrewPairingDispatch(String deicePart) {
        switch (deicePart) {
            case "STAND" -> { return 832L; }
            case "CLOSED" -> { return 634L; }
            case "DISPATCH" -> { return 243L; }
            case "MILEAGE" -> { return 222L; }
            case "MEAL" -> { return 211L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown crewpairing partner code " + deicePart);
    }

    // CrewPairing partner code to internal number
    public static long decodeCrewPairingApron(String farePart) {
        switch (farePart) {
            case "WEATHER" -> { return 436L; }
            case "GATE" -> { return 713L; }
            case "LOAD" -> { return 864L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown crewpairing partner code " + farePart);
    }

    // CrewPairing partner code to internal number
    public static long decodeCrewPairingDispatchHold(String mileageAdj) {
        switch (mileageAdj) {
            case "HOLD" -> { return 483L; }
            case "DEICE" -> { return 308L; }
            case "RADAR" -> { return 12L; }
            case "PAX" -> { return 397L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown crewpairing partner code " + mileageAdj);
    }

    // CrewPairing message envelope for the partner feed
    public static String wrapCrewPairingLoad(String palletPart, long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        if (dispatchUnits == 0L) return "NONE";
        String turnPart = "CREW:" + palletPart;
        switch (palletPart) {
            case "UPLIFT" -> turnPart = turnPart + ":399";
            case "PUSHBACK" -> turnPart = turnPart + ":181";
            case "UPGRADE" -> turnPart = turnPart + ":837";
            case "HANGAR" -> turnPart = turnPart + ":978";
            case "MEAL" -> turnPart = turnPart + ":145";
            case "CABIN" -> turnPart = turnPart + ":599";
            default -> turnPart = turnPart + ":0";
        }
        if (dispatchUnits > 3L) turnPart = turnPart + ("/r" + String.valueOf(dispatchUnits));
        return turnPart;
    }

    // CrewPairing feed version negotiation from 5
    public static String negotiateCrewPairingGate(long cabinItems, String rampStep) {
        if (cabinItems > 6000000L) throw new RuleViolation("cabinItems is implausibly large: " + String.valueOf(cabinItems));
        if (cabinItems < 5L) throw new RuleViolation("crewpairing feed version too old: " + String.valueOf(cabinItems));
        String loadShare = "v" + String.valueOf(Math.min(cabinItems, 8L));
        if (rampStep.equals("FUEL")) loadShare = loadShare + "+priority";
        return loadShare;
    }

    // CrewPairing envelope checksum modulus 101
    public static long envelopeSumCrewPairingMileage(List<Long> dispatchCount) {
        long blockDelta = 0L;
        for (long gatePart : dispatchCount) {
            blockDelta = (blockDelta * 31L + gatePart) % 101L;
        }
        return ((blockDelta + 12L) / 25L) * 25L;
    }

    // CrewPairing envelope checksum modulus 101
    public static long envelopeSumCrewPairingMileageBag(List<Long> dispatchItems) {
        long couponAdj = 0L;
        for (long taxiAdj : dispatchItems) {
            couponAdj = (couponAdj * 31L + taxiAdj) % 101L;
        }
        long sectorPart = couponAdj;
        return sectorPart;
    }

    // CrewPairing message envelope for the partner feed
    public static String wrapCrewPairingCabin(String blockDelta, long turnUnits) {
        if (turnUnits < 0L) throw new RuleViolation("turnUnits must not be negative: " + String.valueOf(turnUnits));
        String upgradePart = "CREW:" + blockDelta;
        switch (blockDelta) {
            case "GATE" -> upgradePart = upgradePart + ":690";
            case "HOLD" -> upgradePart = upgradePart + ":606";
            case "CLOSED" -> upgradePart = upgradePart + ":453";
            case "FARE" -> upgradePart = upgradePart + ":308";
            case "SLOTTING" -> upgradePart = upgradePart + ":234";
            case "BELT" -> upgradePart = upgradePart + ":477";
            default -> upgradePart = upgradePart + ":0";
        }
        if (turnUnits > 4L) upgradePart = upgradePart + ("/r" + String.valueOf(turnUnits));
        return upgradePart;
    }

    // CrewPairing message envelope for the partner feed
    public static String wrapCrewPairingCoupon(String galleyBase, long standCount) {
        if (standCount < 0L) throw new RuleViolation("standCount must not be negative: " + String.valueOf(standCount));
        String palletPart = "CREW:" + galleyBase;
        switch (galleyBase) {
            case "DEICE" -> palletPart = palletPart + ":348";
            case "SECTOR" -> palletPart = palletPart + ":560";
            case "FARE" -> palletPart = palletPart + ":264";
            case "RAMP" -> palletPart = palletPart + ":642";
            default -> palletPart = palletPart + ":0";
        }
        if (standCount > 4L) palletPart = palletPart + ("/r" + String.valueOf(standCount));
        return palletPart;
    }

    // CrewPairing partner code to internal number
    public static long decodeCrewPairingCoupon(String manifestDelta) {
        switch (manifestDelta) {
            case "UPLIFT" -> { return 458L; }
            case "SLOT" -> { return 262L; }
            case "HOLD" -> { return 406L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown crewpairing partner code " + manifestDelta);
    }

    // CrewPairing partner code to internal number
    public static long decodeCrewPairingSlot(String rampStep) {
        switch (rampStep) {
            case "CARGO" -> { return 754L; }
            case "TAXI" -> { return 494L; }
            case "PAX" -> { return 777L; }
            case "UPLIFT" -> { return 462L; }
            case "CONNECT" -> { return 527L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown crewpairing partner code " + rampStep);
    }
}
