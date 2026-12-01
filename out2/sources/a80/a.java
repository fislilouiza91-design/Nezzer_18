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

    @NotNull
    public static final C0003a d = new C0003a();

    @NotNull
    public static final a e = new a();

    @NotNull
    public final LinkedHashMap a = new LinkedHashMap();

    @NotNull
    public final LinkedHashMap b = new LinkedHashMap();

    @Nullable
    public volatile Map<String, ? extends Map<String, ? extends Object>> c;

    /* JADX INFO: renamed from: a80.a$a, reason: collision with other inner class name */
    public static final class C0003a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2000955627") ? (a) iSurgeon.surgeon$dispatch("-2000955627", new Object[]{this}) : a.e;
        }
    }

    public final synchronized void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "355238613")) {
            iSurgeon.surgeon$dispatch("355238613", new Object[]{this});
            return;
        }
        this.a.clear();
        this.b.clear();
        this.c = null;
    }

    @Nullable
    public final synchronized Map<String, Map<String, Object>> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1165192130")) {
            return (Map) iSurgeon.surgeon$dispatch("1165192130", new Object[]{this});
        }
        Map map = this.c;
        this.c = null;
        return map;
    }

    @Nullable
    public final synchronized String c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1598936261")) {
            return (String) iSurgeon.surgeon$dispatch("-1598936261", new Object[]{this, str});
        }
        i.f(str, "asyncCacheId");
        return (String) this.a.get(str);
    }

    @Nullable
    public final synchronized String d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1459393481")) {
            return (String) iSurgeon.surgeon$dispatch("1459393481", new Object[]{this, str});
        }
        i.f(str, "asyncCacheId");
        return (String) this.b.get(str);
    }

    public final synchronized void e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "990135000")) {
            iSurgeon.surgeon$dispatch("990135000", new Object[]{this, str});
        } else {
            i.f(str, "responseJson");
        }
    }

    public final synchronized void f(@Nullable Map<String, ? extends Map<String, ? extends Object>> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "923280669")) {
            iSurgeon.surgeon$dispatch("923280669", new Object[]{this, map});
        } else {
            this.c = map;
        }
    }

    public final synchronized void g(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2109902222")) {
            iSurgeon.surgeon$dispatch("2109902222", new Object[]{this, str, str2});
        } else {
            i.f(str2, "asyncCacheId");
            this.a.put(str2, str);
        }
    }

    public final synchronized void h(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2127844260")) {
            iSurgeon.surgeon$dispatch("-2127844260", new Object[]{this, str, str2});
        } else {
            this.b.put(str2, str);
        }
    }
}
