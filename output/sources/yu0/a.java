package yu0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f74903a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Object f74904b = i0.i(new Pair("national_unknow", 2131233411), new Pair("national_us", 2131233412), new Pair("national_es", 2131233236), new Pair("national_kr", 2131233293), new Pair("national_br", 2131233198), new Pair("national_mx", 2131233331), new Pair("national_fr", 2131233244), new Pair("national_pl", 2131233353), new Pair("national_cl", 2131233212), new Pair("national_ua", 2131233408), new Pair("national_it", 2131233280), new Pair("national_au", 2131233181), new Pair("national_jp", 2131233285), new Pair("national_ca", 2131233204), new Pair("national_dz", 2131233229), new Pair("national_lk", 2131233302), new Pair("national_be", 2131233187), new Pair("national_tr", 2131233403), new Pair("national_ma", 2131233309), new Pair("national_bg", 2131233189));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Object f74905c = i0.i(new Pair("US", "United States"), new Pair("ES", "Spain"), new Pair("KR", "South Korea"), new Pair("BR", "Brazil"), new Pair("MX", "Mexico"), new Pair("FR", "France"), new Pair("PL", "Poland"), new Pair("CL", "Chile"), new Pair("UA", "Ukraine"), new Pair("IT", "Italy"), new Pair("AU", "Australia"), new Pair("JP", "Japan"), new Pair("CA", "Canada"), new Pair("DZ", "Algeria"), new Pair("LK", "Sri Lanka"), new Pair("BE", "Belgium"), new Pair("TR", "Turkey"), new Pair("MA", "Morocco"), new Pair("BG", "Bulgaria"));

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.String>] */
    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "749864446") ? (Map) iSurgeon.surgeon$dispatch("749864446", new Object[]{this}) : f74905c;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.Integer>] */
    @NotNull
    public final Map<String, Integer> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "441538002") ? (Map) iSurgeon.surgeon$dispatch("441538002", new Object[]{this}) : f74904b;
    }
}
