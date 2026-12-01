package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.PageFlashCenter;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBuyNowResultHandler$scheduler$1;
import com.aliexpress.android.moduleaidetail.viewmodel.bottombar.BuyNowExecutor;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.module.placeorder.service.internal.PlaceOrderPageFlash;
import com.taobao.message.kit.monitor.TraceMonitor;
import com.taobao.orange.OrangeConfig;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final BuyNowExecutor f21184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final AIProductDetailFragment$initBuyNowResultHandler$scheduler$1 f21185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Handler f21186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f21187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p0 f21191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final o0 f21192i;

    public q0(@NotNull BuyNowExecutor buyNowExecutor, @NotNull AIProductDetailFragment$initBuyNowResultHandler$scheduler$1 aIProductDetailFragment$initBuyNowResultHandler$scheduler$1) {
        kotlin.jvm.internal.i.f(buyNowExecutor, "buyNowExecutor");
        this.f21184a = buyNowExecutor;
        this.f21185b = aIProductDetailFragment$initBuyNowResultHandler$scheduler$1;
        this.f21186c = new Handler(Looper.getMainLooper());
        this.f21187d = OrderTotalData.PriceReminder.DEFAULT_DURATION_MS;
        this.f21191h = new p0(this);
        this.f21192i = new o0(this, 0);
    }

    public static void a(q0 this$0) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2048240135")) {
            iSurgeon.surgeon$dispatch("2048240135", new Object[]{this$0});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        if (this$0.f21190g) {
            this$0.c("sku_preload");
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1884550317")) {
            iSurgeon.surgeon$dispatch("-1884550317", new Object[]{this});
        } else {
            this.f21186c.removeCallbacksAndMessages(null);
        }
    }

    public final void c(String str) {
        String strE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1772630381")) {
            iSurgeon.surgeon$dispatch("-1772630381", new Object[]{this, str});
            return;
        }
        try {
            com.aliexpress.android.moduleaidetail.viewmodel.bottombar.g gVarInvoke = invoke();
            if (gVarInvoke != null && (strE = this.f21184a.e(gVarInvoke, str)) != null) {
                PageFlashCenter.f15994j.a().q(com.aliexpress.common.util.j.h(strE), PlaceOrderPageFlash.BIZ_CODE);
                Result.m197constructorimpl(kotlin.l.f58020a);
            }
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public final void d() {
        Integer numH;
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1371440299")) {
            iSurgeon.surgeon$dispatch("1371440299", new Object[]{this});
            return;
        }
        try {
            OrangeConfig orangeConfig = OrangeConfig.getInstance();
            String config = orangeConfig.getConfig("detail_preload_po", "polling_time", TraceMonitor.RUNTIME_ERROR_CODE);
            this.f21187d = (config == null || (lI = kotlin.text.s.i(config)) == null) ? OrderTotalData.PriceReminder.DEFAULT_DURATION_MS : lI.longValue();
            String config2 = orangeConfig.getConfig("detail_preload_po", "click_delay_time", TraceMonitor.NET_ERROR_CODE);
            if (config2 != null) {
                kotlin.text.s.i(config2);
            }
            String config3 = orangeConfig.getConfig("detail_preload_po", "strategy_type", "0");
            this.f21188e = (config3 == null || (numH = kotlin.text.s.h(config3)) == null) ? 0 : numH.intValue();
            String config4 = orangeConfig.getConfig("detail_preload_po", "detail_enable_preload", "false");
            this.f21189f = config4 != null ? Boolean.parseBoolean(config4) : false;
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "699012822")) {
            iSurgeon.surgeon$dispatch("699012822", new Object[]{this});
            return;
        }
        this.f21190g = false;
        Handler handler = this.f21186c;
        handler.removeCallbacks(this.f21191h);
        handler.removeCallbacks(this.f21192i);
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1842347505")) {
            iSurgeon.surgeon$dispatch("1842347505", new Object[]{this});
            return;
        }
        this.f21190g = true;
        if (this.f21189f && this.f21184a.l(null, false)) {
            int i12 = this.f21188e;
            p0 p0Var = this.f21191h;
            Handler handler = this.f21186c;
            if (i12 == 0) {
                handler.removeCallbacks(p0Var);
                handler.postDelayed(p0Var, this.f21187d);
            } else if (i12 == 1 || i12 == 2) {
                handler.removeCallbacks(p0Var);
                handler.postDelayed(p0Var, this.f21187d);
            }
        }
    }
}
