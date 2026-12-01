package com.aliexpress.adc.monitor;

import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import as.m;
import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.sdk.monitor.ErrorInfo;
import com.aliexpress.adc.sdk.network.NetWorkStatus;
import com.aliexpress.adc.sre.white.WhiteDetectConfig;
import com.aliexpress.adc.sre.white.WhiteScreenDetectorV2;
import com.aliexpress.adc.ui.base.BaseAdcAppFragment;
import com.aliexpress.adc.ui.model.bean.AdcAppInfoBean;
import com.aliexpress.adc.ui.model.mvvm.AdcAppViewModel;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.v;
import com.aliexpress.adc.utils.y;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/adc/monitor/MonitorDelegate;", "Lcom/alibaba/aliexpress/masonry/track/visibility/c;", "Landroidx/lifecycle/w;", "Lkotlin/l;", "onDestroy", "()V", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MonitorDelegate implements com.alibaba.aliexpress.masonry.track.visibility.c, w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final BaseAdcAppFragment a;

    @Nullable
    public WhiteScreenDetectorV2 b;

    @Nullable
    public g d;

    @NotNull
    public final AtomicBoolean c = new AtomicBoolean(false);

    @NotNull
    public final kotlin.e e = kotlin.f.b(new kv1.a<nr.a>() { // from class: com.aliexpress.adc.monitor.MonitorDelegate$mPageWhiteInfo$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final nr.a invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2022852547") ? (nr.a) iSurgeon.surgeon$dispatch("-2022852547", new Object[]{this}) : new nr.a();
        }
    });

    @NotNull
    public final kotlin.e f = kotlin.f.b(new kv1.a<AdcAppViewModel>() { // from class: com.aliexpress.adc.monitor.MonitorDelegate$mAdcAppViewMode$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final AdcAppViewModel m23invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-432101168") ? (AdcAppViewModel) iSurgeon.surgeon$dispatch("-432101168", new Object[]{this}) : (AdcAppViewModel) y.a(this.this$0.e(), AdcAppViewModel.class);
        }
    });

    public MonitorDelegate(@NotNull BaseAdcAppFragment baseAdcAppFragment) {
        this.a = baseAdcAppFragment;
        VisibilityLifecycle visibilityLifecycle = baseAdcAppFragment.getVisibilityLifecycle();
        if (visibilityLifecycle != null) {
            visibilityLifecycle.b(this);
        }
        baseAdcAppFragment.getLifecycle().a(this);
    }

    public static void a(MonitorDelegate monitorDelegate, com.aliexpress.adc.sre.white.c cVar, long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "107995184")) {
            iSurgeon.surgeon$dispatch("107995184", new Object[]{monitorDelegate, cVar, Long.valueOf(j), str});
            return;
        }
        kotlin.jvm.internal.i.f(monitorDelegate, "this$0");
        Map<String, String> mapI = monitorDelegate.i(cVar, j, null);
        mapI.put("reportStage", str);
        i.a.j(mapI);
    }

    public static void b(MonitorDelegate monitorDelegate, com.aliexpress.adc.sre.white.c cVar, long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-973813103")) {
            iSurgeon.surgeon$dispatch("-973813103", new Object[]{monitorDelegate, cVar, Long.valueOf(j), str});
            return;
        }
        kotlin.jvm.internal.i.f(monitorDelegate, "this$0");
        WhiteScreenDetectorV2 whiteScreenDetectorV2 = monitorDelegate.b;
        Map<String, String> mapI = monitorDelegate.i(cVar, j, whiteScreenDetectorV2 != null ? whiteScreenDetectorV2.i() : null);
        mapI.put("reportStage", str);
        WhiteScreenDetectorV2 whiteScreenDetectorV3 = monitorDelegate.b;
        mapI.put("firstStayTime", nr.b.a(Long.valueOf(whiteScreenDetectorV3 != null ? whiteScreenDetectorV3.g() : -1L)));
        i.a.i(mapI);
    }

    public final void c(@NotNull ErrorInfo errorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-677729968")) {
            iSurgeon.surgeon$dispatch("-677729968", new Object[]{this, errorInfo});
        } else {
            kotlin.jvm.internal.i.f(errorInfo, "error");
            g().b(errorInfo);
        }
    }

    public final void d(@NotNull Object obj, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1243283101")) {
            iSurgeon.surgeon$dispatch("-1243283101", new Object[]{this, str, obj});
            return;
        }
        g gVar = this.d;
        if (gVar == null) {
            com.aliexpress.adc.utils.d.i("MonitorDelegate", "monitorManager is null");
        } else {
            gVar.g(obj, str);
        }
    }

    @NotNull
    public final BaseAdcAppFragment e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1396511388") ? (BaseAdcAppFragment) iSurgeon.surgeon$dispatch("1396511388", new Object[]{this}) : this.a;
    }

    public final AdcAppViewModel f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1792094280") ? (AdcAppViewModel) iSurgeon.surgeon$dispatch("-1792094280", new Object[]{this}) : (AdcAppViewModel) this.f.getValue();
    }

    @NotNull
    public final nr.a g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-211306425") ? (nr.a) iSurgeon.surgeon$dispatch("-211306425", new Object[]{this}) : (nr.a) this.e.getValue();
    }

    public final m h() {
        as.c pageView;
        as.g webview;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2103321302")) {
            return (m) iSurgeon.surgeon$dispatch("-2103321302", new Object[]{this});
        }
        tf0.b bVar = this.a;
        xr.b bVar2 = bVar instanceof xr.b ? (xr.b) bVar : null;
        if (bVar2 == null || (pageView = bVar2.getPageView()) == null || (webview = pageView.getWebview()) == null) {
            return null;
        }
        return webview.getWebviewMonitorInfo();
    }

    public final Map<String, String> i(com.aliexpress.adc.sre.white.c cVar, long j, Bitmap bitmap) {
        JSONObject jSONObjectK;
        List<ErrorInfo> listE;
        String manifestUrl;
        AdcAppInfoBean mAppInfoBean;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1177980722")) {
            return (Map) iSurgeon.surgeon$dispatch("-1177980722", new Object[]{this, cVar, Long.valueOf(j), bitmap});
        }
        m mVarH = h();
        g gVar = this.d;
        if (gVar == null || (jSONObjectK = gVar.k()) == null) {
            jSONObjectK = null;
        } else if (mVarH != null) {
            jSONObjectK.putAll(mVarH.g());
        }
        JSONObject jSONObject = jSONObjectK;
        if (mVarH == null || (listE = mVarH.e()) == null) {
            listE = EmptyList.INSTANCE;
        }
        List<ErrorInfo> list = listE;
        if (jSONObject != null) {
            return g().d(jSONObject, cVar, j, list, bitmap);
        }
        AdcAppViewModel adcAppViewModelF = f();
        if (adcAppViewModelF == null || (mAppInfoBean = adcAppViewModelF.getMAppInfoBean()) == null || (manifestUrl = mAppInfoBean.getManifestUrl()) == null) {
            manifestUrl = InitSecurityBridge.BLANK_STRING;
        }
        return g().e(manifestUrl, cVar, list);
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "726870900")) {
            iSurgeon.surgeon$dispatch("726870900", new Object[]{this});
        } else {
            l("destroy");
        }
    }

    public final void k(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2037558763")) {
            iSurgeon.surgeon$dispatch("2037558763", new Object[]{this, Long.valueOf(j)});
        } else {
            d(Long.valueOf(j), "pageNavigationStart");
        }
    }

    public final void l(@NotNull final String str) {
        WhiteScreenDetectorV2 whiteScreenDetectorV2;
        final com.aliexpress.adc.sre.white.c cVarF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "948451881")) {
            iSurgeon.surgeon$dispatch("948451881", new Object[]{this, str});
            return;
        }
        if (WhiteDetectConfig.d.C()) {
            AtomicBoolean atomicBoolean = this.c;
            if (atomicBoolean.get() || (whiteScreenDetectorV2 = this.b) == null || (cVarF = whiteScreenDetectorV2.f()) == null) {
                return;
            }
            g gVar = this.d;
            if (cVarF.a(gVar != null ? gVar.k() : null, str)) {
                WhiteScreenDetectorV2 whiteScreenDetectorV3 = this.b;
                if (whiteScreenDetectorV3 != null) {
                    whiteScreenDetectorV3.k();
                    return;
                }
                return;
            }
            atomicBoolean.set(true);
            WhiteScreenDetectorV2 whiteScreenDetectorV4 = this.b;
            final long j = whiteScreenDetectorV4 != null ? whiteScreenDetectorV4.j() : -1L;
            if (!cVarF.f()) {
                TaskUtil.j(new Runnable() { // from class: com.aliexpress.adc.monitor.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2 = str;
                        MonitorDelegate.a(this.a, cVarF, j, str2);
                    }
                }, "reportWhite");
                return;
            }
            WhiteScreenDetectorV2 whiteScreenDetectorV5 = this.b;
            if (whiteScreenDetectorV5 != null) {
                whiteScreenDetectorV5.l();
            }
            TaskUtil.j(new Runnable() { // from class: com.aliexpress.adc.monitor.d
                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = str;
                    MonitorDelegate.b(this.a, cVarF, j, str2);
                }
            }, "reportWhite");
        }
    }

    public final void m(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1227980380")) {
            iSurgeon.surgeon$dispatch("1227980380", new Object[]{this, gVar});
            return;
        }
        kotlin.jvm.internal.i.f(gVar, "monitorManager");
        this.d = gVar;
        g().g();
    }

    public final void n(@Nullable WhiteScreenDetectorV2 whiteScreenDetectorV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1360830030")) {
            iSurgeon.surgeon$dispatch("1360830030", new Object[]{this, whiteScreenDetectorV2});
        } else {
            this.b = whiteScreenDetectorV2;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1634918823")) {
            iSurgeon.surgeon$dispatch("-1634918823", new Object[]{this});
            return;
        }
        BaseAdcAppFragment baseAdcAppFragment = this.a;
        VisibilityLifecycle visibilityLifecycle = baseAdcAppFragment.getVisibilityLifecycle();
        if (visibilityLifecycle != null) {
            visibilityLifecycle.c(this);
        }
        baseAdcAppFragment.getLifecycle().c(this);
    }

    public final void onInVisible(@Nullable le.a aVar) {
        Long lA;
        Long lA2;
        AdcAppInfoBean mAppInfoBean;
        AdcAppInfoBean mAppInfoBean2;
        boolean zIsPageRebuild = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1036510631")) {
            iSurgeon.surgeon$dispatch("1036510631", new Object[]{this, aVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1885241976")) {
            iSurgeon2.surgeon$dispatch("1885241976", new Object[]{this});
            return;
        }
        BaseAdcAppFragment baseAdcAppFragment = this.a;
        Bundle arguments = baseAdcAppFragment.getArguments();
        if (arguments != null) {
            Long lA3 = v.a();
            kotlin.jvm.internal.i.e(lA3, "uptimeMillis()");
            lA = Long.valueOf(arguments.getLong("pageInit", lA3.longValue()));
        } else {
            lA = v.a();
        }
        Bundle arguments2 = baseAdcAppFragment.getArguments();
        if (arguments2 != null) {
            Long lA4 = v.a();
            kotlin.jvm.internal.i.e(lA4, "uptimeMillis()");
            lA2 = Long.valueOf(arguments2.getLong("pageEnterTime", lA4.longValue()));
        } else {
            lA2 = v.a();
        }
        kotlin.jvm.internal.i.e(lA, "pageInitTime");
        d(lA, "pageInit");
        kotlin.jvm.internal.i.e(lA2, "pageEnterTime");
        d(lA2, "pageEnterTime");
        Long lA5 = v.a();
        kotlin.jvm.internal.i.e(lA5, "uptimeMillis()");
        d(lA5, "containerStart");
        d(lA, "viewStart");
        Bundle arguments3 = baseAdcAppFragment.getArguments();
        d(Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("isFragment") : false), "isFragment");
        try {
            AdcAppViewModel adcAppViewModelF = f();
            if (adcAppViewModelF != null && (mAppInfoBean2 = adcAppViewModelF.getMAppInfoBean()) != null) {
                zIsPageRebuild = mAppInfoBean2.isPageRebuild();
            }
            d(Boolean.valueOf(zIsPageRebuild), "isRebuild");
            NetWorkStatus netWorkStatus = NetWorkStatus.a;
            d(Boolean.valueOf(netWorkStatus.h()), "amdcBadNet");
            d(Double.valueOf(netWorkStatus.e()), "realNetSpeed");
            d(Boolean.valueOf(com.aliexpress.adc.config.e.v()), "enable_load_opt_v2");
            AdcAppViewModel adcAppViewModelF2 = f();
            if (adcAppViewModelF2 != null && (mAppInfoBean = adcAppViewModelF2.getMAppInfoBean()) != null && mAppInfoBean.isEmbed()) {
                Bundle arguments4 = baseAdcAppFragment.getArguments();
                d(Integer.valueOf(arguments4 != null ? arguments4.getInt("tabIndex") : -1), "tabIndex");
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        m mVarH = h();
        g gVar = this.d;
        if (gVar != null) {
            gVar.o(mVarH, g().f());
        }
    }

    public final void onVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1637760926")) {
            iSurgeon.surgeon$dispatch("-1637760926", new Object[]{this, aVar});
        }
    }

    public final void onVisibleChanged(@Nullable le.a aVar, @NotNull VisibilityLifecycle.VisibleState visibleState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2045084601")) {
            iSurgeon.surgeon$dispatch("-2045084601", new Object[]{this, aVar, visibleState});
        } else {
            kotlin.jvm.internal.i.f(visibleState, "p1");
        }
    }
}
