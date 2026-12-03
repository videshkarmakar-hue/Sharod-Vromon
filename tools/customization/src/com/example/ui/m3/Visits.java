package com.example.ui.m3;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.List;

/** Reads and writes the app's existing visited flags without changing their format. */
final class Visits {

    private static final String PREFS = "durga_puja_prefs";
    private static final String PREFIX = "visited_";

    private Visits() {}

    static boolean is(Context c, String id) {
        if (c == null || id == null) return false;
        try {
            return c.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                    .getBoolean(PREFIX + id, false);
        } catch (Throwable ignored) {
            return false;
        }
    }

    static void set(Context c, String id, boolean value) {
        if (c == null || id == null) return;
        try {
            c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                    .putBoolean(PREFIX + id, value).apply();
        } catch (Throwable ignored) {}
    }

    static List<Data.Pandal> all(Context c) {
        List<Data.Pandal> result = new ArrayList<Data.Pandal>();
        List<Data.Pandal> all = new ArrayList<Data.Pandal>();
        all.addAll(Data.all());
        all.addAll(Data.theme());
        for (Data.Pandal p : all) {
            if (is(c, p.id)) result.add(p);
        }
        return result;
    }

    static void clear(Context c) {
        if (c == null) return;
        try {
            SharedPreferences prefs = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            List<Data.Pandal> all = new ArrayList<Data.Pandal>();
            all.addAll(Data.all());
            all.addAll(Data.theme());
            for (Data.Pandal p : all) editor.remove(PREFIX + p.id);
            editor.apply();
        } catch (Throwable ignored) {}
    }
}
