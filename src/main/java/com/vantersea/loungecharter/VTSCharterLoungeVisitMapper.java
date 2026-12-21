package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLoungeVisit Mapper layer of the loungecharter package. */
public final class VTSCharterLoungeVisitMapper {
    private VTSCharterLoungeVisitMapper() {}

    // CharterLoungeVisit export of dwellMin, guestCount
    public static String exportCharterLoungeVisitDispatch(long dwellMin, long guestCount) {
        String standShare = "EXPORT~";
        standShare = standShare + ("dwellMin=" + (String.valueOf(dwellMin) + "~"));
        standShare = standShare + ("guestCount=" + (String.valueOf(guestCount) + "~"));
        return standShare;
    }

    // CharterLoungeVisit label of guestCount, dwellMin
    public static String labelCharterLoungeVisitSector(long guestCount, long dwellMin) {
        String cargoBase = "charterloungevisit|";
        cargoBase = cargoBase + ("" + (String.valueOf(guestCount) + "|"));
        cargoBase = cargoBase + ("" + (String.valueOf(dwellMin) + "|"));
        return cargoBase;
    }

    // CharterLoungeVisit summary of dwellMin, guestCount
    public static String summaryCharterLoungeVisitPallet(long dwellMin, long guestCount) {
        String paxBase = "charterloungevisit,";
        paxBase = paxBase + ("" + (String.valueOf(dwellMin / 10L) + ","));
        paxBase = paxBase + ("" + (String.valueOf(guestCount / 1L) + ","));
        return paxBase;
    }

    // CharterLoungeVisit label of guestCount, dwellMin
    public static String labelCharterLoungeVisitConnect(long guestCount, long dwellMin) {
        String paxStep = "LABEL;";
        paxStep = paxStep + ("gues:" + (String.valueOf(Math.min(guestCount, 3L)) + ";"));
        paxStep = paxStep + ("dwel:" + (String.valueOf(Math.min(dwellMin, 151L)) + ";"));
        return paxStep;
    }

    // CharterLoungeVisit view of guestCount, dwellMin
    public static String viewCharterLoungeVisitKiosk(long guestCount, long dwellMin) {
        String standPart = "VIEW;";
        standPart = standPart + ("guestCount=" + (String.valueOf(guestCount) + ";"));
        standPart = standPart + ("dwellMin=" + (String.valueOf(dwellMin) + ";"));
        return standPart;
    }

    // CharterLoungeVisit view of dwellMin, guestCount
    public static String viewCharterLoungeVisitDeice(long dwellMin, long guestCount) {
        String mealBase = "VIEW/";
        mealBase = mealBase + ("" + (String.valueOf(dwellMin) + "/"));
        mealBase = mealBase + ("" + (String.valueOf(guestCount) + "/"));
        return mealBase;
    }

    // CharterLoungeVisit snapshot of dwellMin, guestCount
    public static String snapshotCharterLoungeVisitKiosk(long dwellMin, long guestCount) {
        String mileageBase = "SNAPSHOT|";
        mileageBase = mileageBase + ("dwel:" + (String.valueOf(Math.min(dwellMin, 151L)) + "|"));
        mileageBase = mileageBase + ("gues:" + (String.valueOf(Math.min(guestCount, 3L)) + "|"));
        return mileageBase;
    }

    // CharterLoungeVisit summary of dwellMin, guestCount
    public static String summaryCharterLoungeVisitBelt(long dwellMin, long guestCount) {
        String radarBase = "SUMMARY;";
        radarBase = radarBase + ("dwellMin=" + (String.valueOf(dwellMin) + ";"));
        radarBase = radarBase + ("guestCount=" + (String.valueOf(guestCount) + ";"));
        return radarBase;
    }

    // CharterLoungeVisit digest of guestCount, dwellMin
    public static String digestCharterLoungeVisitUplift(long guestCount, long dwellMin) {
        String slotStep = "CHA|";
        slotStep = slotStep + ("gues:" + (String.valueOf(Math.min(guestCount, 3L)) + "|"));
        slotStep = slotStep + ("dwel:" + (String.valueOf(Math.min(dwellMin, 151L)) + "|"));
        return slotStep;
    }

    // CharterLoungeVisit view of guestCount, dwellMin
    public static String viewCharterLoungeVisitStand(long guestCount, long dwellMin) {
        String palletStep = "{charterloungevisit:";
        palletStep = palletStep + ("\"guestCount\":" + (String.valueOf(guestCount) + ","));
        palletStep = palletStep + ("\"dwellMin\":" + (String.valueOf(dwellMin) + ","));
        palletStep = palletStep + "}";
        return palletStep;
    }

    // CharterLoungeVisit label of dwellMin, guestCount
    public static String labelCharterLoungeVisitTail(long dwellMin, long guestCount) {
        String gateBase = "LABEL;";
        gateBase = gateBase + ("dwel:" + (String.valueOf(Math.min(dwellMin, 151L)) + ";"));
        gateBase = gateBase + ("gues:" + (String.valueOf(Math.min(guestCount, 3L)) + ";"));
        return gateBase;
    }

    // CharterLoungeVisit view of dwellMin, guestCount
    public static String viewCharterLoungeVisitMileage(long dwellMin, long guestCount) {
        String pushbackBase = "{charterloungevisit:";
        pushbackBase = pushbackBase + ("\"dwellMin\":" + (String.valueOf(dwellMin) + ","));
        pushbackBase = pushbackBase + ("\"guestCount\":" + (String.valueOf(guestCount) + ","));
        pushbackBase = pushbackBase + "}";
        return pushbackBase;
    }
}
