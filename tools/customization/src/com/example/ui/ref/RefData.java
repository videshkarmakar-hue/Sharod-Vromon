package com.example.ui.ref;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Read-only access to the app's existing pandal catalogue. Reflection keeps
 * this UI layer independent of the decompiled Compose classes while still
 * showing real data (names, zones, highlights, metro and food notes).
 */
public final class RefData {

    public static final class Pandal {
        public final String id;
        public final String name;
        public final String zone;
        public final String trail;
        public final String highlight;
        public final String metro;
        public final String toilet;
        public final String food;
        public final String mapQuery;
        public final boolean mustVisit;

        Pandal(String id, String name, String zone, String trail, String highlight,
               String metro, String toilet, String food, String mapQuery, boolean mustVisit) {
            this.id = id == null ? "" : id;
            this.name = name == null ? "Pandal" : name;
            this.zone = zone == null ? "" : zone;
            this.trail = trail == null ? "" : trail;
            this.highlight = highlight == null ? "" : highlight;
            this.metro = metro == null ? "" : metro;
            this.toilet = toilet == null ? "" : toilet;
            this.food = food == null ? "" : food;
            this.mapQuery = mapQuery == null || mapQuery.length() == 0
                    ? this.name + ", Kolkata" : mapQuery;
            this.mustVisit = mustVisit;
        }

        public String meta() {
            if (zone.length() == 0) return "Kolkata";
            return zone;
        }
    }

    public static final class Route {
        public final String title;
        public final String subtitle;
        public final String count;

        Route(String title, String subtitle, String count) {
            this.title = title;
            this.subtitle = subtitle;
            this.count = count;
        }
    }

    private static List<Pandal> all;
    private static List<Pandal> theme;
    private static List<Route> metro;
    private static List<Route> trains;
    private static int zoneCount;
    private static int mustVisitCount;
    private static boolean failed;

    private RefData() {}

    public static synchronized void ensure() {
        if (all != null || failed) return;
        try {
            load();
        } catch (Throwable error) {
            failed = true;
            all = new ArrayList<Pandal>();
            theme = new ArrayList<Pandal>();
            metro = new ArrayList<Route>();
            trains = new ArrayList<Route>();
        }
    }

    private static void load() throws Exception {
        Class<?> repoClass = Class.forName("com.example.data.PandalRepository");
        Object repo = repoClass.getField("INSTANCE").get(null);

        Class<?> itemClass = Class.forName("com.example.data.PandalItem");
        Method getId = itemClass.getMethod("getId");
        Method getName = itemClass.getMethod("getName");
        Method getZone = itemClass.getMethod("getZone");
        Method getTrail = itemClass.getMethod("getTrailType");
        Method getHighlight = itemClass.getMethod("getHighlight");
        Method getMetro = itemClass.getMethod("getMetroNear");
        Method getToilet = itemClass.getMethod("getNearbyToilet");
        Method getFood = itemClass.getMethod("getNearbyRestaurants");
        Method getMapQuery = itemClass.getMethod("getMapQuery");
        Method isMustVisit = itemClass.getMethod("isMustVisit");

        List<Pandal> loaded = new ArrayList<Pandal>();
        Map<String, Boolean> seen = new LinkedHashMap<String, Boolean>();
        Object raw = repoClass.getMethod("getAllPandals").invoke(repo);
        if (raw instanceof List) {
            for (Object item : (List<?>) raw) {
                Pandal p = convert(item, getId, getName, getZone, getTrail, getHighlight,
                        getMetro, getToilet, getFood, getMapQuery, isMustVisit);
                if (p != null && !seen.containsKey(p.id)) {
                    seen.put(p.id, Boolean.TRUE);
                    loaded.add(p);
                }
            }
        }
        all = loaded;

        List<Pandal> themeLoaded = new ArrayList<Pandal>();
        try {
            Class<?> themeClass = Class.forName("com.example.data.ThemePandalRepository");
            Object themeRepo = themeClass.getField("INSTANCE").get(null);
            Object themeRaw = themeClass.getMethod("getAsPandalItems").invoke(themeRepo);
            if (themeRaw instanceof List) {
                for (Object item : (List<?>) themeRaw) {
                    Pandal p = convert(item, getId, getName, getZone, getTrail, getHighlight,
                            getMetro, getToilet, getFood, getMapQuery, isMustVisit);
                    if (p != null && !seen.containsKey(p.id)) {
                        seen.put(p.id, Boolean.TRUE);
                        themeLoaded.add(p);
                    }
                }
            }
        } catch (Throwable ignored) {
            // Theme catalogue is optional.
        }
        theme = themeLoaded;

        int zones = 0;
        try {
            Object zoneRaw = repoClass.getMethod("getAllZones").invoke(repo);
            if (zoneRaw instanceof List) zones = ((List<?>) zoneRaw).size();
        } catch (Throwable ignored) {}
        zoneCount = zones;

        int must = 0;
        for (Pandal p : all) if (p.mustVisit) must++;
        for (Pandal p : theme) if (p.mustVisit) must++;
        mustVisitCount = must;

        metro = new ArrayList<Route>();
        try {
            Object parts = repoClass.getMethod("getMetroParts").invoke(repo);
            if (parts instanceof List) {
                for (Object part : (List<?>) parts) {
                    String title = string(part, "getTitle");
                    String subtitle = string(part, "getSubtitle");
                    String count = "";
                    try {
                        Object stations = part.getClass().getMethod("getStations").invoke(part);
                        if (stations instanceof List) count = ((List<?>) stations).size() + " stations";
                    } catch (Throwable ignored) {}
                    metro.add(new Route(title, subtitle, count));
                }
            }
        } catch (Throwable ignored) {}

        trains = new ArrayList<Route>();
        try {
            Object routes = repoClass.getMethod("getLocalTrainRoutes").invoke(repo);
            if (routes instanceof List) {
                for (Object route : (List<?>) routes) {
                    String title = string(route, "getRouteName");
                    String subtitle = string(route, "getRouteSubtitle");
                    String count = "";
                    try {
                        Object stations = route.getClass().getMethod("getStations").invoke(route);
                        if (stations instanceof List) count = ((List<?>) stations).size() + " halts";
                    } catch (Throwable ignored) {}
                    trains.add(new Route(title, subtitle, count));
                }
            }
        } catch (Throwable ignored) {}
    }

