package f6;

import android.graphics.Typeface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f13289b = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<String, Typeface> f13290a = new ConcurrentHashMap<>();

    public static c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1520474338") ? (c) iSurgeon.surgeon$dispatch("1520474338", new Object[0]) : f13289b;
    }

    public final Typeface b(String str, Typeface typeface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1691966695")) {
            return (Typeface) iSurgeon.surgeon$dispatch("1691966695", new Object[]{this, str, typeface});
        }
        ConcurrentHashMap<String, Typeface> concurrentHashMap = this.f13290a;
        Typeface typeface2 = concurrentHashMap.get(str);
        if (typeface2 != null) {
            return typeface2;
        }
        concurrentHashMap.put(str, typeface);
        return typeface;
    }
}
