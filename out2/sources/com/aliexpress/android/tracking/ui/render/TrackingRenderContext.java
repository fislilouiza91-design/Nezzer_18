package com.aliexpress.android.tracking.ui.render;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.v;
import androidx.lifecycle.x;
import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.r0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.ahe.jscore.sdk.context.AHEJSContextConfig;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aehome.modules.topBar.ui.g;
import com.aliexpress.android.moduleaisku.ui.h2;
import com.aliexpress.android.tracking.ui.ahe.event.AHEAEStartNextPageEventHandler;
import com.aliexpress.android.tracking.ui.ahe.event.AHEAETKPackageSelect;
import com.aliexpress.android.tracking.ui.ahe.event.AHEAETKShowDialog;
import com.aliexpress.android.tracking.ui.ahe.event.AHETriggerTrackingAHEEventEventHandler;
import com.aliexpress.android.tracking.ui.ahe.jscall.AHETrackingListJSCall;
import com.aliexpress.android.tracking.ui.tracking.TrackingFragment;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.List;
import kb0.i;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/tracking/ui/render/TrackingRenderContext;", "Landroidx/lifecycle/v;", "harness-tracking_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TrackingRenderContext implements v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TrackingFragment a;

    @NotNull
    public final TrackingFragment.b b;

    @NotNull
    public final i c;

    @NotNull
    public final com.aliexpress.android.tracking.ui.render.a d;

    @NotNull
    public final c e;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
            iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
            a = iArr;
        }
    }

    public TrackingRenderContext(@NotNull ANCContainerView aNCContainerView, @NotNull TrackingFragment trackingFragment, @NotNull TrackingFragment.b bVar) {
        int i = 0;
        kotlin.jvm.internal.i.f(aNCContainerView, "ancContainerView");
        this.a = trackingFragment;
        this.b = bVar;
        this.c = new i();
        int i2 = 1;
        x0 x0Var = new x0(new AHEEngineConfig.a("shipping").k(true).d().b(new AHEJSContextConfig.Builder().registerJSModule(AHETrackingListJSCall.class).build()).a());
        new kv1.a<r0>() { // from class: com.aliexpress.android.tracking.ui.render.TrackingRenderContext$aheDelegate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final r0 m951invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1043471614")) {
                    return (r0) iSurgeon.surgeon$dispatch("1043471614", new Object[]{this});
                }
                com.aliexpress.component.ahe.event.a aVar = new com.aliexpress.component.ahe.event.a();
                TrackingRenderContext trackingRenderContext = this.this$0;
                aVar.f(trackingRenderContext.c);
                aVar.e(trackingRenderContext.a);
                return aVar;
            }
        };
        com.aliexpress.android.tracking.ui.render.a aVar = new com.aliexpress.android.tracking.ui.render.a(x0Var, null);
        this.d = aVar;
        this.e = new c(this);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "782881377")) {
            iSurgeon.surgeon$dispatch("782881377", new Object[]{this});
        } else {
            x0Var.n(AHEAETKShowDialog.AHE_EVENT_AHEAETKSHOWDIALOG, new AHEAETKShowDialog(new b(this, i)));
            x0Var.n(AHEAETKPackageSelect.AHE_EVENT_AETKPackageSelect, new AHEAETKPackageSelect(new g(this, i2)));
            x0Var.n(AHEAEStartNextPageEventHandler.AHE_EVENT_AEStartNextPage, new AHEAEStartNextPageEventHandler(new h2(this, i2)));
            x0Var.n(AHETriggerTrackingAHEEventEventHandler.AHE_EVENT_TRIGGER_TRACKING_AHE_EVENT, new AHETriggerTrackingAHEEventEventHandler());
        }
        ANCAdapterHelper adapterHelper = aNCContainerView.getAdapterHelper();
        aVar.setLifecycleOwner(adapterHelper.h());
        adapterHelper.g().E().k(IAncItemModel.class, aVar);
    }

    public static void a(TrackingRenderContext trackingRenderContext, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2055046006")) {
            iSurgeon.surgeon$dispatch("2055046006", new Object[]{trackingRenderContext, str});
        } else {
            kotlin.jvm.internal.i.f(trackingRenderContext, "this$0");
            trackingRenderContext.b.a(str);
        }
    }

    public static void b(TrackingRenderContext trackingRenderContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1289536467")) {
            iSurgeon.surgeon$dispatch("-1289536467", new Object[]{trackingRenderContext});
        } else {
            kotlin.jvm.internal.i.f(trackingRenderContext, "this$0");
            trackingRenderContext.b.c();
        }
    }

    public static void c(TrackingRenderContext trackingRenderContext, Activity activity, JSONObject jSONObject, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-287750801")) {
            iSurgeon.surgeon$dispatch("-287750801", new Object[]{trackingRenderContext, activity, jSONObject, obj});
            return;
        }
        kotlin.jvm.internal.i.f(trackingRenderContext, "this$0");
        kotlin.jvm.internal.i.e(activity, "activity");
        kotlin.jvm.internal.i.e(jSONObject, AHEWrapperView.DATA);
        trackingRenderContext.b.b(activity, jSONObject, obj);
    }

    public final void d(@NotNull List<? extends AHETemplateItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-965348472")) {
            iSurgeon.surgeon$dispatch("-965348472", new Object[]{this, list});
        } else {
            kotlin.jvm.internal.i.f(list, "templates");
            this.d.x(list);
        }
    }

    public final void r(@NotNull x xVar, @NotNull Lifecycle.Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "668752640")) {
            iSurgeon.surgeon$dispatch("668752640", new Object[]{this, xVar, event});
            return;
        }
        int i = a.a[event.ordinal()];
        c cVar = this.e;
        if (i == 1) {
            AHETrackingListJSCall.INSTANCE.a(cVar);
        } else {
            if (i != 2) {
                return;
            }
            AHETrackingListJSCall.INSTANCE.b(cVar);
        }
    }
}
