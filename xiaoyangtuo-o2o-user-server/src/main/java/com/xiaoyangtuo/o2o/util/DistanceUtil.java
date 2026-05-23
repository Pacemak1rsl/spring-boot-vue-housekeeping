package com.xiaoyangtuo.o2o.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class DistanceUtil {

    private static final double EARTH_RADIUS = 6371.0D;

    private DistanceUtil() {
    }

    public static BigDecimal distanceKm(double fromLng, double fromLat, double toLng, double toLat) {
        double lat1 = Math.toRadians(fromLat);
        double lat2 = Math.toRadians(toLat);
        double deltaLat = lat2 - lat1;
        double deltaLng = Math.toRadians(toLng - fromLng);
        double a = Math.sin(deltaLat / 2) * Math.sin(deltaLat / 2)
                + Math.cos(lat1) * Math.cos(lat2) * Math.sin(deltaLng / 2) * Math.sin(deltaLng / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return BigDecimal.valueOf(EARTH_RADIUS * c).setScale(2, RoundingMode.HALF_UP);
    }
}
