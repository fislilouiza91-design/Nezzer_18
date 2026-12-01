package l8;

import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.core.monitor.analysis.SearchMonitorDelegate;
import com.alibaba.aliexpress.android.search.core.monitor.optimize.HeaderViewPreInflateManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Pair;
import kotlin.collections.i0;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rb.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final Object f14586f = i0.i(new Pair[]{new Pair("page_init", 1), new Pair("request_fail", 2), new Pair("request_success", 3), new Pair("appbar_start", 4), new Pair("waller_start", 5), new Pair("tti_complete", 6), new Pair("render_finish", 7), new Pair("apm_complete", 8)});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final x0 f14587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final l<? super d, kotlin.l> f14588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f14589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14590d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14591e;

    public b(@Nullable x0 x0Var, @Nullable l<? super d, kotlin.l> lVar, @Nullable String str) {
        this.f14587a = x0Var;
        this.f14588b = lVar;
        this.f14589c = str;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // l8.a
    public final void a() {
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1418286256")) {
            iSurgeon.surgeon$dispatch("1418286256", new Object[]{this, "tti_complete"});
            return;
        }
        Integer num = (Integer) f14586f.get("tti_complete");
        if (num == null || (iIntValue = num.intValue()) <= this.f14591e) {
            return;
        }
        this.f14591e = iIntValue;
    }

    @Override // l8.a
    @Nullable
    public final HeaderViewPreInflateManager b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "940875978")) {
            return (HeaderViewPreInflateManager) iSurgeon.surgeon$dispatch("940875978", new Object[]{this});
        }
        return null;
    }

    @Override // l8.a
    @Nullable
    public final x0 c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-79701266") ? (x0) iSurgeon.surgeon$dispatch("-79701266", new Object[]{this}) : this.f14587a;
    }

    @Override // l8.a
    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1553623278") ? ((Boolean) iSurgeon.surgeon$dispatch("1553623278", new Object[]{this})).booleanValue() : this.f14590d;
    }

    @Override // l8.a
    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-598930403") ? (String) iSurgeon.surgeon$dispatch("-598930403", new Object[]{this}) : this.f14589c;
    }

    @Override // l8.a
    @Nullable
    public final l<d, kotlin.l> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-184837678") ? (l) iSurgeon.surgeon$dispatch("-184837678", new Object[]{this}) : this.f14588b;
    }

    @Override // l8.a
    @Nullable
    public final SearchMonitorDelegate g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "981641245")) {
            return (SearchMonitorDelegate) iSurgeon.surgeon$dispatch("981641245", new Object[]{this});
        }
        return null;
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "306803614")) {
            iSurgeon.surgeon$dispatch("306803614", new Object[]{this, Boolean.FALSE});
        } else {
            this.f14590d = false;
        }
    }
}
