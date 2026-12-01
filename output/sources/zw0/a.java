package zw0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final C1134a f75758d = new C1134a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f75759e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f75760a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f75761b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public volatile Map<String, ? extends Map<String, ? extends Object>> f75762c;

    /* JADX INFO: renamed from: zw0.a$a, reason: collision with other inner class name */
    public static final class C1134a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-912703306") ? (a) iSurgeon.surgeon$dispatch("-912703306", new Object[]{this}) : a.f75759e;
        }
    }

    public final synchronized void a(@NotNull String asyncCacheId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-827859475")) {
            iSurgeon.surgeon$dispatch("-827859475", new Object[]{this, asyncCacheId});
            return;
        }
        i.f(asyncCacheId, "asyncCacheId");
        this.f75760a.remove(asyncCacheId);
        this.f75761b.remove(asyncCacheId);
    }

    public final synchronized void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1269195018")) {
            iSurgeon.surgeon$dispatch("-1269195018", new Object[]{this});
        }
    }

    @Nullable
    public final synchronized Map<String, Map<String, Object>> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1905714333")) {
            return (Map) iSurgeon.surgeon$dispatch("-1905714333", new Object[]{this});
        }
        Map map = this.f75762c;
        this.f75762c = null;
        return map;
    }

    @Nullable
    public final synchronized String d(@NotNull String asyncCacheId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-141936070")) {
            return (String) iSurgeon.surgeon$dispatch("-141936070", new Object[]{this, asyncCacheId});
        }
        i.f(asyncCacheId, "asyncCacheId");
        return (String) this.f75760a.get(asyncCacheId);
    }

    @Nullable
    public final synchronized String e(@NotNull String asyncCacheId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-120615416")) {
            return (String) iSurgeon.surgeon$dispatch("-120615416", new Object[]{this, asyncCacheId});
        }
        i.f(asyncCacheId, "asyncCacheId");
        return (String) this.f75761b.get(asyncCacheId);
    }

    public final synchronized void f(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-751606087")) {
            iSurgeon.surgeon$dispatch("-751606087", new Object[]{this, str});
        }
    }

    public final synchronized void g(@Nullable Map<String, ? extends Map<String, ? extends Object>> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1755422338")) {
            iSurgeon.surgeon$dispatch("-1755422338", new Object[]{this, map});
        } else {
            this.f75762c = map;
        }
    }

    public final synchronized void h(@NotNull String responseJson, @NotNull String asyncCacheId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "611448559")) {
            iSurgeon.surgeon$dispatch("611448559", new Object[]{this, responseJson, asyncCacheId});
            return;
        }
        i.f(responseJson, "responseJson");
        i.f(asyncCacheId, "asyncCacheId");
        this.f75760a.put(asyncCacheId, responseJson);
    }

    public final synchronized void i(@NotNull String str, @NotNull String asyncCacheId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1803947395")) {
            iSurgeon.surgeon$dispatch("-1803947395", new Object[]{this, str, asyncCacheId});
        } else {
            i.f(asyncCacheId, "asyncCacheId");
            this.f75761b.put(asyncCacheId, str);
        }
    }
}
