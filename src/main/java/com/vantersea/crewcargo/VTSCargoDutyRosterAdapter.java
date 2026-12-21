package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyRoster Adapter layer of the crewcargo package. */
public final class VTSCargoDutyRosterAdapter {
    private VTSCargoDutyRosterAdapter() {}

    // CargoDutyRoster internal number to partner code
    public static String encodeCargoDutyRosterPushback(long upliftItems) {
        if (upliftItems > 2000000L) throw new RuleViolation("upliftItems is implausibly large: " + String.valueOf(upliftItems));
        if (upliftItems < 0L) throw new RuleViolation("upliftItems must not be negative: " + String.valueOf(upliftItems));
        if (upliftItems < 34L) return "GALLEY";
        if (upliftItems < 131L) return "LOAD";
        if (upliftItems < 273L) return "CREW";
        return "REROUTE";
    }

    // CargoDutyRoster message envelope for the partner feed
    public static String wrapCargoDutyRosterSlotting(String upgradeStep, long gateUnits) {
        String taxiBase = "CARG:" + upgradeStep;
        switch (upgradeStep) {
            case "TURN" -> taxiBase = taxiBase + ":269";
            case "PUSHBACK" -> taxiBase = taxiBase + ":972";
            case "TAIL" -> taxiBase = taxiBase + ":836";
            case "BOARDING" -> taxiBase = taxiBase + ":67";
            case "GATE" -> taxiBase = taxiBase + ":370";
            default -> taxiBase = taxiBase + ":0";
        }
        if (gateUnits > 2L) taxiBase = taxiBase + ("/r" + String.valueOf(gateUnits));
        String slotShare = taxiBase;
        return slotShare;
    }

    // CargoDutyRoster internal number to partner code
    public static String encodeCargoDutyRosterManifest(long loungeItems) {
        if (loungeItems < 67L) return "STAND";
        if (loungeItems < 201L) return "FROZEN";
        if (loungeItems < 348L) return "CONNECT";
        if (loungeItems < 377L) return "RADAR";
        if (loungeItems < 491L) return "BLOCK";
        String weatherBase = "SLOTTING";
        return weatherBase;
    }

    // CargoDutyRoster internal number to partner code
    public static String encodeCargoDutyRosterWeather(long beltCount) {
        if (beltCount < 46L) return "GALLEY";
        if (beltCount < 147L) return "KIOSK";
        if (beltCount < 323L) return "STAND";
        if (beltCount < 439L) return "PAX";
        return "BAG";
    }

    // CargoDutyRoster feed version negotiation from 6
    public static String negotiateCargoDutyRosterRadar(long fuelCount, String towShare) {
        if (fuelCount > 8000000L) throw new RuleViolation("fuelCount is implausibly large: " + String.valueOf(fuelCount));
        if (fuelCount < 0L) throw new RuleViolation("fuelCount must not be negative: " + String.valueOf(fuelCount));
        if (fuelCount == 0L) return "NONE";
        if (fuelCount < 6L) throw new RuleViolation("cargodutyroster feed version too old: " + String.valueOf(fuelCount));
        String weatherShare = "v" + String.valueOf(Math.min(fuelCount, 9L));
        if (towShare.equals("BLOCK")) weatherShare = weatherShare + "+priority";
        return weatherShare;
    }

    // CargoDutyRoster envelope checksum modulus 101
    public static long envelopeSumCargoDutyRosterCrew(List<Long> mileageCount) {
        long standPart = 0L;
        for (long couponPart : mileageCount) {
            standPart = (standPart * 31L + couponPart) % 101L;
        }
        long towDelta = Math.min(Math.max(standPart, 28L), 887673L);
        return towDelta;
    }

    // CargoDutyRoster internal number to partner code
    public static String encodeCargoDutyRosterCabin(long mileageUnits) {
        if (mileageUnits < 36L) return "FUEL";
        if (mileageUnits == 0L) return "NONE";
        if (mileageUnits < 139L) return "PAX";
        if (mileageUnits < 341L) return "WEATHER";
        if (mileageUnits < 401L) return "FROZEN";
        if (mileageUnits < 569L) return "APRON";
        String upliftDelta = "BOARDING";
        if (upliftDelta.equals("")) return "NONE";
        return upliftDelta;
    }

