package com.aliexpress.android.moduleaidetail.ui.event;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.View;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.x;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBatchBHandlers$2;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBatchBHandlers$3;
import com.aliexpress.android.moduleaidetail.ui.y0;
import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderEngine;
import com.aliexpress.module.settings.service.ISettingService;
import com.aliexpress.module.shippingmethod.v2.engine.ShipTrackingMainViewModel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final y0 a;

    @NotNull
    public final AIProductDetailFragment$initBatchBHandlers$2 b;

    @NotNull
    public final AIProductDetailFragment$initBatchBHandlers$3 c;
    public boolean d;

    @Nullable
    public Context e;

    @NotNull
    public final AdultCertificationHandler$closeBtnReceiver$1 f = new BroadcastReceiver() { // from class: com.aliexpress.android.moduleaidetail.ui.event.AdultCertificationHandler$closeBtnReceiver$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "882399670")) {
                iSurgeon.surgeon$dispatch("882399670", new Object[]{this, context, intent});
            } else {
                this.this$0.d();
                this.this$0.a.a();
            }
        }
    };

    /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.android.moduleaidetail.ui.event.AdultCertificationHandler$closeBtnReceiver$1] */
    public d(@NotNull y0 y0Var, @NotNull AIProductDetailFragment$initBatchBHandlers$2 aIProductDetailFragment$initBatchBHandlers$2, @NotNull AIProductDetailFragment$initBatchBHandlers$3 aIProductDetailFragment$initBatchBHandlers$3) {
        this.a = y0Var;
        this.b = aIProductDetailFragment$initBatchBHandlers$2;
        this.c = aIProductDetailFragment$initBatchBHandlers$3;
    }

    public static void a(d dVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1814103781")) {
            iSurgeon.surgeon$dispatch("-1814103781", new Object[]{dVar, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-769747625")) {
            iSurgeon2.surgeon$dispatch("-769747625", new Object[]{dVar, jSONObject});
            return;
        }
        if (dVar.d) {
            return;
        }
        e50.c cVar = e50.c.a;
        if (cVar.b(jSONObject)) {
            JSONObject jSONObjectC = cVar.c(jSONObject);
            ISettingService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(ISettingService.class);
            if (jSONObjectC == null || serviceInstance == null) {
                return;
            }
            dVar.d = true;
            View view = (View) dVar.c.invoke();
            if (view != null) {
                view.setVisibility(0);
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1821355753")) {
                iSurgeon3.surgeon$dispatch("-1821355753", new Object[]{dVar});
            } else if (dVar.e == null) {
                Activity activity = (Activity) dVar.b.invoke();
                Context applicationContext = activity != null ? activity.getApplicationContext() : null;
                if (applicationContext != null) {
                    l2.a.b(applicationContext).c(dVar.f, new IntentFilter("ON_USER_CLICK_CLOSE_BTN_INTENT_KEY"));
                    dVar.e = applicationContext;
                }
            }
            serviceInstance.showUniversalSafetyFilter(jSONObjectC, new c(dVar));
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "225489091")) {
            iSurgeon.surgeon$dispatch("225489091", new Object[]{this});
        } else {
            d();
        }
    }

    public final void c(@NotNull x xVar, @NotNull e0 e0Var) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1194880404")) {
            iSurgeon.surgeon$dispatch("1194880404", new Object[]{this, xVar, e0Var});
        } else {
            kotlin.jvm.internal.i.f(e0Var, "globalData");
            e0Var.f(xVar, new f0() { // from class: com.aliexpress.android.moduleaidetail.ui.event.b
                public final void onChanged(Object obj) {
                    switch (i) {
                        case 0:
                            d.a((d) this, (JSONObject) obj);
                            break;
                        case 1:
                            GalaxyPlaceOrderEngine.m((GalaxyPlaceOrderEngine) this, (Boolean) obj);
                            break;
                        default:
                            ShipTrackingMainViewModel.p1((ShipTrackingMainViewModel._rcmdState.1.1) this, obj);
                            break;
                    }
                }
            });
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "480668894")) {
            iSurgeon.surgeon$dispatch("480668894", new Object[]{this});
            return;
        }
        Context context = this.e;
        if (context == null) {
            return;
        }
        this.e = null;
        l2.a.b(context).e(this.f);
    }
}
