package com.example.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.core.net.MailTo;
import com.example.data.DeveloperConfig;
import com.example.data.PandalItem;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IntentUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tJ\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tJ\u0016\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\tJ\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\tJ\u001e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tJ*\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u0019J \u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\tJ \u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u001e\u001a\u00020\t¨\u0006\u001f"}, d2 = {"Lcom/example/utils/IntentUtils;", "", "<init>", "()V", "openGoogleMaps", "", "context", "Landroid/content/Context;", SearchIntents.EXTRA_QUERY, "", "openNearbyToilets", "locationQuery", "openNearbyRestaurants", "openUrl", ImagesContract.URL, "sendFeedback", "extraNotes", "sharePandal", "pandalName", "zone", "shareItinerary", "itineraryPandals", "", "Lcom/example/data/PandalItem;", "visitedIds", "", "copyToClipboard", "text", "label", "shareText", "title", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IntentUtils {
    public static final int $stable = 0;
    public static final IntentUtils INSTANCE = new IntentUtils();

    private IntentUtils() {
    }

    public final void openGoogleMaps(Context context, String query) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(query, "query");
        try {
            String encodedQuery = Uri.encode(query);
            Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + encodedQuery);
            Intent mapIntent = new Intent("android.intent.action.VIEW", gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");
            if (mapIntent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(mapIntent);
            } else {
                Intent webMapIntent = new Intent("android.intent.action.VIEW", Uri.parse("https://www.google.com/maps/search/?api=1&query=" + encodedQuery));
                context.startActivity(webMapIntent);
            }
        } catch (Exception e) {
            try {
                Intent webMapIntent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://www.google.com/maps/search/?api=1&query=" + Uri.encode(query)));
                context.startActivity(webMapIntent2);
            } catch (Exception ex) {
                Toast.makeText(context, "Could not open map: " + ex.getLocalizedMessage(), 0).show();
            }
        }
    }

    public final void openNearbyToilets(Context context, String locationQuery) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(locationQuery, "locationQuery");
        String query = StringsKt.contains((CharSequence) locationQuery, (CharSequence) "toilet", true) ? locationQuery : "public toilet near " + locationQuery;
        openGoogleMaps(context, query);
    }

    public final void openNearbyRestaurants(Context context, String locationQuery) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(locationQuery, "locationQuery");
        String query = StringsKt.contains((CharSequence) locationQuery, (CharSequence) "restaurant", true) ? locationQuery : "restaurants and street food near " + locationQuery;
        openGoogleMaps(context, query);
    }

    public final void openUrl(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            context.startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(context, "Could not open link: " + e.getLocalizedMessage(), 0).show();
        }
    }

    public static /* synthetic */ void sendFeedback$default(IntentUtils intentUtils, Context context, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        intentUtils.sendFeedback(context, str);
    }

    public final void sendFeedback(Context context, String extraNotes) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extraNotes, "extraNotes");
        try {
            Intent intent = new Intent("android.intent.action.SENDTO");
            intent.setData(Uri.parse(MailTo.MAILTO_SCHEME));
            intent.putExtra("android.intent.extra.SUBJECT", "User Feedback: Sharodiya Vromon App");
            intent.putExtra("android.intent.extra.TEXT", "Hi Videsh,\n\nI would like to share feedback/suggestions for the Sharodiya Vromon app:\n\n" + extraNotes + "\n\nApp version: V5.1.1.0\nDevice: Android");
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
            } else {
                openUrl(context, DeveloperConfig.WEBSITE_URL);
            }
        } catch (Exception e) {
            openUrl(context, DeveloperConfig.WEBSITE_URL);
        }
    }

    public final void sharePandal(Context context, String pandalName, String zone) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pandalName, "pandalName");
        Intrinsics.checkNotNullParameter(zone, "zone");
        try {
            String shareText = StringsKt.trimIndent("\n                Durga Puja Hopping Invitation\n                Pandal: " + pandalName + "\n                Zone: " + zone + "\n                \n                Directions: https://www.google.com/maps/search/?api=1&query=" + Uri.encode(pandalName + ", " + zone + ", Kolkata") + "\n                \n                Planned via শারদ ভ্রমণ\n            ");
            Intent sendIntent = new Intent();
            sendIntent.setAction("android.intent.action.SEND");
            sendIntent.putExtra("android.intent.extra.TEXT", shareText);
            sendIntent.setType("text/plain");
            Intent shareIntent = Intent.createChooser(sendIntent, "Share Puja Pandal");
            context.startActivity(shareIntent);
        } catch (Exception e) {
            Toast.makeText(context, "Sharing failed", 0).show();
        }
    }

    public final void shareItinerary(Context context, List<PandalItem> itineraryPandals, Set<String> visitedIds) {
        int visitedCount;
        Object obj;
        Set<String> visitedIds2 = visitedIds;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itineraryPandals, "itineraryPandals");
        Intrinsics.checkNotNullParameter(visitedIds2, "visitedIds");
        try {
            if (itineraryPandals.isEmpty()) {
                Toast.makeText(context, "Your itinerary is empty! Add pandals first.", 0).show();
                return;
            }
            int total = itineraryPandals.size();
            List<PandalItem> list = itineraryPandals;
            if ((list instanceof Collection) && list.isEmpty()) {
                visitedCount = 0;
            } else {
                visitedCount = 0;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (visitedIds2.contains(((PandalItem) it.next()).getId()) && (visitedCount = visitedCount + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            int remainingCount = total - visitedCount;
            Map groupedByZone = new LinkedHashMap();
            for (Object obj2 : itineraryPandals) {
                String zone = ((PandalItem) obj2).getZone();
                Object obj3 = groupedByZone.get(zone);
                if (obj3 == null) {
                    ArrayList arrayList = new ArrayList();
                    groupedByZone.put(zone, arrayList);
                    obj = arrayList;
                } else {
                    obj = obj3;
                }
                ((List) obj).add(obj2);
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Durga Puja Hopping Itinerary\n");
            sb.append("শারদ ভ্রমণ\n\n");
            sb.append("Overview: " + total + " Planned | " + visitedCount + " Visited | " + remainingCount + " Remaining\n\n");
            sb.append("Pandal Route Plan:\n");
            Map map = groupedByZone;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Iterable iterable = (List) entry.getValue();
                int total2 = total;
                sb.append(str + ":\n");
                Iterable iterable2 = iterable;
                Iterator it2 = iterable2.iterator();
                while (true) {
                    Iterable iterable3 = iterable2;
                    if (it2.hasNext()) {
                        PandalItem pandalItem = (PandalItem) it2.next();
                        sb.append("   • " + pandalItem.getName() + " " + (visitedIds2.contains(pandalItem.getId()) ? "[Visited]" : "[Planned]") + "\n");
                        visitedIds2 = visitedIds;
                        iterable2 = iterable3;
                        remainingCount = remainingCount;
                        map = map;
                    }
                }
                sb.append("\n");
                visitedIds2 = visitedIds;
                total = total2;
                remainingCount = remainingCount;
                map = map;
            }
            sb.append("Google Maps: https://www.google.com/maps/search/?api=1&query=Kolkata+Durga+Puja\n\n");
            sb.append("Made by VIDESH KARMAKAR");
            Intent sendIntent = new Intent();
            sendIntent.setAction("android.intent.action.SEND");
            sendIntent.putExtra("android.intent.extra.TEXT", sb.toString());
            sendIntent.setType("text/plain");
            Intent shareIntent = Intent.createChooser(sendIntent, "Share Hopping Itinerary");
            context.startActivity(shareIntent);
        } catch (Exception e) {
            Toast.makeText(context, "Could not share itinerary", 0).show();
        }
    }

    public static /* synthetic */ void copyToClipboard$default(IntentUtils intentUtils, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "Sharodiya Vromon";
        }
        intentUtils.copyToClipboard(context, str, str2);
    }

    public final void copyToClipboard(Context context, String text, String label) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(label, "label");
        try {
            Object systemService = context.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipboardManager clipboard = (ClipboardManager) systemService;
            ClipData clip = ClipData.newPlainText(label, text);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(context, "Copied to clipboard!", 0).show();
        } catch (Exception e) {
            Toast.makeText(context, "Copy failed", 0).show();
        }
    }

    public static /* synthetic */ void shareText$default(IntentUtils intentUtils, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "Share";
        }
        intentUtils.shareText(context, str, str2);
    }

    public final void shareText(Context context, String text, String title) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(title, "title");
        try {
            Intent sendIntent = new Intent();
            sendIntent.setAction("android.intent.action.SEND");
            sendIntent.putExtra("android.intent.extra.TEXT", text);
            sendIntent.setType("text/plain");
            Intent shareIntent = Intent.createChooser(sendIntent, title);
            context.startActivity(shareIntent);
        } catch (Exception e) {
            Toast.makeText(context, "Sharing failed", 0).show();
        }
    }
}
