package com.alibaba.aliexpress.android.search.recommend.net;

import android.util.Log;
import com.alibaba.aliexpress.android.search.recommend.RcmdController;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vm.n;
import ia.d;
import java.lang.ref.WeakReference;
import java.util.List;
import ke.f;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u9.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nRcmdRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RcmdRequester.kt\ncom/alibaba/aliexpress/android/search/recommend/net/RcmdRequester\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,212:1\n24#2,4:213\n24#2,4:217\n24#2,4:221\n24#2,4:225\n*S KotlinDebug\n*F\n+ 1 RcmdRequester.kt\ncom/alibaba/aliexpress/android/search/recommend/net/RcmdRequester\n*L\n90#1:213,4\n112#1:217,4\n135#1:221,4\n158#1:225,4\n*E\n"})
public final class RcmdRequester extends u9.a<com.alibaba.aliexpress.android.search.recommend.core.b, d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f7491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Object f7492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final l8.a f7493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final r8.a f7494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public b f7495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final ia.b f7496g;

    @SourceDebugExtension({"SMAP\nRcmdRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RcmdRequester.kt\ncom/alibaba/aliexpress/android/search/recommend/net/RcmdRequester$doSearchRequest$1\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,212:1\n24#2,4:213\n*S KotlinDebug\n*F\n+ 1 RcmdRequester.kt\ncom/alibaba/aliexpress/android/search/recommend/net/RcmdRequester$doSearchRequest$1\n*L\n86#1:213,4\n*E\n"})
    public static final class a implements u9.b<d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ u9.b<d> f7498b;

        public a(u9.b<d> bVar, boolean z10) {
            this.f7498b = bVar;
        }

        @Override // u9.b
        public final void b(@Nullable JSONObject jSONObject, boolean z10, @Nullable String str, boolean z11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "415322451")) {
                iSurgeon.surgeon$dispatch("415322451", new Object[]{this, jSONObject, Boolean.valueOf(z10), str, Boolean.valueOf(z11)});
                return;
            }
            if (!tb.a.f16105a.a()) {
                Log.isLoggable("SearchFlowLog", 2);
            }
            u9.a.h(RcmdRequester.this, jSONObject, this.f7498b, z11, 4);
        }

        @Override // u9.b
        public final void c(w9.b bVar) {
            d dVar = (d) bVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1604607541")) {
                iSurgeon.surgeon$dispatch("1604607541", new Object[]{this, dVar});
            } else {
                u9.b.a.c(this, dVar);
            }
        }

        @Override // u9.b
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1287344198")) {
                iSurgeon.surgeon$dispatch("1287344198", new Object[]{this});
            } else {
                u9.b.a.b(this);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [com.alibaba.aliexpress.android.search.recommend.net.RcmdRequester$hasComplianceCell$1] */
    public RcmdRequester(@Nullable String str, @Nullable f fVar, @NotNull l8.a aVar, @NotNull r8.a aVar2) {
        i.f(aVar, "searchAdapter");
        i.f(aVar2, "rcmdFloorExposure");
        this.f7491b = str;
        this.f7492c = fVar;
        this.f7493d = aVar;
        this.f7494e = aVar2;
        ?? r6 = new kv1.a<Boolean>() { // from class: com.alibaba.aliexpress.android.search.recommend.net.RcmdRequester$hasComplianceCell$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m150invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2142420830")) {
                    return (Boolean) iSurgeon.surgeon$dispatch("-2142420830", new Object[]{this});
                }
                ga.a<d> aVarF = this.this$0.f();
                b bVar = aVarF instanceof b ? (b) aVarF : null;
                if (bVar != null) {
                    return Boolean.valueOf(bVar.r());
                }
                return null;
            }
        };
        ia.b bVar = new ia.b();
        bVar.f14009a = str;
        this.f7496g = bVar;
        j(new com.alibaba.aliexpress.android.search.recommend.core.b(str == null ? "appJustForYouNew" : str, r6, aVar));
        com.alibaba.aliexpress.android.search.recommend.core.b bVarE = e();
        if (bVarE != null) {
            bVarE.D(bVar);
        }
        WeakReference<f> weakReference = new WeakReference<>(fVar);
        com.alibaba.aliexpress.android.search.recommend.core.b bVarE2 = e();
        if (bVarE2 != null) {
            bVarE2.m0(weakReference);
        }
        com.alibaba.aliexpress.android.search.recommend.core.b bVarE3 = e();
        if (bVarE3 == null) {
            return;
        }
        bVarE3.l0(fVar != null ? fVar.getPage() : null);
    }

    @Override // u9.a
    public final void c(@NotNull u9.b<d> bVar, boolean z10, boolean z11, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-20777423")) {
            iSurgeon.surgeon$dispatch("-20777423", new Object[]{this, bVar, Boolean.valueOf(z10), Boolean.TRUE, Boolean.valueOf(z12)});
            return;
        }
        i.f(bVar, "callBack");
        com.alibaba.aliexpress.android.search.recommend.core.b bVarE = e();
        if (bVarE != null) {
            bVarE.E(new a(bVar, z10));
        }
        if (!tb.a.f16105a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        if (z12) {
            com.alibaba.aliexpress.android.search.recommend.core.b bVarE2 = e();
            if (bVarE2 != null) {
                bVarE2.c();
                return;
            }
            return;
        }
        if (z10) {
            com.alibaba.aliexpress.android.search.recommend.core.b bVarE3 = e();
            if (bVarE3 != null) {
                bVarE3.e();
                return;
            }
            return;
        }
        com.alibaba.aliexpress.android.search.recommend.core.b bVarE4 = e();
        if (bVarE4 != null) {
            bVarE4.f();
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, ke.f] */
    @Override // u9.a
    @Nullable
    public final ga.a<d> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1491678336")) {
            return (ga.a) iSurgeon.surgeon$dispatch("-1491678336", new Object[]{this});
        }
        if (this.f7495f == null) {
            this.f7495f = new b(new mb.b(this.f7493d), this.f7492c, this.f7491b, this.f7494e, e(), this.f7493d);
        }
        return this.f7495f;
    }

    @Override // u9.a
    public final void g(@Nullable JSONObject jSONObject, @NotNull u9.b<d> bVar, boolean z10, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2022428809")) {
            iSurgeon.surgeon$dispatch("2022428809", new Object[]{this, jSONObject, bVar, Boolean.valueOf(z10), Boolean.valueOf(z11)});
            return;
        }
        i.f(bVar, "callBack");
        ga.a<d> aVarF = f();
        d dVar = aVarF != null ? (d) aVarF.h(jSONObject) : null;
        if (dVar != null && dVar.isSuccess()) {
            this.f7496g.d(JSON.toJSONString(jSONObject, SerializerFeature.DisableCircularReferenceDetect));
            com.alibaba.aliexpress.android.search.recommend.core.b bVarE = e();
            if (bVarE != null) {
                bVarE.F();
            }
        }
        if (dVar != null) {
            dVar.r(z11);
        }
        bVar.c(dVar);
    }

    @Override // u9.a
    public final void i(@Nullable w9.b bVar, @NotNull u9.b<d> bVar2, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1051520846")) {
            iSurgeon.surgeon$dispatch("-1051520846", new Object[]{this, bVar, bVar2, str});
        } else {
            i.f(bVar2, "callBack");
        }
    }

    public final int k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2029912992")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2029912992", new Object[]{this})).intValue();
        }
        ga.a<d> aVarF = f();
        b bVar = aVarF instanceof b ? (b) aVarF : null;
        if (bVar != null) {
            return bVar.o();
        }
        return 6;
    }

    public final int l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-97753848")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-97753848", new Object[]{this})).intValue();
        }
        ga.a<d> aVarF = f();
        b bVar = aVarF instanceof b ? (b) aVarF : null;
        if (bVar != null) {
            return bVar.p();
        }
        return -1;
    }

    public final int m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "949581428")) {
            return ((Integer) iSurgeon.surgeon$dispatch("949581428", new Object[]{this})).intValue();
        }
        ga.a<d> aVarF = f();
        b bVar = aVarF instanceof b ? (b) aVarF : null;
        if (bVar != null) {
            return bVar.q();
        }
        return -1;
    }

    public final void n(@NotNull u9.b<d> bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1200320205")) {
            iSurgeon.surgeon$dispatch("1200320205", new Object[]{this, bVar});
        } else {
            i.f(bVar, "callBack");
            c(bVar, true, true, (12 & 8) == 0);
        }
    }

    public final void o(@NotNull u9.b<d> bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1904424876")) {
            iSurgeon.surgeon$dispatch("-1904424876", new Object[]{this, bVar});
        } else {
            i.f(bVar, "callBack");
            c(bVar, false, true, (12 & 8) == 0);
        }
    }

    public final void p(@Nullable n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "858059360")) {
            iSurgeon.surgeon$dispatch("858059360", new Object[]{this, nVar});
            return;
        }
        ga.a<d> aVarF = f();
        b bVar = aVarF instanceof b ? (b) aVarF : null;
        if (bVar != null) {
            bVar.t(nVar);
        }
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1872271763")) {
            iSurgeon.surgeon$dispatch("-1872271763", new Object[]{this, Boolean.TRUE});
            return;
        }
        ga.a<d> aVarF = f();
        b bVar = aVarF instanceof b ? (b) aVarF : null;
        if (bVar != null) {
            bVar.u();
        }
    }

    public final void r(@NotNull u9.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1553405914")) {
            iSurgeon.surgeon$dispatch("1553405914", new Object[]{this, null, bVar});
        } else {
            i.f(bVar, "callBack");
            c(bVar, true, true, (12 & 8) == 0);
        }
    }

    public final void s(@NotNull RcmdController.d dVar, @NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1846664852")) {
            iSurgeon.surgeon$dispatch("1846664852", new Object[]{this, dVar, cVar, Boolean.TRUE});
            return;
        }
        i.f(dVar, "handler");
        com.alibaba.aliexpress.android.search.recommend.core.b bVarE = e();
        if (bVarE != null) {
            bVarE.E(new com.alibaba.aliexpress.android.search.recommend.net.a(this, dVar, cVar));
        }
        if (!tb.a.f16105a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        com.alibaba.aliexpress.android.search.recommend.core.b bVarE2 = e();
        if (bVarE2 != null) {
            bVarE2.H(y9.b.c.b());
        }
    }

    public final void t(@Nullable List<n> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "757042065")) {
            iSurgeon.surgeon$dispatch("757042065", new Object[]{this, list});
            return;
        }
        ga.a<d> aVarF = f();
        b bVar = aVarF instanceof b ? (b) aVarF : null;
        if (bVar != null) {
            bVar.v(list);
        }
    }
}
