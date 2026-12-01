package com.aliexpress.android.aesearch.recommend.module.poprefresh;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel;
import com.aliexpress.android.aesearch.recommend.page.b;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends ly.a implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RcmdTabPageViewModel b;

    @NotNull
    public final b c;
    public final int d;

    @NotNull
    public final ty.b e;

    @Nullable
    public RcmdCouponRefreshModule$registerBroadcastReceiver$receiver$1 f;

    @Nullable
    public Context g;

    @Nullable
    public ANCContainerView h;

    public a(RcmdTabPageViewModel rcmdTabPageViewModel, b bVar, int i) {
        ty.b bVar2 = new ty.b();
        i.f(rcmdTabPageViewModel, "viewModel");
        i.f(bVar, "pageViewModel");
        this.b = rcmdTabPageViewModel;
        this.c = bVar;
        this.d = i;
        this.e = bVar2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.content.BroadcastReceiver, com.aliexpress.android.aesearch.recommend.module.poprefresh.RcmdCouponRefreshModule$registerBroadcastReceiver$receiver$1] */
    @Override // ly.a
    public final void d(@NotNull ly.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "76604479")) {
            iSurgeon.surgeon$dispatch("76604479", new Object[]{this, bVar});
            return;
        }
        this.g = bVar.c().requireContext();
        this.h = bVar.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-76314293")) {
            iSurgeon2.surgeon$dispatch("-76314293", new Object[]{this});
        } else {
            try {
                EventCenter.b().e(this, new EventType[]{EventType.build("AEPopBroadcast", 0, EventType.ThreadMode.MainThread)});
            } catch (Exception unused) {
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-984279126")) {
            iSurgeon3.surgeon$dispatch("-984279126", new Object[]{this});
            return;
        }
        Context context = this.g;
        if (context == null) {
            return;
        }
        try {
            ?? r0 = new BroadcastReceiver() { // from class: com.aliexpress.android.aesearch.recommend.module.poprefresh.RcmdCouponRefreshModule$registerBroadcastReceiver$receiver$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(@Nullable Context context2, @Nullable Intent intent) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1233725155")) {
                        iSurgeon4.surgeon$dispatch("-1233725155", new Object[]{this, context2, intent});
                        return;
                    }
                    if (intent == null) {
                        return;
                    }
                    Bundle extras = intent.getExtras();
                    Object obj = extras != null ? extras.get("param") : null;
                    JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                    if (this.this$0.e.a(jSONObject != null ? jSONObject.toJSONString() : null) instanceof ty.a.C0211a) {
                        this.this$0.j();
                    }
                }
            };
            this.f = r0;
            l2.a.b(context).c((BroadcastReceiver) r0, new IntentFilter("AEPopBroadcast"));
        } catch (Exception unused2) {
        }
    }

    @Override // ly.a
    public final void e() {
        RcmdCouponRefreshModule$registerBroadcastReceiver$receiver$1 rcmdCouponRefreshModule$registerBroadcastReceiver$receiver$1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "342009148")) {
            iSurgeon.surgeon$dispatch("342009148", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1996216668")) {
            iSurgeon2.surgeon$dispatch("-1996216668", new Object[]{this});
        } else {
            try {
                EventCenter.b().f(this);
            } catch (Exception unused) {
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2101775939")) {
            iSurgeon3.surgeon$dispatch("2101775939", new Object[]{this});
        } else {
            Context context = this.g;
            if (context != null && (rcmdCouponRefreshModule$registerBroadcastReceiver$receiver$1 = this.f) != null) {
                try {
                    l2.a.b(context).e(rcmdCouponRefreshModule$registerBroadcastReceiver$receiver$1);
                } catch (Exception unused2) {
                }
                this.f = null;
            }
        }
        this.g = null;
        this.h = null;
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "351064546")) {
            iSurgeon.surgeon$dispatch("351064546", new Object[]{this});
        } else {
            k();
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1249501892")) {
            iSurgeon.surgeon$dispatch("1249501892", new Object[]{this});
            return;
        }
        b bVar = this.c;
        int iIntValue = ((Number) bVar.f1().getValue()).intValue();
        int i = this.d;
        if (i != iIntValue) {
            return;
        }
        boolean zB = ky.b.a.b();
        RcmdTabPageViewModel rcmdTabPageViewModel = this.b;
        if (zB) {
            StringBuilder sb = new StringBuilder();
            sb.append(ky.b.a("RcmdCouponRefresh"));
            sb.append(": ");
            sb.append("handleRefresh: position=" + i + ", isForYou=" + rcmdTabPageViewModel.G1());
            System.out.println((Object) sb.toString());
        }
        ANCContainerView aNCContainerView = this.h;
        if (aNCContainerView != null) {
            aNCContainerView.setPendingAnchorPosition(0, 0);
        }
        ANCContainerView aNCContainerView2 = this.h;
        if (aNCContainerView2 != null) {
            aNCContainerView2.scrollToTop(false);
        }
        rcmdTabPageViewModel.o2();
        if (rcmdTabPageViewModel.G1()) {
            RcmdTabPageViewModel.c2(rcmdTabPageViewModel);
        } else {
            bVar.y1(i, RcmdTabPageViewModel.q2(rcmdTabPageViewModel));
        }
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1830358066")) {
            iSurgeon.surgeon$dispatch("1830358066", new Object[]{this, eventBean});
            return;
        }
        Object obj = eventBean != null ? eventBean.object : null;
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        ty.a aVarB = this.e.b(jSONObject != null ? jSONObject.toJSONString() : null);
        if (aVarB instanceof ty.a.C0211a) {
            j();
            return;
        }
        if (aVarB instanceof ty.a.b) {
            Map<String, String> mapA = ((ty.a.b) aVarB).a();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "566557042")) {
                iSurgeon2.surgeon$dispatch("566557042", new Object[]{this, mapA});
            } else {
                if (this.d != ((Number) this.c.f1().getValue()).intValue()) {
                    return;
                }
                this.b.y2(mapA);
                k();
            }
        }
    }
}
