package com.example.data;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: ThemePandalData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000b\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/example/data/ThemePandalRepository;", "", "<init>", "()V", "themePandals2026", "", "Lcom/example/data/ThemePandalItem;", "getThemePandals2026", "()Ljava/util/List;", "asPandalItems", "Lcom/example/data/PandalItem;", "getAsPandalItems", "asPandalItems$delegate", "Lkotlin/Lazy;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ThemePandalRepository {
    public static final ThemePandalRepository INSTANCE = new ThemePandalRepository();
    private static final List<ThemePandalItem> themePandals2026 = CollectionsKt.listOf((Object[]) new ThemePandalItem[]{new ThemePandalItem("theme_2026_samaj_sebi", "SAMAJ SEBI SANGHA", null, "UTTAM KUMAR AT 100", "Ballygunge / Lake View Road", "Kalighat / Rabindra Sarobar", "Centenary tribute to Mahanayak Uttam Kumar featuring vintage cinema memorabilia, golden era nostalgic Kolkata art, and silver screen musical retrospectives.", "Samaj Sebi Sangha, Lake View Road, Kolkata", 4, null), new ThemePandalItem("theme_2026_sreebhumi", "SREEBHUMI SPORTING CLUB", null, "RAJASTHAN's HAWA MAHAL", "Lake Town / VIP Road", "Dum Dum / Belgachia (VIP Road)", "Grand architectural recreation of Jaipur's famed Palace of Winds (Hawa Mahal) with intricate jharokha lattice work, pink sandstone aesthetics, and royal Chandannagar lighting.", "Sreebhumi Sporting Club, VIP Road, Kolkata", 4, null), new ThemePandalItem("theme_2026_alipore", "ALIPORE SARBOJANIN DURGOTSOB", null, "RAMAYANA", "Alipore / Chetla", "Netaji Bhavan / Kalighat", "Epic depiction of the Valmiki Ramayana through handcrafted terracotta relief, Vedic temple spires, and dramatic mythological iconography.", "Alipore Sarbojanin Durgotsob, Alipore, Kolkata", 4, null), new ThemePandalItem("theme_2026_ekdalia", "EKDALIA EVERGREEN", null, "SOMNATH TEMPLE", "Gariahat / Ballygunge", "Kalighat (Auto to Gariahat)", "Majestic classical replica of the historic Somnath Jyotirlinga Temple of Gujarat, celebrated for authentic traditional Pratima and illuminated German chandeliers.", "Ekdalia Evergreen Club, Gariahat, Kolkata", 4, null), new ThemePandalItem("theme_2026_santosh_mitra", "SANTOSH MITRA SQUARE", null, "VANDEMATARAM", "Bowbazar / Sealdah", "Central / Sealdah", "Stirring nationalistic homage to Bankim Chandra Chattopadhyay's eternal anthem 'Vande Mataram', combining immersive 3D acoustic projection, tricolor laser symphony, and heritage freedom struggle artistry.", "Santosh Mitra Square, Bowbazar, Kolkata", 4, null), new ThemePandalItem("theme_2026_kumartuli_park", "KUMARTULI PARK", null, "O GANGA TUMI BOICHO KENO", "Kumartuli / Sovabazar", "Sovabazar Sutanuti", "Poignant visual translation of Dr. Bhupen Hazarika's legendary song, portraying the eternal flow of Maa Ganga, the soul of Kumartuli clay idol sculptors, and ecological river rejuvenation.", "Kumartuli Park Sarbojanin, Sovabazar, Kolkata", 4, null), new ThemePandalItem("theme_2026_chorebagan", "CHOREBAGAN SARBOJANIN", null, "BEYOND SOUND", "Muktaram Babu Street / Girish Park", "Girish Park / MG Road", "Cutting-edge conceptual art exploring transcendental resonance beyond audible sound waves through sacred acoustics, tactile vibrations, and minimalist light sculptures.", "Chorebagan Sarbojanin, Muktaram Babu Street, Kolkata", 4, null), new ThemePandalItem("theme_2026_suruchi_sangha", "SURUCHI SANGHA", null, "UTSYA", "New Alipore", "Kalighat / Majerhat", "Celebrating 'Utsya' (The Origin / Source of Life and Art) with sustainable organic handicrafts, regional folk heritage, and an exuberant homage to universal cosmic energy.", "Suruchi Sangha, New Alipore, Kolkata", 4, null)});

    /* JADX INFO: renamed from: asPandalItems$delegate, reason: from kotlin metadata */
    private static final Lazy asPandalItems = LazyKt.lazy(new Function0() { // from class: com.example.data.ThemePandalRepository$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ThemePandalRepository.asPandalItems_delegate$lambda$1();
        }
    });
    public static final int $stable = 8;

    private ThemePandalRepository() {
    }

    public final List<ThemePandalItem> getThemePandals2026() {
        return themePandals2026;
    }

    public final List<PandalItem> getAsPandalItems() {
        return (List) asPandalItems.getValue();
    }

    static final List asPandalItems_delegate$lambda$1() {
        Iterable iterable = themePandals2026;
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((ThemePandalItem) it.next()).toPandalItem());
        }
        return (List) arrayList;
    }
}
