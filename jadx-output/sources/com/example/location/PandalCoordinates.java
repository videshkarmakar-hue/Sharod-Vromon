package com.example.location;

import com.example.data.PandalItem;
import com.example.data.TrailType;
import com.google.android.gms.maps.model.LatLng;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PandalCoordinates.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/example/location/PandalCoordinates;", "", "<init>", "()V", "KOLKATA_CENTER", "Lcom/google/android/gms/maps/model/LatLng;", "getKOLKATA_CENTER", "()Lcom/google/android/gms/maps/model/LatLng;", "NORTH_KOLKATA_CENTER", "getNORTH_KOLKATA_CENTER", "SOUTH_KOLKATA_CENTER", "getSOUTH_KOLKATA_CENTER", "KALYANI_CENTER", "getKALYANI_CENTER", "knownCoordinates", "", "", "getCoordinates", "pandal", "Lcom/example/data/PandalItem;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PandalCoordinates {
    public static final PandalCoordinates INSTANCE = new PandalCoordinates();
    private static final LatLng KOLKATA_CENTER = new LatLng(22.5726d, 88.3639d);
    private static final LatLng NORTH_KOLKATA_CENTER = new LatLng(22.5975d, 88.367d);
    private static final LatLng SOUTH_KOLKATA_CENTER = new LatLng(22.5186d, 88.3582d);
    private static final LatLng KALYANI_CENTER = new LatLng(22.9751d, 88.4344d);
    private static final Map<String, LatLng> knownCoordinates = MapsKt.mapOf(TuplesKt.to("Bagbazar Sarbojanin", new LatLng(22.6035d, 88.3688d)), TuplesKt.to("Kumartuli Park", new LatLng(22.5985d, 88.363d)), TuplesKt.to("Kumartuli Sarbojanin", new LatLng(22.5992d, 88.3638d)), TuplesKt.to("Ahiritola Sarbojanin", new LatLng(22.5938d, 88.3592d)), TuplesKt.to("Beniatola Sarbojanin", new LatLng(22.5925d, 88.361d)), TuplesKt.to("Sovabazar Rajbari", new LatLng(22.5972d, 88.3644d)), TuplesKt.to("Hatibagan Sarbojanin", new LatLng(22.595d, 88.3712d)), TuplesKt.to("Hatibagan Nabin Pally", new LatLng(22.5958d, 88.3725d)), TuplesKt.to("Nalin Sarkar Street", new LatLng(22.5942d, 88.374d)), TuplesKt.to("Kashi Bose Lane", new LatLng(22.5898d, 88.3715d)), TuplesKt.to("Telengabagan Sarbojanin", new LatLng(22.5912d, 88.3845d)), TuplesKt.to("Maniktala Chaltabagan", new LatLng(22.5845d, 88.3752d)), TuplesKt.to("College Square", new LatLng(22.5742d, 88.3655d)), TuplesKt.to("Md. Ali Park", new LatLng(22.5785d, 88.3605d)), TuplesKt.to("Santosh Mitra Square", new LatLng(22.5695d, 88.3675d)), TuplesKt.to("Chorebagan Sarbojanin", new LatLng(22.583d, 88.3625d)), TuplesKt.to("Sreebhumi Sporting Club", new LatLng(22.6002d, 88.4028d)), TuplesKt.to("Dum Dum Park Bharat Chakra", new LatLng(22.6095d, 88.411d)), TuplesKt.to("Dum Dum Park Tarun Sangha", new LatLng(22.608d, 88.4125d)), TuplesKt.to("Lake Town Adhibasi Brinda", new LatLng(22.6025d, 88.406d)), TuplesKt.to("Maddox Square", new LatLng(22.5312d, 88.3585d)), TuplesKt.to("Samaj Sebi Sangha", new LatLng(22.5165d, 88.358d)), TuplesKt.to("Alipore Sarbojanin Durgotsob", new LatLng(22.529d, 88.3315d)), TuplesKt.to("Ekdalia Evergreen", new LatLng(22.5215d, 88.3662d)), TuplesKt.to("Singhi Park", new LatLng(22.5222d, 88.364d)), TuplesKt.to("Ballygunge Cultural Association", new LatLng(22.5245d, 88.362d)), TuplesKt.to("Deshapriya Park", new LatLng(22.519d, 88.3565d)), TuplesKt.to("Tridhara Sammilani", new LatLng(22.5232d, 88.3612d)), TuplesKt.to("Hindustan Park", new LatLng(22.521d, 88.3595d)), TuplesKt.to("Chetla Agrani Club", new LatLng(22.5185d, 88.3435d)), TuplesKt.to("Suruchi Sangha", new LatLng(22.5085d, 88.3362d)), TuplesKt.to("Mudiali Club", new LatLng(22.5098d, 88.3485d)), TuplesKt.to("Shib Mandir", new LatLng(22.5112d, 88.3502d)), TuplesKt.to("Badamtala Ashar Sangha", new LatLng(22.5155d, 88.3465d)), TuplesKt.to("66 Pally", new LatLng(22.5148d, 88.3458d)), TuplesKt.to("Naktala Udayan Sangha", new LatLng(22.4725d, 88.3685d)), TuplesKt.to("Babubagan Club", new LatLng(22.5065d, 88.3685d)), TuplesKt.to("Selimpur Pally", new LatLng(22.5035d, 88.367d)), TuplesKt.to("Jodhpur Park", new LatLng(22.5015d, 88.3645d)), TuplesKt.to("Bhowanipore 75 Palli", new LatLng(22.5295d, 88.3485d)), TuplesKt.to("Bakul Bagan Sarbojanin", new LatLng(22.528d, 88.347d)), TuplesKt.to("Behala Club", new LatLng(22.4985d, 88.3185d)), TuplesKt.to("Behala Nutan Dal", new LatLng(22.4965d, 88.316d)), TuplesKt.to("Barisha Club", new LatLng(22.4825d, 88.315d)), TuplesKt.to("Kalyani ITI More (Luminous Pandal)", new LatLng(22.9755d, 88.4352d)), TuplesKt.to("Kalyani Central Park (A9 Club)", new LatLng(22.978d, 88.431d)), TuplesKt.to("Twin Lake Sarbojanin (B-Block)", new LatLng(22.9815d, 88.4285d)), TuplesKt.to("Kalyani B-9 Sarbojanin", new LatLng(22.984d, 88.425d)), TuplesKt.to("Kalyani Rathtala Sarbojanin", new LatLng(22.972d, 88.438d)), TuplesKt.to("Kalyani A-Block Sarbojanin", new LatLng(22.974d, 88.429d)), TuplesKt.to("Shovabazar Boro Rajbari", new LatLng(22.5973d, 88.3642d)), TuplesKt.to("Shovabazar Choto Rajbari", new LatLng(22.5977d, 88.3648d)), TuplesKt.to("Darjipara Mitra Bari", new LatLng(22.5928d, 88.3654d)), TuplesKt.to("Chhatu Babu Latu Babu Bari", new LatLng(22.5905d, 88.367d)), TuplesKt.to("Bholanath Dham Dutta Bari", new LatLng(22.5885d, 88.3685d)), TuplesKt.to("Maniktala Saha Bari", new LatLng(22.587d, 88.371d)), TuplesKt.to("Laha Bari", new LatLng(22.5855d, 88.366d)), TuplesKt.to("Shamul Dhone Dutta Bari", new LatLng(22.5842d, 88.3635d)), TuplesKt.to("Daw Bari Bandook Wala", new LatLng(22.5862d, 88.3648d)), TuplesKt.to("Jorasanko Shib Krishna Daw Bari", new LatLng(22.5848d, 88.3615d)), TuplesKt.to("Harakutir Ray Banerjee Bari", new LatLng(22.5875d, 88.3665d)), TuplesKt.to("Pathuriaghata Rajbari", new LatLng(22.5935d, 88.3585d)), TuplesKt.to("Chorbagan Sil Bari", new LatLng(22.5828d, 88.3622d)), TuplesKt.to("Chorbagan Mitra Bari", new LatLng(22.5835d, 88.363d)), TuplesKt.to("Thanthania Dutta Bari", new LatLng(22.5802d, 88.3648d)), TuplesKt.to("Badan Chand Roy Bari (Kolutolla Rajbari)", new LatLng(22.5765d, 88.3605d)), TuplesKt.to("Ramgopal Saha Bari", new LatLng(22.5735d, 88.362d)), TuplesKt.to("Nilmoni Dutta Thakur Bari", new LatLng(22.571d, 88.363d)), TuplesKt.to("Rani Rashmoni Bari", new LatLng(22.5645d, 88.3558d)), TuplesKt.to("Mallick Bari", new LatLng(22.527d, 88.3495d)), TuplesKt.to("Sabarna Roy Chowdhury Atchala Bari", new LatLng(22.484d, 88.3125d)), TuplesKt.to("Amarendra Bhavan Durga Puja (Roy Bari)", new LatLng(22.486d, 88.314d)));
    public static final int $stable = 8;

    private PandalCoordinates() {
    }

    public final LatLng getKOLKATA_CENTER() {
        return KOLKATA_CENTER;
    }

    public final LatLng getNORTH_KOLKATA_CENTER() {
        return NORTH_KOLKATA_CENTER;
    }

    public final LatLng getSOUTH_KOLKATA_CENTER() {
        return SOUTH_KOLKATA_CENTER;
    }

    public final LatLng getKALYANI_CENTER() {
        return KALYANI_CENTER;
    }

    public final LatLng getCoordinates(PandalItem pandal) {
        Intrinsics.checkNotNullParameter(pandal, "pandal");
        LatLng latLng = knownCoordinates.get(pandal.getName());
        if (latLng != null) {
            return latLng;
        }
        for (Map.Entry<String, LatLng> entry : knownCoordinates.entrySet()) {
            String key = entry.getKey();
            LatLng latLng2 = entry.getValue();
            if (StringsKt.contains((CharSequence) pandal.getName(), (CharSequence) key, true) || StringsKt.contains((CharSequence) key, (CharSequence) pandal.getName(), true)) {
                return latLng2;
            }
        }
        String zone = pandal.getZone().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(zone, "toUpperCase(...)");
        int hashCode = Math.abs(pandal.getName().hashCode());
        double latJitter = ((double) ((hashCode % 100) - 50)) * 1.5E-4d;
        double lngJitter = ((double) (((hashCode / 100) % 100) - 50)) * 1.5E-4d;
        if (StringsKt.contains$default((CharSequence) zone, (CharSequence) "KALYANI", false, 2, (Object) null) || pandal.getTrailType() == TrailType.KALYANI) {
            return new LatLng(KALYANI_CENTER.latitude + latJitter, KALYANI_CENTER.longitude + lngJitter);
        }
        if (StringsKt.contains$default((CharSequence) zone, (CharSequence) "SOUTH", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) zone, (CharSequence) "GARIAHAT", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) zone, (CharSequence) "BEHALA", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) zone, (CharSequence) "CHETLA", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) zone, (CharSequence) "BHOWANIPORE", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) zone, (CharSequence) "ALIPORE", false, 2, (Object) null) || pandal.getTrailType() == TrailType.SOUTH_KOLKATA) {
            return new LatLng(SOUTH_KOLKATA_CENTER.latitude + latJitter, SOUTH_KOLKATA_CENTER.longitude + lngJitter);
        }
        return new LatLng(NORTH_KOLKATA_CENTER.latitude + latJitter, NORTH_KOLKATA_CENTER.longitude + lngJitter);
    }
}
