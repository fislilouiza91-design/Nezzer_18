package com.aliexpress.adc.webview.impl.page;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.n;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.g0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import as.c;
import as.g;
import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.error.ADCError;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.config.d;
import com.aliexpress.adc.manifest.model.PageModel;
import com.aliexpress.adc.sdk.monitor.ErrorCode;
import com.aliexpress.adc.ui.impl.page.AdcPageFragment;
import com.aliexpress.adc.ui.model.mvvm.AdcPageViewModel;
import com.aliexpress.adc.utils.j;
import com.aliexpress.adc.utils.x;
import com.aliexpress.adc.utils.y;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import cr.h;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xp.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/adc/webview/impl/page/AdcWebPageView;", "Las/c;", "Landroidx/lifecycle/w;", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdcWebPageView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdcWebPageView.kt\ncom/aliexpress/adc/webview/impl/page/AdcWebPageView\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,340:1\n215#2,2:341\n*S KotlinDebug\n*F\n+ 1 AdcWebPageView.kt\ncom/aliexpress/adc/webview/impl/page/AdcWebPageView\n*L\n312#1:341,2\n*E\n"})
public final class AdcWebPageView implements c, w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final g a;

    @NotNull
    public final jq.c b;

    @Nullable
    public AdcPageFragment c;

    @Nullable
    public PageModel d;

    @NotNull
    public final e e;

    @NotNull
    public final e f;

    public static final class a implements com.alibaba.aliexpress.masonry.track.visibility.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onInVisible(@Nullable le.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1900034336")) {
                iSurgeon.surgeon$dispatch("1900034336", new Object[]{this, aVar});
                return;
            }
            AdcWebPageView adcWebPageView = AdcWebPageView.this;
            adcWebPageView.c().onPause();
            try {
                if (adcWebPageView.c().getWebviewState().d() && d.d.q()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("pageUrl", adcWebPageView.getWebview().getUrl());
                    EventCenter.b().d(EventBean.build(EventType.build("adc_page_re_prerender_event", 267395088), jSONObject));
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        public final void onVisible(@Nullable le.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2090507803")) {
                iSurgeon.surgeon$dispatch("2090507803", new Object[]{this, aVar});
            } else {
                AdcWebPageView.this.c().onResume();
            }
        }

        public final void onVisibleChanged(@Nullable le.a aVar, @NotNull VisibilityLifecycle.VisibleState visibleState) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1323657042")) {
                iSurgeon.surgeon$dispatch("-1323657042", new Object[]{this, aVar, visibleState});
            } else {
                i.f(visibleState, "visibleState");
            }
        }
    }

    public AdcWebPageView(@NotNull g gVar, @NotNull jq.c cVar, @NotNull nr.a aVar) {
        Object obj;
        i.f(cVar, "mAppController");
        this.a = gVar;
        this.b = cVar;
        try {
            if (gVar.getWebviewState().e() && !gVar.getWebviewState().d()) {
                gVar.injectJsEarly(new b().a(cVar));
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.adc.monitor.i.a.b("AdcWebPageView", th2);
            com.aliexpress.adc.utils.d.k(th2);
        }
        this.e = f.b(new kv1.a<br.a>() { // from class: com.aliexpress.adc.webview.impl.page.AdcWebPageView$photoUploadHandler$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.adc.webview.impl.page.AdcWebPageView$photoUploadHandler$2$1] */
            /* JADX WARN: Type inference failed for: r2v2, types: [com.aliexpress.adc.webview.impl.page.AdcWebPageView$photoUploadHandler$2$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final br.a m54invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1976480987")) {
                    return (br.a) iSurgeon.surgeon$dispatch("-1976480987", new Object[]{this});
                }
                final AdcWebPageView adcWebPageView = this.this$0;
                br.a aVar2 = new br.a(new kv1.a<Activity>() { // from class: com.aliexpress.adc.webview.impl.page.AdcWebPageView$photoUploadHandler$2.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @Nullable
                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                    public final Activity m55invoke() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "890228135")) {
                            return (Activity) iSurgeon2.surgeon$dispatch("890228135", new Object[]{this});
                        }
                        AdcPageFragment adcPageFragment = adcWebPageView.c;
                        if (adcPageFragment != null) {
                            return adcPageFragment.getActivity();
                        }
                        return null;
                    }
                });
                final AdcWebPageView adcWebPageView2 = this.this$0;
                aVar2.h(new kv1.l<String, l>() { // from class: com.aliexpress.adc.webview.impl.page.AdcWebPageView$photoUploadHandler$2$2$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((String) obj2);
                        return l.a;
                    }

                    public final void invoke(@NotNull String str) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1849133149")) {
                            iSurgeon2.surgeon$dispatch("1849133149", new Object[]{this, str});
                        } else {
                            i.f(str, "jsCode");
                            adcWebPageView2.c().loadUrl("javascript:".concat(str), null);
                        }
                    }
                });
                return aVar2;
            }
        });
        this.f = f.b(new kv1.a<AdcWebPageView$onBackPressedCallback$2.a>() { // from class: com.aliexpress.adc.webview.impl.page.AdcWebPageView$onBackPressedCallback$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public static final class a extends n {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public final /* synthetic */ AdcWebPageView d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(AdcWebPageView adcWebPageView) {
                    super(true);
                    this.d = adcWebPageView;
                }

                public final void a() {
                    FragmentActivity activity;
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "150427445")) {
                        iSurgeon.surgeon$dispatch("150427445", new Object[]{this});
                        return;
                    }
                    AdcWebPageView adcWebPageView = this.d;
                    if (adcWebPageView.e()) {
                        c(true);
                        adcWebPageView.c().goBack();
                        return;
                    }
                    c(false);
                    AdcPageFragment adcPageFragment = adcWebPageView.c;
                    if (adcPageFragment == null || (activity = adcPageFragment.getActivity()) == null) {
                        return;
                    }
                    activity.onBackPressed();
                }
            }

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final a m53invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1587600450") ? (a) iSurgeon.surgeon$dispatch("1587600450", new Object[]{this}) : new a(this.this$0);
            }
        });
    }

    @Override // as.c
    @Nullable
    public final jq.c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "670063626") ? (jq.c) iSurgeon.surgeon$dispatch("670063626", new Object[]{this}) : this.b;
    }

    @Override // as.c
    @Nullable
    public final Fragment b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "68058595") ? (Fragment) iSurgeon.surgeon$dispatch("68058595", new Object[]{this}) : this.c;
    }

    @NotNull
    public final g c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1948593412") ? (g) iSurgeon.surgeon$dispatch("-1948593412", new Object[]{this}) : this.a;
    }

    public final void d(@Nullable String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1947269162")) {
            iSurgeon.surgeon$dispatch("1947269162", new Object[]{this, str, str2});
            return;
        }
        i.f(str2, DialogData.ActionBtn.ACTION_URL);
        int i = !TextUtils.isEmpty(str) ? 1 : 0;
        jq.c cVar = this.b;
        cVar.d().g(Integer.valueOf(i), AHEWrapperView.TEMPLATE);
        g gVar = this.a;
        if (gVar.getWebviewState().e()) {
            cVar.d().h("startLoadHtml");
            if (str == null || TextUtils.isEmpty(str)) {
                gVar.loadUrl(str2, null);
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1659740665")) {
                iSurgeon2.surgeon$dispatch("1659740665", new Object[]{this, str, str2});
                return;
            }
            if (gVar.isUCWeb()) {
                gVar.loadDataWithBaseURL(str2, str, "text/html", "utf-8", str2);
                return;
            }
            if (!AdcConfigManager.a.e("enable_temp_fix_for_csr", true)) {
                gVar.loadDataWithBaseURL(str2, str, "text/html", "utf-8", str2);
                return;
            }
            gVar.loadDataWithBaseURL(str2, t.r(str, "<head>", "<head>" + android.taobao.windvane.extra.uc.i.b("<script>", gVar.getInjectJS(), "</script>")), "text/html", "utf-8", str2);
        }
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "310107641") ? ((Boolean) iSurgeon.surgeon$dispatch("310107641", new Object[]{this})).booleanValue() : this.a.canGoBack();
    }

    public final void f(@Nullable Fragment fragment) {
        FragmentActivity activity;
        OnBackPressedDispatcher onBackPressedDispatcher;
        VisibilityLifecycle visibilityLifecycle;
        Lifecycle lifecycle;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "696381239")) {
            iSurgeon.surgeon$dispatch("696381239", new Object[]{this, fragment});
            return;
        }
        this.c = (AdcPageFragment) fragment;
        ISurgeon iSurgeon2 = $surgeonFlag;
        final boolean zBooleanValue = InstrumentAPI.support(iSurgeon2, "752086164") ? ((Boolean) iSurgeon2.surgeon$dispatch("752086164", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_move_webview_pause_to_invisible", true);
        if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.a(new w() { // from class: com.aliexpress.adc.webview.impl.page.AdcWebPageView$setFragment$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    Lifecycle lifecycle2;
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1815936273")) {
                        iSurgeon3.surgeon$dispatch("1815936273", new Object[]{this});
                        return;
                    }
                    AdcWebPageView adcWebPageView = this.a;
                    adcWebPageView.c().onDestroy();
                    AdcPageFragment adcPageFragment = adcWebPageView.c;
                    if (adcPageFragment == null || (lifecycle2 = adcPageFragment.getLifecycle()) == null) {
                        return;
                    }
                    lifecycle2.c(this);
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                public final void onPause() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-232135915")) {
                        iSurgeon3.surgeon$dispatch("-232135915", new Object[]{this});
                    } else {
                        if (zBooleanValue) {
                            return;
                        }
                        this.a.c().onPause();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1253459566")) {
                        iSurgeon3.surgeon$dispatch("-1253459566", new Object[]{this});
                    } else {
                        if (zBooleanValue) {
                            return;
                        }
                        this.a.c().onResume();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_START)
                public final void onStart() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-189031127")) {
                        iSurgeon3.surgeon$dispatch("-189031127", new Object[]{this});
                    } else {
                        this.a.c().onStart();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                public final void onStop() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-2071511011")) {
                        iSurgeon3.surgeon$dispatch("-2071511011", new Object[]{this});
                    } else {
                        this.a.c().onStop();
                    }
                }
            });
        }
        if (zBooleanValue) {
            tf0.b bVar = g0.b(fragment) ? (tf0.b) fragment : null;
            if (bVar != null && (visibilityLifecycle = bVar.getVisibilityLifecycle()) != null) {
                visibilityLifecycle.b(new a());
            }
        }
        if (AdcConfigManager.a.e("enable_temp_remove_back_press", false) && fragment != null && (activity = fragment.getActivity()) != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            onBackPressedDispatcher.a(fragment, InstrumentAPI.support(iSurgeon3, "-760125926") ? (AdcWebPageView$onBackPressedCallback$2.a) iSurgeon3.surgeon$dispatch("-760125926", new Object[]{this}) : (AdcWebPageView$onBackPressedCallback$2.a) this.f.getValue());
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1128985191")) {
            iSurgeon4.surgeon$dispatch("1128985191", new Object[]{this});
            return;
        }
        AdcPageFragment adcPageFragment = this.c;
        if (adcPageFragment != null && this.d == null) {
            AdcPageViewModel adcPageViewModel = (AdcPageViewModel) y.a(adcPageFragment, AdcPageViewModel.class);
            this.d = adcPageViewModel != null ? adcPageViewModel.getPageModel() : null;
        }
    }

    public final void g() {
        PageModel pageModel;
        AdcPageViewModel adcPageViewModel;
        String strD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-539029537")) {
            iSurgeon.surgeon$dispatch("-539029537", new Object[]{this});
            return;
        }
        if (this.a.getWebviewState().d()) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1998001388")) {
            pageModel = (PageModel) iSurgeon2.surgeon$dispatch("-1998001388", new Object[]{this});
        } else {
            pageModel = this.d;
            if (pageModel == null) {
                AdcPageFragment adcPageFragment = this.c;
                if (adcPageFragment == null || (adcPageViewModel = (AdcPageViewModel) y.a(adcPageFragment, AdcPageViewModel.class)) == null || (pageModel = adcPageViewModel.getPageModel()) == null) {
                    pageModel = null;
                } else {
                    this.d = pageModel;
                }
            }
        }
        if (pageModel == null) {
            return;
        }
        String url = pageModel.getUrl();
        if (url == null) {
            getWebview().addAdcError(new ADCError(ADCErrorType.CONFIG_ERROR, "loadUrl is null", ErrorCode.ERROR_CONTAINER_RUNTIME.getCode()));
            return;
        }
        cr.b bVarH = this.b.h();
        h hVarB = bVarH != null ? bVarH.b() : null;
        JSONObject jSONObject = pageModel.urlQueryParams;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1949519379")) {
            url = (String) iSurgeon3.surgeon$dispatch("1949519379", new Object[]{this, url, hVarB, jSONObject});
        } else if (jSONObject != null && hVarB != null) {
            Uri.Builder builderBuildUpon = x.b(url).buildUpon();
            JSONObject jSONObjectF = hVarB.f(jSONObject);
            if (jSONObjectF != null) {
                for (Map.Entry entry : jSONObjectF.entrySet()) {
                    Object value = entry.getValue();
                    if ((value instanceof String) && !TextUtils.isEmpty((CharSequence) value)) {
                        builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) value);
                    }
                }
                url = builderBuildUpon.build().toString();
                i.e(url, "builder.build().toString()");
            }
        }
        er.a aVar = er.a.a;
        if (aVar.x(url)) {
            d(null, url);
            return;
        }
        if (!aVar.w(url) || (strD = com.aliexpress.adc.prefetch.html.h.a.d(x.b(url))) == null || strD.length() == 0) {
            d(pageModel.html, url);
        } else {
            j.a.i();
            d(strD, url);
        }
    }

    @Override // as.c
    @NotNull
    public final View getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "955009048") ? (View) iSurgeon.surgeon$dispatch("955009048", new Object[]{this}) : this.a.getWebview();
    }

    @Override // as.c
    @NotNull
    public final g getWebview() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-453884107") ? (g) iSurgeon.surgeon$dispatch("-453884107", new Object[]{this}) : this.a;
    }

    @Override // as.c
    public final void onActivityResult(int i, int i2, @Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2057129205")) {
            iSurgeon.surgeon$dispatch("-2057129205", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        if (AdcConfigManager.a.e("enable_temp_photo_upload_handler", true)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "982559771") ? (br.a) iSurgeon2.surgeon$dispatch("982559771", new Object[]{this}) : (br.a) this.e.getValue()).e(i, i2, intent);
        }
        this.a.onActivityResult(i, i2, intent);
    }

    @Override // as.c
    public final void onConfigurationChange(@Nullable Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-902561370")) {
            iSurgeon.surgeon$dispatch("-902561370", new Object[]{this, configuration});
        } else {
            this.a.onConfigurationChange(configuration);
        }
    }

    @Override // as.c
    public final void onVisibilityChange(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-899072068")) {
            iSurgeon.surgeon$dispatch("-899072068", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.a.onVisibilityChange(z);
        }
    }

    @Override // as.c
    public final void reload() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "797540576")) {
            iSurgeon.surgeon$dispatch("797540576", new Object[]{this});
        } else {
            this.a.reload();
        }
    }
}
