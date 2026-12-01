package com.aliexpress.adc.adapter.prerender;

import com.alibaba.global.payment.ui.viewmodel.PaymentPaymentResultActionViewModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.x;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.module.addon.anc.biz.components.recommend.ANCRecommendListPage;
import com.aliexpress.module.home.kr.anc.tab.ANCHomeTabViewPagerFragment;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final j a = new j();

    public static void a(bs.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "668399533")) {
            iSurgeon.surgeon$dispatch("668399533", new Object[]{cVar});
        } else {
            kotlin.jvm.internal.i.f(cVar, "$info");
            ke.i.v("ADCPreRenderAttached", "container_pha", cVar.d());
        }
    }

    public static void b(bs.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2064612967")) {
            iSurgeon.surgeon$dispatch("2064612967", new Object[]{cVar});
        } else {
            kotlin.jvm.internal.i.f(cVar, "$preRenderInfo");
            ke.i.v("ADCPreRenderSuccess", "container_pha", cVar.d());
        }
    }

    public static void c(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1028598169")) {
            iSurgeon.surgeon$dispatch("-1028598169", new Object[]{str, Long.valueOf(j)});
            return;
        }
        kotlin.jvm.internal.i.f(str, "$url");
        HashMap map = new HashMap();
        map.put(DialogData.ActionBtn.ACTION_URL, str);
        map.put("deviceLevel", String.valueOf(com.aliexpress.adc.utils.m.a.a()));
        map.put("waitTime", String.valueOf(j));
        ke.i.v("ADCPreRenderTask", "container_pha", map);
    }

    public static void d(Integer num, String str, String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-100155254")) {
            iSurgeon.surgeon$dispatch("-100155254", new Object[]{str, Boolean.valueOf(z), num, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "$url");
        if (w.u(str, PerformanceApi.METHOD_REPORT, false) || f.a.c(er.a.g(x.b(str)))) {
            HashMap mapB = androidx.appcompat.widget.k.b(DialogData.ActionBtn.ACTION_URL, str);
            mapB.put(INoCaptchaComponent.status, String.valueOf(z));
            mapB.put("failType", num.toString());
            if (str2 != null && str2.length() != 0) {
                mapB.put("errorMsg", str2);
            }
            ke.i.v("ADCPreRenderHitStatus", "container_pha", mapB);
            com.aliexpress.adc.utils.d.c("preRender", "prerender hit status = " + z + ", args = " + mapB);
        }
    }

    @JvmStatic
    public static final void f(@Nullable final Integer num, @NotNull final String str, @Nullable final String str2, final boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1567603540")) {
            iSurgeon.surgeon$dispatch("1567603540", new Object[]{str, Boolean.valueOf(z), num, str2});
        } else {
            kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
            TaskUtil.j(new Runnable() { // from class: com.aliexpress.adc.adapter.prerender.g
                @Override // java.lang.Runnable
                public final void run() {
                    j.d(num, str, str2, z);
                }
            }, "reportRenderHitStatus");
        }
    }

    public final void e(@NotNull final bs.c cVar) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1756311158")) {
            iSurgeon.surgeon$dispatch("1756311158", new Object[]{this, cVar});
        } else {
            kotlin.jvm.internal.i.f(cVar, "info");
            TaskUtil.j(new Runnable() { // from class: com.aliexpress.adc.adapter.prerender.i
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            j.a((bs.c) cVar);
                            break;
                        case 1:
                            ANCRecommendListPage.a((ANCRecommendListPage) cVar);
                            break;
                        case 2:
                            com.aliexpress.module.global.payment.result.e.I1((PaymentPaymentResultActionViewModel) cVar);
                            break;
                        case 3:
                            ANCHomeTabViewPagerFragment.E2((ANCHomeTabViewPagerFragment) cVar);
                            break;
                        default:
                            ((um0.n) cVar).a();
                            break;
                    }
                }
            }, "preRender");
        }
    }

    public final void g(final long j, @NotNull final String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "378211834")) {
            iSurgeon.surgeon$dispatch("378211834", new Object[]{this, str, Long.valueOf(j)});
        } else {
            kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
            TaskUtil.j(new Runnable() { // from class: com.aliexpress.adc.adapter.prerender.h
                @Override // java.lang.Runnable
                public final void run() {
                    j.c(j, str);
                }
            }, "preRender");
        }
    }

    public final void h(@NotNull bs.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1280579365")) {
            iSurgeon.surgeon$dispatch("-1280579365", new Object[]{this, cVar});
        } else {
            kotlin.jvm.internal.i.f(cVar, "preRenderInfo");
            TaskUtil.j(new com.alibaba.aliexpress.android.search.core.pop.feedback.g(cVar, 1), "preRender");
        }
    }
}