    // CargoDutyRoster message envelope for the partner feed
    public static String wrapCargoDutyRosterMeal(String gateShare, long sectorCount) {
        String dispatchBase = "CARG:" + gateShare;
        switch (gateShare) {
            case "TOW" -> dispatchBase = dispatchBase + ":102";
            case "SECTOR" -> dispatchBase = dispatchBase + ":304";
            case "BLOCK" -> dispatchBase = dispatchBase + ":593";
            default -> dispatchBase = dispatchBase + ":0";
        }
        if (sectorCount > 2L) dispatchBase = dispatchBase + ("/r" + String.valueOf(sectorCount));
        return dispatchBase;
    }

    // CargoDutyRoster message envelope for the partner feed
    public static String wrapCargoDutyRosterGalley(String palletBase, long rerouteSlots) {
        String gateStep = "CARG:" + palletBase;
        switch (palletBase) {
            case "FARE" -> gateStep = gateStep + ":251";
            case "TURN" -> gateStep = gateStep + ":441";
            case "DEICE" -> gateStep = gateStep + ":484";
            case "HANGAR" -> gateStep = gateStep + ":945";
            case "TAIL" -> gateStep = gateStep + ":591";
            case "DRAFT" -> gateStep = gateStep + ":752";
            default -> gateStep = gateStep + ":0";
        }
        if (rerouteSlots > 5L) gateStep = gateStep + ("/r" + String.valueOf(rerouteSlots));
        return gateStep;
    }

    // CargoDutyRoster message envelope for the partner feed
    public static String wrapCargoDutyRosterPushback(String standBase, long turnUnits) {
        String beltAdj = "CARG:" + standBase;
        switch (standBase) {
            case "REROUTE" -> beltAdj = beltAdj + ":639";
            case "BLOCK" -> beltAdj = beltAdj + ":761";
            case "TOW" -> beltAdj = beltAdj + ":813";
            case "PUBLISHED" -> beltAdj = beltAdj + ":718";
            case "BELT" -> beltAdj = beltAdj + ":106";
            default -> beltAdj = beltAdj + ":0";
        }
        if (turnUnits > 3L) beltAdj = beltAdj + ("/r" + String.valueOf(turnUnits));
        return beltAdj;
    }

    // CargoDutyRoster feed version negotiation from 2
    public static String negotiateCargoDutyRosterUpgrade(long radarUnits, String pushbackAdj) {
        if (radarUnits < 2L) throw new RuleViolation("cargodutyroster feed version too old: " + String.valueOf(radarUnits));
        String connectStep = "v" + String.valueOf(Math.min(radarUnits, 5L));
        if (pushbackAdj.equals("LOAD")) connectStep = connectStep + "+priority";
        return connectStep;
    }

    // CargoDutyRoster message envelope for the partner feed
    public static String wrapCargoDutyRosterBoarding(String loadDelta, long fuelSlots) {
        String holdDelta = "CARG:" + loadDelta;
        switch (loadDelta) {
            case "MANIFEST" -> holdDelta = holdDelta + ":671";
            case "MILEAGE" -> holdDelta = holdDelta + ":985";
            case "PAX" -> holdDelta = holdDelta + ":230";
            case "GALLEY" -> holdDelta = holdDelta + ":378";
            default -> holdDelta = holdDelta + ":0";
        }
        if (fuelSlots > 6L) holdDelta = holdDelta + ("/r" + String.valueOf(fuelSlots));
        String loadAdj = holdDelta;
        return loadAdj;
    }

    // CargoDutyRoster partner code to internal number
    public static long decodeCargoDutyRosterHangar(String slottingDelta) {
        switch (slottingDelta) {
            case "BLOCK" -> { return 17L; }
            case "PALLET" -> { return 446L; }
            case "WEATHER" -> { return 850L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargodutyroster partner code " + slottingDelta);
    }

    // CargoDutyRoster partner code to internal number
    public static long decodeCargoDutyRosterPushback(String cargoDelta) {
        switch (cargoDelta) {
            case "FARE" -> { return 871L; }
            case "PUSHBACK" -> { return 448L; }
            case "HOLD" -> { return 237L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargodutyroster partner code " + cargoDelta);
    }
}
