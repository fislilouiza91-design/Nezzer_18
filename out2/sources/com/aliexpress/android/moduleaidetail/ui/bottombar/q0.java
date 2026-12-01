package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.PageFlashCenter;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBuyNowResultHandler$scheduler$1;
import com.aliexpress.android.moduleaidetail.viewmodel.bottombar.BuyNowExecutor;
import com.aliexpress.android.moduleaisku.usecase.p001bottombar.AISkuBuyNowScene;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.module.myae.floors.elitepopup.ANCElitePopupView;
import com.taobao.orange.OrangeConfig;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final BuyNowExecutor a;

    @NotNull
    public final AIProductDetailFragment$initBuyNowResultHandler$scheduler$1 b;

    @NotNull
    public final Handler c;
    public long d;
    public int e;
    public boolean f;
    public boolean g;

    @NotNull
    public final p0 h;

    @NotNull
    public final o0 i;

    /* JADX WARN: Type inference failed for: r2v4, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.o0] */
    public q0(@NotNull BuyNowExecutor buyNowExecutor, @NotNull AIProductDetailFragment$initBuyNowResultHandler$scheduler$1 aIProductDetailFragment$initBuyNowResultHandler$scheduler$1) {
        kotlin.jvm.internal.i.f(buyNowExecutor, "buyNowExecutor");
        this.a = buyNowExecutor;
        this.b = aIProductDetailFragment$initBuyNowResultHandler$scheduler$1;
        this.c = new Handler(Looper.getMainLooper());
        this.d = OrderTotalData.PriceReminder.DEFAULT_DURATION_MS;
        this.h = new p0(this);
        final int i = 0;
        this.i = new Runnable() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.o0
            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        q0.a((q0) this);
                        break;
                    case 1:
                        ANCElitePopupView.b((ANCElitePopupView) this);
                        break;
                    default:
                        rk0.a.a((Context) this);
                        break;
                }
            }
        };
    }

    public static void a(q0 q0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2048240135")) {
            iSurgeon.surgeon$dispatch("2048240135", new Object[]{q0Var});
            return;
        }
        kotlin.jvm.internal.i.f(q0Var, "this$0");
        if (q0Var.g) {
            q0Var.c(AISkuBuyNowScene.SCENE_SKU_PRELOAD);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1884550317")) {
            iSurgeon.surgeon$dispatch("-1884550317", new Object[]{this});
        } else {
            this.c.removeCallbacksAndMessages(null);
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
            com.aliexpress.android.moduleaidetail.viewmodel.bottombar.g gVar = (com.aliexpress.android.moduleaidetail.viewmodel.bottombar.g) invoke();
            if (gVar != null && (strE = this.a.e(gVar, str)) != null) {
                PageFlashCenter.j.a().q(com.aliexpress.common.util.j.h(strE), "PlaceOrder");
                Result.constructor-impl(kotlin.l.a);
            }
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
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
            String config = orangeConfig.getConfig("detail_preload_po", "polling_time", "3000");
            this.d = (config == null || (lI = kotlin.text.s.i(config)) == null) ? OrderTotalData.PriceReminder.DEFAULT_DURATION_MS : lI.longValue();
            String config2 = orangeConfig.getConfig("detail_preload_po", "click_delay_time", "1000");
            if (config2 != null) {
                kotlin.text.s.i(config2);
            }
            String config3 = orangeConfig.getConfig("detail_preload_po", "strategy_type", "0");
            this.e = (config3 == null || (numH = kotlin.text.s.h(config3)) == null) ? 0 : numH.intValue();
            String config4 = orangeConfig.getConfig("detail_preload_po", "detail_enable_preload", "false");
            this.f = config4 != null ? Boolean.parseBoolean(config4) : false;
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "699012822")) {
            iSurgeon.surgeon$dispatch("699012822", new Object[]{this});
            return;
        }
        this.g = false;
        Handler handler = this.c;
        handler.removeCallbacks(this.h);
        handler.removeCallbacks(this.i);
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1842347505")) {
            iSurgeon.surgeon$dispatch("1842347505", new Object[]{this});
            return;
        }
        this.g = true;
        if (this.f && this.a.l(null, false)) {
            int i = this.e;
            p0 p0Var = this.h;
            Handler handler = this.c;
            if (i == 0) {
                handler.removeCallbacks(p0Var);
                handler.postDelayed(p0Var, this.d);
            } else if (i == 1 || i == 2) {
                handler.removeCallbacks(p0Var);
                handler.postDelayed(p0Var, this.d);
            }
        }
    }
}
