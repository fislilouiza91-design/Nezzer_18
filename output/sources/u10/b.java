package u10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f70215a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Object f70216b = i0.i(new Pair("page_init", 1), new Pair("request_fail", 2), new Pair("request_success", 3), new Pair("appbar_start", 4), new Pair("waller_start", 5), new Pair("tti_complete", 6), new Pair("render_finish", 7), new Pair("apm_complete", 8));

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.Integer>] */
    @NotNull
    public final Map<String, Integer> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1599397427") ? (Map) iSurgeon.surgeon$dispatch("-1599397427", new Object[]{this}) : f70216b;
    }
}
