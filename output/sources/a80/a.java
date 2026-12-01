package a80;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final C0008a f287d = new C0008a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f288e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f289a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f290b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public volatile Map<String, ? extends Map<String, ? extends Object>> f291c;

    /* JADX INFO: renamed from: a80.a$a, reason: collision with other inner class name */
    public static final class C0008a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2000955627") ? (a) iSurgeon.surgeon$dispatch("-2000955627", new Object[]{this}) : a.f288e;
        }
    }

    public final synchronized void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "355238613")) {
            iSurgeon.surgeon$dispatch("355238613", new Object[]{this});
            return;
        }
        this.f289a.clear();
        this.f290b.clear();
        this.f291c = null;
    }

    @Nullable
    public final synchronized Map<String, Map<String, Object>> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1165192130")) {
            return (Map) iSurgeon.surgeon$dispatch("1165192130", new Object[]{this});
        }
        Map map = this.f291c;
        this.f291c = null;
        return map;
    }

    @Nullable
    public final synchronized String c(@NotNull String asyncCacheId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1598936261")) {
            return (String) iSurgeon.surgeon$dispatch("-1598936261", new Object[]{this, asyncCacheId});
        }
        i.f(asyncCacheId, "asyncCacheId");
        return (String) this.f289a.get(asyncCacheId);
    }

    @Nullable
    public final synchronized String d(@NotNull String asyncCacheId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1459393481")) {
            return (String) iSurgeon.surgeon$dispatch("1459393481", new Object[]{this, asyncCacheId});
        }
        i.f(asyncCacheId, "asyncCacheId");
        return (String) this.f290b.get(asyncCacheId);
    }

    public final synchronized void e(@NotNull String responseJson) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "990135000")) {
            iSurgeon.surgeon$dispatch("990135000", new Object[]{this, responseJson});
        } else {
            i.f(responseJson, "responseJson");
        }
    }

    public final synchronized void f(@Nullable Map<String, ? extends Map<String, ? extends Object>> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "923280669")) {
            iSurgeon.surgeon$dispatch("923280669", new Object[]{this, map});
        } else {
            this.f291c = map;
        }
    }

    public final synchronized void g(@NotNull String str, @NotNull String asyncCacheId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2109902222")) {
            iSurgeon.surgeon$dispatch("2109902222", new Object[]{this, str, asyncCacheId});
        } else {
            i.f(asyncCacheId, "asyncCacheId");
            this.f289a.put(asyncCacheId, str);
        }
    }

    public final synchronized void h(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2127844260")) {
            iSurgeon.surgeon$dispatch("-2127844260", new Object[]{this, str, str2});
        } else {
            this.f290b.put(str2, str);
        }
    }
}
