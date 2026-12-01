package com.aliexpress.adc.monitor;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.UserTrackApi;
import com.aliexpress.adc.manifest.model.PageModel;
import com.aliexpress.adc.ui.impl.page.AdcPageFragment;
import com.aliexpress.adc.ui.model.bean.AdcAppInfoBean;
import com.aliexpress.adc.ui.model.mvvm.AdcAppViewModel;
import com.aliexpress.adc.utils.y;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/adc/monitor/TrackDelegate;", "Lcom/alibaba/aliexpress/masonry/track/visibility/c;", "Landroidx/lifecycle/w;", "Lkotlin/l;", "onDestroy", "()V", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTrackDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackDelegate.kt\ncom/aliexpress/adc/monitor/TrackDelegate\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,179:1\n215#2,2:180\n*S KotlinDebug\n*F\n+ 1 TrackDelegate.kt\ncom/aliexpress/adc/monitor/TrackDelegate\n*L\n50#1:180,2\n*E\n"})
public final class TrackDelegate implements com.alibaba.aliexpress.masonry.track.visibility.c, w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AdcPageFragment a;

    @Nullable
    public AdcPageFragment.e d;

    @NotNull
    public String b = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public final LinkedHashMap c = new LinkedHashMap();

    @NotNull
    public final kotlin.e e = kotlin.f.b(new kv1.a<AdcAppViewModel>() { // from class: com.aliexpress.adc.monitor.TrackDelegate$mAdcAppViewMode$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final AdcAppViewModel m25invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-70792767") ? (AdcAppViewModel) iSurgeon.surgeon$dispatch("-70792767", new Object[]{this}) : (AdcAppViewModel) y.a(this.this$0.b(), AdcAppViewModel.class);
        }
    });

    public TrackDelegate(@NotNull AdcPageFragment adcPageFragment) {
        this.a = adcPageFragment;
    }

    public final jq.c a() {
        AdcAppInfoBean mAppInfoBean;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "50117886")) {
            return (jq.c) iSurgeon.surgeon$dispatch("50117886", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        AdcAppViewModel adcAppViewModel = InstrumentAPI.support(iSurgeon2, "-862209687") ? (AdcAppViewModel) iSurgeon2.surgeon$dispatch("-862209687", new Object[]{this}) : (AdcAppViewModel) this.e.getValue();
        Long lValueOf = (adcAppViewModel == null || (mAppInfoBean = adcAppViewModel.getMAppInfoBean()) == null) ? null : Long.valueOf(mAppInfoBean.getAppControllerId());
        if (lValueOf != null) {
            return jq.b.a.a(lValueOf.longValue());
        }
        return null;
    }

    @NotNull
    public final tf0.b b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "388081897") ? (tf0.b) iSurgeon.surgeon$dispatch("388081897", new Object[]{this}) : this.a;
    }

    public final JSONObject c(PageModel pageModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1239685079")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1239685079", new Object[]{this, pageModel});
        }
        JSONObject jSONObject = new JSONObject();
        if (pageModel != null) {
            try {
                jSONObject.put(DialogData.ActionBtn.ACTION_URL, pageModel.getUrl());
                jSONObject.put("key", pageModel.key);
                String str = pageModel._type;
                if (str == null) {
                    str = "web";
                }
                jSONObject.put("type", str);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return jSONObject;
            }
        }
        Result.constructor-impl(l.a);
        return jSONObject;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-969994197") ? (String) iSurgeon.surgeon$dispatch("-969994197", new Object[]{this}) : this.b;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-162158897")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-162158897", new Object[]{this})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        AdcAppViewModel adcAppViewModel = InstrumentAPI.support(iSurgeon2, "-862209687") ? (AdcAppViewModel) iSurgeon2.surgeon$dispatch("-862209687", new Object[]{this}) : (AdcAppViewModel) this.e.getValue();
        return adcAppViewModel != null && adcAppViewModel.isFragment();
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-372588588")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-372588588", new Object[]{this})).booleanValue();
        }
        return e() && !TextUtils.isEmpty(this.b);
    }

    public final void g(@NotNull AdcPageFragment.e eVar) {
        Bundle arguments;
        Object obj;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "339890148")) {
            iSurgeon.surgeon$dispatch("339890148", new Object[]{this, eVar});
            return;
        }
        this.d = eVar;
        AdcPageFragment adcPageFragment = this.a;
        VisibilityLifecycle visibilityLifecycle = adcPageFragment.getVisibilityLifecycle();
        if (visibilityLifecycle != null) {
            visibilityLifecycle.b(this);
        }
        adcPageFragment.getLifecycle().a(this);
        if (!e() || (arguments = adcPageFragment.getArguments()) == null) {
            return;
        }
        try {
            JSONObject serializable = arguments.getSerializable("adc_extra_params");
            JSONObject jSONObject = serializable instanceof JSONObject ? serializable : null;
            if (jSONObject != null) {
                for (Map.Entry entry : jSONObject.entrySet()) {
                    LinkedHashMap linkedHashMap = this.c;
                    Object key = entry.getKey();
                    kotlin.jvm.internal.i.e(key, "item.key");
                    Object value = entry.getValue();
                    if (value == null || (string = value.toString()) == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMap.put(key, string);
                }
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Result.box-impl(obj);
    }

    public final void h(String str) {
        as.g webview;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-771299299")) {
            iSurgeon.surgeon$dispatch("-771299299", new Object[]{this, str});
            return;
        }
        try {
            jq.c cVarA = a();
            jq.e eVarJ = cVarA != null ? cVarA.j() : null;
            if (eVarJ != null) {
                String strF = com.aliexpress.adc.utils.i.f(str, c(eVarJ.b()));
                kotlin.jvm.internal.i.e(strF, "getEventScriptString(\n  …ull\n                    )");
                if (!TextUtils.isEmpty(strF)) {
                    AdcPageFragment adcPageFragmentA = eVarJ.a();
                    kotlin.jvm.internal.i.d(adcPageFragmentA, "null cannot be cast to non-null type com.aliexpress.adc.ui.impl.page.AdcPageFragment");
                    as.c pageView = adcPageFragmentA.getPageView();
                    if (pageView != null && (webview = pageView.getWebview()) != null) {
                        webview.evaluateJavaScript(strF);
                    }
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void i(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112623123")) {
            iSurgeon.surgeon$dispatch("112623123", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "name");
            this.b = str;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1612072778")) {
            iSurgeon.surgeon$dispatch("1612072778", new Object[]{this});
            return;
        }
        AdcPageFragment adcPageFragment = this.a;
        VisibilityLifecycle visibilityLifecycle = adcPageFragment.getVisibilityLifecycle();
        if (visibilityLifecycle != null) {
            visibilityLifecycle.c(this);
        }
        adcPageFragment.getLifecycle().c(this);
    }

    public final void onInVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "939140376")) {
            iSurgeon.surgeon$dispatch("939140376", new Object[]{this, aVar});
            return;
        }
        try {
            AdcPageFragment.e eVar = this.d;
            if (eVar != null) {
                eVar.a(false);
            }
            rr.a aVarR = ir.c.a().r();
            boolean zE = e();
            AdcPageFragment adcPageFragment = this.a;
            if (zE) {
                if (aVarR != null) {
                    aVarR.h(adcPageFragment.getContext(), adcPageFragment.getContext());
                }
            } else if (aVarR != null) {
                aVarR.h(adcPageFragment.getContext(), adcPageFragment);
            }
            Bundle arguments = adcPageFragment.getArguments();
            String string = arguments != null ? arguments.getString("manifestUrl") : null;
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            if (aVarR != null) {
                aVarR.c(adcPageFragment.getContext(), h0.b(new Pair("_h5url", string)));
            }
            if (aVarR != null) {
                aVarR.k(adcPageFragment.getContext());
            }
            com.aliexpress.adc.utils.d.i("==ut==", "onInVisible, " + adcPageFragment);
            h("pagedisappear");
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void onVisible(@Nullable le.a aVar) {
        AdcPageFragment adcPageFragment = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-565237741")) {
            iSurgeon.surgeon$dispatch("-565237741", new Object[]{this, aVar});
            return;
        }
        try {
            AdcPageFragment.e eVar = this.d;
            if (eVar != null) {
                eVar.a(true);
            }
            Bundle arguments = adcPageFragment.getArguments();
            String string = arguments != null ? arguments.getString("manifestUrl") : null;
            jq.c cVarA = a();
            jq.e eVarJ = cVarA != null ? cVarA.j() : null;
            rr.b bVarC = eVarJ != null ? eVarJ.c() : null;
            rr.a aVarR = ir.c.a().r();
            if (aVarR != null) {
                aVarR.b(adcPageFragment.getContext(), Uri.parse(string), bVarC, this.c);
            }
            if (bVarC != null && bVarC.d) {
                as.c pageView = adcPageFragment.getPageView();
                as.g webview = pageView != null ? pageView.getWebview() : null;
                JSONObject jSONObject = bVarC.e;
                if (webview != null && jSONObject != null) {
                    UserTrackApi.INSTANCE.g(webview, jSONObject);
                }
            }
            if (!TextUtils.isEmpty(string) && bVarC != null && aVarR != null) {
                h("pageappear");
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void onVisibleChanged(@Nullable le.a aVar, @NotNull VisibilityLifecycle.VisibleState visibleState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1736542794")) {
            iSurgeon.surgeon$dispatch("-1736542794", new Object[]{this, aVar, visibleState});
        } else {
            kotlin.jvm.internal.i.f(visibleState, "p1");
        }
    }
}
