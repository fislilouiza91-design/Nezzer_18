package zj0;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.base.tab.repository.LoadType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f75389d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f75390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public String f75391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public LoadType f75392c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1052900137")) {
                return (b) iSurgeon.surgeon$dispatch("-1052900137", new Object[]{this});
            }
            b bVar = new b(LoadType.REFRESH);
            bVar.f(true);
            return bVar;
        }

        @NotNull
        public final b b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1377182094") ? (b) iSurgeon.surgeon$dispatch("1377182094", new Object[]{this}) : new b(LoadType.APPEND);
        }

        @NotNull
        public final b c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1692142488") ? (b) iSurgeon.surgeon$dispatch("1692142488", new Object[]{this}) : new b(LoadType.REFRESH);
        }
    }

    public b(@NotNull LoadType loadType) {
        kotlin.jvm.internal.i.f(loadType, "loadType");
        this.f75392c = loadType;
        this.f75391b = "1";
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1420973053") ? ((Boolean) iSurgeon.surgeon$dispatch("1420973053", new Object[]{this})).booleanValue() : this.f75390a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1655892677") ? ((Boolean) iSurgeon.surgeon$dispatch("-1655892677", new Object[]{this})).booleanValue() : this.f75390a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1529390790")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1529390790", new Object[]{this})).booleanValue();
        }
        return this.f75392c == LoadType.APPEND;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1822078530")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1822078530", new Object[]{this})).booleanValue();
        }
        return this.f75392c == LoadType.REFRESH;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "502237261")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("502237261", new Object[]{this})).booleanValue();
        }
        return this.f75392c == LoadType.REFRESH;
    }

    public final void f(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-730905489")) {
            iSurgeon.surgeon$dispatch("-730905489", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f75390a = z12;
        }
    }

    public final void g(@NotNull LoadType loadType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-103352741")) {
            iSurgeon.surgeon$dispatch("-103352741", new Object[]{this, loadType});
        } else {
            kotlin.jvm.internal.i.f(loadType, "<set-?>");
            this.f75392c = loadType;
        }
    }

    public final void h(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-146153017")) {
            iSurgeon.surgeon$dispatch("-146153017", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "<set-?>");
            this.f75391b = str;
        }
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1960223985")) {
            return (String) iSurgeon.surgeon$dispatch("1960223985", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("LoadConfig(loadType=");
        sb2.append(this.f75392c);
        sb2.append(", fromCache=");
        sb2.append(this.f75390a);
        sb2.append(", pageNo=");
        return z0.b(sb2, this.f75391b, ')');
    }
}