    private static Pandal convert(Object item, Method getId, Method getName, Method getZone,
                                  Method getTrail, Method getHighlight, Method getMetro,
                                  Method getToilet, Method getFood, Method getMapQuery,
                                  Method isMustVisit) {
        try {
            Object trail = getTrail.invoke(item);
            String trailName = trail == null ? "" : String.valueOf(
                    trail.getClass().getMethod("name").invoke(trail));
            return new Pandal(
                    (String) getId.invoke(item),
                    (String) getName.invoke(item),
                    (String) getZone.invoke(item),
                    trailName,
                    (String) getHighlight.invoke(item),
                    (String) getMetro.invoke(item),
                    (String) getToilet.invoke(item),
                    (String) getFood.invoke(item),
                    (String) getMapQuery.invoke(item),
                    (Boolean) isMustVisit.invoke(item));
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static String string(Object target, String method) {
        try {
            Object value = target.getClass().getMethod(method).invoke(target);
            return value == null ? "" : String.valueOf(value);
        } catch (Throwable ignored) {
            return "";
        }
    }

    public static List<Pandal> all() {
        ensure();
        return all;
    }

    public static List<Pandal> theme() {
        ensure();
        return theme;
    }

    public static int zones() {
        ensure();
        return zoneCount;
    }

    public static int mustVisit() {
        ensure();
        return mustVisitCount;
    }

    public static int count() {
        return all().size();
    }

    public static List<Pandal> forTrail(String trail) {
        List<Pandal> result = new ArrayList<Pandal>();
        if (trail == null) return result;
        if ("KOLKATA_THEME_2026".equals(trail)) {
            result.addAll(theme());
            return result;
        }
        for (Pandal p : all()) {
            if (trail.equals(p.trail)) result.add(p);
        }
        return result;
    }

    public static List<Pandal> search(String query) {
        String q = query == null ? "" : query.trim().toLowerCase();
        if (q.length() == 0) return all();
        List<Pandal> result = new ArrayList<Pandal>();
        for (Pandal p : all()) {
            if (p.name.toLowerCase().contains(q) || p.zone.toLowerCase().contains(q)) {
                result.add(p);
            }
        }
        for (Pandal p : theme()) {
            if (p.name.toLowerCase().contains(q) || p.zone.toLowerCase().contains(q)
                    || p.highlight.toLowerCase().contains(q)) {
                result.add(p);
            }
        }
        return result;
    }

    public static Pandal featured() {
        for (Pandal p : all()) {
            if (p.mustVisit) return p;
        }
        return all().isEmpty() ? null : all().get(0);
    }

    public static List<Route> metro() {
        ensure();
        return metro;
    }

    public static List<Route> trains() {
        ensure();
        return trains;
    }
}
