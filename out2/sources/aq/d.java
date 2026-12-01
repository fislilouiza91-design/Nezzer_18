package aq;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.systemwebview.net.adapter.WebResponseFuture$1;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.j;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends g0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final zp.a b;

    @NotNull
    public final WebResponseFuture$1 c;

    @Nullable
    public zp.b d;

    @NotNull
    public final AtomicBoolean e;

    public d(@NotNull zp.a aVar, @NotNull WebResponseFuture$1 webResponseFuture$1) {
        super(aVar.d());
        this.b = aVar;
        this.c = webResponseFuture$1;
        this.e = new AtomicBoolean(false);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1866025118")) {
            iSurgeon.surgeon$dispatch("-1866025118", new Object[]{this});
            return;
        }
        AtomicBoolean atomicBoolean = this.e;
        if (atomicBoolean.get()) {
            return;
        }
        zp.b bVar = this.d;
        invoke(bVar != null ? bVar.b() : null);
        atomicBoolean.set(true);
    }

    public final void c(String str, int i, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1818314528")) {
            iSurgeon.surgeon$dispatch("-1818314528", new Object[]{this, Integer.valueOf(i), map, str});
            return;
        }
        if (this.d != null) {
            return;
        }
        zp.b bVar = new zp.b(i);
        this.d = bVar;
        if (str != null && str.length() > 0) {
            bVar.f(str);
        }
        if (i == 200) {
            boolean zD = AdcConfigManager.a.d();
            zp.a aVar = this.b;
            bVar.e(zD ? new yp.c(aVar) : new yp.b(aVar));
        }
        bVar.d(map);
    }

    public final void onError(@Nullable SsrRequest ssrRequest, @Nullable SsrResponse ssrResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1164397525")) {
            iSurgeon.surgeon$dispatch("1164397525", new Object[]{this, ssrRequest, ssrResponse});
            return;
        }
        if (j.a.f()) {
            com.aliexpress.adc.utils.d.t("SSRNetworkCallback onError " + JSON.toJSONString(ssrResponse));
        }
        c(ssrResponse != null ? ssrResponse.message : null, ssrResponse != null ? ssrResponse.code : -100, ssrResponse != null ? ssrResponse.headers : null);
        zp.b bVar = this.d;
        if (bVar != null) {
            bVar.a();
        }
        try {
            this.b.a();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        b();
    }

    public final void onFinish(@Nullable SsrRequest ssrRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "300124734")) {
            iSurgeon.surgeon$dispatch("300124734", new Object[]{this, ssrRequest});
            return;
        }
        com.aliexpress.adc.utils.d.t("SSRNetworkCallback onFinish");
        zp.b bVar = this.d;
        if (bVar != null) {
            bVar.a();
        }
        try {
            this.b.a();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void onReceiveData(@Nullable SsrRequest ssrRequest, @Nullable byte[] bArr) {
        zp.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "662983151")) {
            iSurgeon.surgeon$dispatch("662983151", new Object[]{this, ssrRequest, bArr});
        } else {
            if (bArr == null || (bVar = this.d) == null) {
                return;
            }
            bVar.g(bArr.length, bArr);
        }
    }

    public final void onResponse(@Nullable SsrRequest ssrRequest, int i, @Nullable Map<String, List<String>> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1870317426")) {
            iSurgeon.surgeon$dispatch("1870317426", new Object[]{this, ssrRequest, Integer.valueOf(i), map});
        } else {
            if (this.d != null) {
                return;
            }
            c("ok", i, map);
            b();
        }
    }
}
