package com.aliexpress.adc.sdk;

import android.net.Uri;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.adapter.handler.ResourceRequestHandlerImpl;
import com.aliexpress.adc.bridge.handlers.a;
import com.aliexpress.adc.sdk.pullrefresh.IPullRefreshLayout;
import ir.g;
import java.util.Map;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kotlin.l;
import kp.d;
import lp.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pp.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AdcAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public lq.a a;

    @Nullable
    public b b;

    @Nullable
    public mp.b c;

    @Nullable
    public d d;

    @Nullable
    public gp.b e;

    @Nullable
    public jp.a f;

    @Nullable
    public ip.a g;

    @Nullable
    public com.aliexpress.adc.adapter.prerender.b h;

    @Nullable
    public m i;

    @Nullable
    public ir.a j;

    @Nullable
    public ResourceRequestHandlerImpl k;

    @Nullable
    public hp.a l;

    @Nullable
    public fp.a m;

    @Nullable
    public ip.b n;

    @NotNull
    public final e o = f.b(new kv1.a<ir.d>() { // from class: com.aliexpress.adc.sdk.AdcAdapter$sDefaultAssetsHandler$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ir.d m33invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1649179272") ? (ir.d) iSurgeon.surgeon$dispatch("1649179272", new Object[]{this}) : new ir.d();
        }
    });

    @NotNull
    public final e p = f.b(new kv1.a<com.aliexpress.adc.bridge.handlers.a>() { // from class: com.aliexpress.adc.sdk.AdcAdapter$sDefaultJSAPIHandler$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final a m34invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-370195393") ? (a) iSurgeon.surgeon$dispatch("-370195393", new Object[]{this}) : new a();
        }
    });

    @NotNull
    public final e q = f.b(AdcAdapter$sDefaultPullRefreshLayoutFactory$2.INSTANCE);

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AdcAdapter a = new AdcAdapter();

        @NotNull
        public final AdcAdapter a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1910975010") ? (AdcAdapter) iSurgeon.surgeon$dispatch("-1910975010", new Object[]{this}) : this.a;
        }

        @NotNull
        public final a b(@Nullable d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1139380791")) {
                return (a) iSurgeon.surgeon$dispatch("-1139380791", new Object[]{this, dVar});
            }
            this.a.d = dVar;
            return this;
        }

        @NotNull
        public final a c(@Nullable ip.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1079376720")) {
                return (a) iSurgeon.surgeon$dispatch("-1079376720", new Object[]{this, aVar});
            }
            this.a.g = aVar;
            return this;
        }

        @NotNull
        public final a d(@NotNull fp.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1496012133")) {
                return (a) iSurgeon.surgeon$dispatch("-1496012133", new Object[]{this, aVar});
            }
            this.a.m = aVar;
            return this;
        }

        @NotNull
        public final a e(@Nullable gp.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1781800178")) {
                return (a) iSurgeon.surgeon$dispatch("-1781800178", new Object[]{this, bVar});
            }
            this.a.e = bVar;
            return this;
        }

        @NotNull
        public final a f(@NotNull ip.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1809461525")) {
                return (a) iSurgeon.surgeon$dispatch("-1809461525", new Object[]{this, bVar});
            }
            this.a.n = bVar;
            return this;
        }

        @NotNull
        public final a g(@Nullable jp.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-720425707")) {
                return (a) iSurgeon.surgeon$dispatch("-720425707", new Object[]{this, aVar});
            }
            this.a.f = aVar;
            return this;
        }

        @NotNull
        public final a h(@NotNull com.aliexpress.adc.adapter.prerender.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "731650944")) {
                return (a) iSurgeon.surgeon$dispatch("731650944", new Object[]{this, bVar});
            }
            this.a.h = bVar;
            return this;
        }

        @NotNull
        public final a i(@Nullable ResourceRequestHandlerImpl resourceRequestHandlerImpl) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1818984565")) {
                return (a) iSurgeon.surgeon$dispatch("-1818984565", new Object[]{this, resourceRequestHandlerImpl});
            }
            this.a.k = resourceRequestHandlerImpl;
            return this;
        }

        @NotNull
        public final a j(@Nullable b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-605830782")) {
                return (a) iSurgeon.surgeon$dispatch("-605830782", new Object[]{this, bVar});
            }
            this.a.b = bVar;
            return this;
        }

        @NotNull
        public final a k(@Nullable mp.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1082608706")) {
                return (a) iSurgeon.surgeon$dispatch("1082608706", new Object[]{this, bVar});
            }
            this.a.c = bVar;
            return this;
        }

        @NotNull
        public final a l(@NotNull m mVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1081011242")) {
                return (a) iSurgeon.surgeon$dispatch("1081011242", new Object[]{this, mVar});
            }
            this.a.i = mVar;
            return this;
        }

        @NotNull
        public final a m(@NotNull hp.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-258093666")) {
                return (a) iSurgeon.surgeon$dispatch("-258093666", new Object[]{this, aVar});
            }
            this.a.l = aVar;
            return this;
        }
    }

    public static jr.a a(Uri uri, JSONObject jSONObject, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "818678688")) {
            return (jr.a) iSurgeon.surgeon$dispatch("818678688", new Object[]{uri, jSONObject, jSONArray});
        }
        i.f(uri, "manifestUri");
        i.f(jSONObject, "env");
        return new jr.a(uri, jSONObject);
    }

    @NotNull
    public final ir.d b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-62614498")) {
            return (ir.d) iSurgeon.surgeon$dispatch("-62614498", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "-2110761104") ? (ir.d) iSurgeon2.surgeon$dispatch("-2110761104", new Object[]{this}) : (ir.d) this.o.getValue();
    }

    @Nullable
    public final cr.e c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1596279034") ? (cr.e) iSurgeon.surgeon$dispatch("1596279034", new Object[]{this}) : this.d;
    }

    @NotNull
    public final jr.b d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "946357117")) {
            return (jr.b) iSurgeon.surgeon$dispatch("946357117", new Object[]{this});
        }
        if (this.j == null) {
            synchronized (this) {
                this.j = new ir.a();
                l lVar = l.a;
            }
        }
        ir.a aVar = this.j;
        i.c(aVar);
        return aVar;
    }

    @Nullable
    public final lq.a e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1184396236") ? (lq.a) iSurgeon.surgeon$dispatch("-1184396236", new Object[]{this}) : this.a;
    }

    @Nullable
    public final lq.b f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "708066531") ? (lq.b) iSurgeon.surgeon$dispatch("708066531", new Object[]{this}) : this.g;
    }

    @Nullable
    public final kr.a g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1096994922") ? (kr.a) iSurgeon.surgeon$dispatch("-1096994922", new Object[]{this}) : this.m;
    }

    @Nullable
    public final Map<String, String> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2034298317")) {
            return (Map) iSurgeon.surgeon$dispatch("2034298317", new Object[]{this});
        }
        gp.b bVar = this.e;
        if (bVar == null) {
            return null;
        }
        return bVar.a();
    }

    @Nullable
    public final com.aliexpress.adc.bridge.handlers.b i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1645013142")) {
            return (com.aliexpress.adc.bridge.handlers.b) iSurgeon.surgeon$dispatch("-1645013142", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "1807905161") ? (com.aliexpress.adc.bridge.handlers.a) iSurgeon2.surgeon$dispatch("1807905161", new Object[]{this}) : (com.aliexpress.adc.bridge.handlers.a) this.p.getValue();
    }

    @Nullable
    public final mr.a j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1714413142") ? (mr.a) iSurgeon.surgeon$dispatch("-1714413142", new Object[]{this}) : this.n;
    }

    @Nullable
    public final or.d k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "362284736") ? (or.d) iSurgeon.surgeon$dispatch("362284736", new Object[]{this}) : this.f;
    }

    @Nullable
    public final ir.e l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-54389811") ? (ir.e) iSurgeon.surgeon$dispatch("-54389811", new Object[]{this}) : this.h;
    }

    @NotNull
    public final IPullRefreshLayout.a m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1403254907")) {
            return (IPullRefreshLayout.a) iSurgeon.surgeon$dispatch("-1403254907", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "771414359") ? (IPullRefreshLayout.a) iSurgeon2.surgeon$dispatch("771414359", new Object[]{this}) : (IPullRefreshLayout.a) this.q.getValue();
    }

    @Nullable
    public final g n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-852372196") ? (g) iSurgeon.surgeon$dispatch("-852372196", new Object[]{this}) : this.k;
    }

    @Nullable
    public final qr.b o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1233746355") ? (qr.b) iSurgeon.surgeon$dispatch("1233746355", new Object[]{this}) : this.b;
    }

    @Nullable
    public final iq.b p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-925425158")) {
            return (iq.b) iSurgeon.surgeon$dispatch("-925425158", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public final lq.a q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1629643199")) {
            return (lq.a) iSurgeon.surgeon$dispatch("1629643199", new Object[]{this});
        }
        lq.a aVar = this.a;
        if (aVar != null) {
            return aVar;
        }
        lq.a aVar2 = new lq.a();
        this.a = aVar2;
        return aVar2;
    }

    @Nullable
    public final rr.a r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1993430697") ? (rr.a) iSurgeon.surgeon$dispatch("-1993430697", new Object[]{this}) : this.c;
    }

    @Nullable
    public final ir.f s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1811344769") ? (ir.f) iSurgeon.surgeon$dispatch("-1811344769", new Object[]{this}) : this.i;
    }

    @Nullable
    public final lr.a t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1849584215") ? (lr.a) iSurgeon.surgeon$dispatch("-1849584215", new Object[]{this}) : this.l;
    }
}
