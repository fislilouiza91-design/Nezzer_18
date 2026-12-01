package com.aliexpress.adc.module.impl;

import ag0.i;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.taobao.windvane.standardmodal.WVStandardEventCenter;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.adapter.prerender.s;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.aliexpress.adc.bridge.api.UserTrackApi;
import com.aliexpress.adc.cache.upr.UprManager;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.module.service.IAdcService;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.j;
import com.aliexpress.adc.utils.v;
import com.aliexpress.adc.utils.w;
import com.aliexpress.adc.utils.x;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.webview.SimpleWebViewFragment;
import com.aliexpress.module.webview.SimpleWebViewActivity;
import com.uc.webview.export.WebSettings;
import cr.e;
import dr.f;
import dr.g;
import ir.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.l;
import kotlin.ranges.h;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rq.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0019\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ9\u0010\u001c\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u000eJ!\u0010#\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b#\u0010\nJ!\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b%\u0010&J%\u0010*\u001a\u0004\u0018\u00010)2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b*\u0010+J%\u0010.\u001a\u00020\f2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040,2\u0006\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010/J%\u00101\u001a\u00020\f2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040,2\u0006\u00100\u001a\u00020\u0004H\u0016¢\u0006\u0004\b1\u0010/J\u0019\u00103\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u000102H\u0014¢\u0006\u0004\b3\u00104J;\u00109\u001a\u00020\f2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u00106\u001a\u0002052\b\u00107\u001a\u0004\u0018\u00010\u000f2\b\u00108\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b9\u0010:J\u001f\u0010=\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u000fH\u0016¢\u0006\u0004\b=\u0010>J#\u0010B\u001a\u00020\f2\b\u0010@\u001a\u0004\u0018\u00010?2\b\u0010A\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bB\u0010CJ#\u0010D\u001a\u00020\f2\b\u0010@\u001a\u0004\u0018\u00010?2\b\u0010A\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bD\u0010CJ#\u0010E\u001a\u00020\f2\b\u0010@\u001a\u0004\u0018\u00010?2\b\u0010A\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bE\u0010CR\u0014\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006I"}, d2 = {"Lcom/aliexpress/adc/module/impl/AdcServiceImpl;", "Lcom/aliexpress/adc/module/service/IAdcService;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "originUrl", "Lcom/alibaba/fastjson/JSONObject;", "extraParams", "Landroidx/fragment/app/Fragment;", "createFragment", "(Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)Landroidx/fragment/app/Fragment;", DialogData.ActionBtn.ACTION_URL, "Lkotlin/l;", PerformanceApi.METHOD_REPORT, "(Ljava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "isAdcContainer", "(Ljava/lang/String;)Z", "fragment", "getCurrentUrl", "(Landroidx/fragment/app/Fragment;)Ljava/lang/String;", "reload", "(Landroidx/fragment/app/Fragment;)Z", InitSecurityBridge.BLANK_STRING, "param", "setPreloadForHomeTab", "(Ljava/lang/String;Ljava/util/Map;)V", "sceneType", "startPreRender", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", InitSecurityBridge.BLANK_STRING, "expireTime", "dataPrefetchStart", "(Ljava/lang/String;Ljava/lang/Long;)V", "dataPrefetchClear", "getFragment", CategoryAheDispatchEventHandler.KEY_EVENT_NAME, "postGlobalEvent", "(Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "getAdcActivityIntent", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", InitSecurityBridge.BLANK_STRING, "urlList", "startPrefetchPages", "(Ljava/util/List;Ljava/lang/String;)V", "bizName", "startDownloadResource", "Landroid/app/Application;", "init", "(Landroid/app/Application;)V", InitSecurityBridge.BLANK_STRING, "heightRatio", "showTitle", "showClose", "openBottomSheet", "(Landroid/content/Context;Ljava/lang/String;FLjava/lang/Boolean;Ljava/lang/Boolean;)V", "key", "defaultValue", "getConfig", "(Ljava/lang/String;Z)Z", "Las/g;", "webView", "obj", "sendClickTrack", "(Las/g;Lcom/alibaba/fastjson/JSONObject;)V", "sendPageEnterTrack", "sendExposeTrack", "Lrq/d;", "homeEmbedSceneHelper", "Lrq/d;", "module-adc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AdcServiceImpl extends IAdcService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final d homeEmbedSceneHelper = new d();

    public static final class a implements xq.a.InterfaceC0230a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ JSONObject b;

        public a(JSONObject jSONObject) {
            this.b = jSONObject;
        }

        @Override // xq.a.InterfaceC0230a
        public final void a(@NotNull g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2119388996")) {
                iSurgeon.surgeon$dispatch("-2119388996", new Object[]{this, gVar});
            } else if (gVar.h()) {
                AdcServiceImpl.this.homeEmbedSceneHelper.h(gVar, this.b);
            }
        }
    }

    public static final class b implements xq.a.InterfaceC0230a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ JSONObject b;

        public b(JSONObject jSONObject) {
            this.b = jSONObject;
        }

        @Override // xq.a.InterfaceC0230a
        public final void a(@NotNull g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2099051621")) {
                iSurgeon.surgeon$dispatch("-2099051621", new Object[]{this, gVar});
            } else if (gVar.h()) {
                AdcServiceImpl.this.homeEmbedSceneHelper.h(gVar, this.b);
            }
        }
    }

    private final Fragment createFragment(String originUrl, JSONObject extraParams) {
        Fragment fragmentD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-699390334")) {
            return (Fragment) iSurgeon.surgeon$dispatch("-699390334", new Object[]{this, originUrl, extraParams});
        }
        try {
            Uri uriB = x.b(originUrl);
            pp.d.a.f();
            boolean zT = er.a.T(uriB);
            xq.a aVar = xq.a.a;
            if (zT && AdcConfigManager.a.l()) {
                Fragment fragmentD2 = aVar.d(uriB, extraParams, new a(extraParams));
                if (fragmentD2 != null) {
                    return fragmentD2;
                }
                Result.constructor-impl(l.a);
                report(originUrl);
                return new Fragment();
            }
            if (er.a.q(uriB) && (fragmentD = aVar.d(uriB, extraParams, new b(extraParams))) != null) {
                return fragmentD;
            }
            Uri uriE = dr.a.a.b(uriB, extraParams).e();
            SimpleWebViewFragment simpleWebViewFragment = new SimpleWebViewFragment();
            simpleWebViewFragment.b3(uriE.toString(), (String) null, (WebSettings.LayoutAlgorithm) null, (WebSettings.ZoomDensity) null);
            return simpleWebViewFragment;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static /* synthetic */ Fragment createFragment$default(AdcServiceImpl adcServiceImpl, String str, JSONObject jSONObject, int i, Object obj) {
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        return adcServiceImpl.createFragment(str, jSONObject);
    }

    private final void report(String url) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1772756580")) {
            iSurgeon.surgeon$dispatch("-1772756580", new Object[]{this, url});
        } else {
            com.aliexpress.adc.monitor.g.c.d(i.d(DialogData.ActionBtn.ACTION_URL, url, "message", "invalid url"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startPrefetchPages$lambda$3(List list, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1683469808")) {
            iSurgeon.surgeon$dispatch("-1683469808", new Object[]{list, str});
            return;
        }
        kotlin.jvm.internal.i.f(list, "$urlList");
        kotlin.jvm.internal.i.f(str, "$sceneType");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(w.a.b((String) it.next()));
        }
        if (j.a.f()) {
            com.aliexpress.adc.utils.d.e("AdcServiceImpl startPrefetchPages, urlList = " + list + " , filterUrlList = " + arrayList + ",  sceneType = " + str);
        }
        com.aliexpress.adc.prefetch.html.j.a.j(arrayList);
    }

    @Override // com.aliexpress.adc.module.service.IAdcService
    public void dataPrefetchClear(@NotNull String url) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-863027838")) {
            iSurgeon.surgeon$dispatch("-863027838", new Object[]{this, url});
            return;
        }
        kotlin.jvm.internal.i.f(url, DialogData.ActionBtn.ACTION_URL);
        e eVarC = c.a().c();
        if (eVarC != null) {
            eVarC.clearAll();
        }
    }

    @Override // com.aliexpress.adc.module.service.IAdcService
    public void dataPrefetchStart(@NotNull String url, @Nullable Long expireTime) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "470465740")) {
            iSurgeon.surgeon$dispatch("470465740", new Object[]{this, url, expireTime});
            return;
        }
        kotlin.jvm.internal.i.f(url, DialogData.ActionBtn.ACTION_URL);
        long jLongValue = expireTime != null ? expireTime.longValue() : AdcConfigManager.a.f(600, "default_prefetch_expire_time");
        e eVarC = c.a().c();
        if (eVarC != null) {
            eVarC.c(Long.valueOf(jLongValue), url);
        }
    }

    @Override // com.aliexpress.adc.module.service.IAdcService
    @Nullable
    public Intent getAdcActivityIntent(@Nullable Context context, @Nullable String url) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1095712402")) {
            return (Intent) iSurgeon.surgeon$dispatch("1095712402", new Object[]{this, context, url});
        }
        if (url != null && context != null) {
            try {
                Uri uriB = x.b(url);
                if (!er.a.q(uriB) && AdcConfigManager.a.k(uriB)) {
                    Intent intent = new Intent(context, (Class<?>) SimpleWebViewActivity.class);
                    intent.putExtra(DialogData.ActionBtn.ACTION_URL, url);
                    return intent;
                }
                wq.b.a.a();
                if (er.a.T(uriB)) {
                    AdcConfigManager adcConfigManager = AdcConfigManager.a;
                    if (adcConfigManager.l() || er.a.q(uriB)) {
                        Long lA = v.a();
                        f fVarD = dr.a.a.d(uriB, null);
                        xq.a aVar = xq.a.a;
                        kotlin.jvm.internal.i.e(lA, "startTime");
                        Intent intentB = aVar.b(context, fVarD, lA.longValue());
                        if ((context instanceof ke.f) && adcConfigManager.e("enable_add_spm_query", true)) {
                            ke.i.r(intentB, (ke.f) context);
                        }
                        return intentB;
                    }
                }
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        return null;
    }

    @Override // com.aliexpress.adc.module.service.IAdcService
    public boolean getConfig(@NotNull String key, boolean defaultValue) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "792189122")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("792189122", new Object[]{this, key, Boolean.valueOf(defaultValue)})).booleanValue();
        }
        kotlin.jvm.internal.i.f(key, "key");
        return AdcConfigManager.a.e(key, defaultValue);
    }

    @Override // com.aliexpress.adc.module.service.IAdcService
    @Nullable
    public String getCurrentUrl(@NotNull Fragment fragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1185944944")) {
            return (String) iSurgeon.surgeon$dispatch("-1185944944", new Object[]{this, fragment});
        }
        kotlin.jvm.internal.i.f(fragment, "fragment");
        if (fragment instanceof xr.b) {
            return ((xr.b) fragment).getCurrentUrl();
        }
        return null;
    }

    @Override // com.aliexpress.adc.module.service.IAdcService
    @NotNull
    public Fragment getFragment(@NotNull String url, @Nullable JSONObject extraParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-317841050")) {
            return (Fragment) iSurgeon.surgeon$dispatch("-317841050", new Object[]{this, url, extraParams});
        }
        kotlin.jvm.internal.i.f(url, DialogData.ActionBtn.ACTION_URL);
        if (extraParams != null && !extraParams.containsKey("sceneType") && extraParams.containsKey("tabName")) {
            extraParams.put("sceneType", "embed");
        }
        return createFragment(url, extraParams);
    }

    public void init(@Nullable Application context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2081680279")) {
            iSurgeon.surgeon$dispatch("-2081680279", new Object[]{this, context});
        }
    }

    @Override // com.aliexpress.adc.module.service.IAdcService
    public boolean isAdcContainer(@NotNull String url) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1701775319")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1701775319", new Object[]{this, url})).booleanValue();
        }
        kotlin.jvm.internal.i.f(url, DialogData.ActionBtn.ACTION_URL);
        try {
            return er.a.q(x.b(url));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return false;
        }
    }

    @Override // com.aliexpress.adc.module.service.IAdcService
    public void openBottomSheet(@NotNull Context context, @NotNull String url, float heightRatio, @Nullable Boolean showTitle, @Nullable Boolean showClose) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1514474808")) {
            iSurgeon.surgeon$dispatch("-1514474808", new Object[]{this, context, url, Float.valueOf(heightRatio), showTitle, showClose});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(url, DialogData.ActionBtn.ACTION_URL);
        try {
            Uri.Builder builderAppendQueryParameter = x.b(url).buildUpon().appendQueryParameter("adc_popup", "true").appendQueryParameter("adc_popup_ratio", String.valueOf(h.a(heightRatio, 1.0f)));
            if (showTitle != null) {
                builderAppendQueryParameter.appendQueryParameter("adc_popup_show_title", String.valueOf(showTitle.booleanValue()));
            }
            if (showClose != null) {
                builderAppendQueryParameter.appendQueryParameter("adc_popup_show_close", String.valueOf(showClose.booleanValue()));
            }
            wq.b.a.a();
            xq.a aVar = xq.a.a;
            Uri uriBuild = builderAppendQueryParameter.build();
            kotlin.jvm.internal.i.e(uriBuild, "builder.build()");
            Result.constructor-impl(Boolean.valueOf(aVar.c(context, uriBuild)));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.adc.module.service.IAdcService
    public void postGlobalEvent(@NotNull String eventName, @Nullable JSONObject param) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2066105497")) {
            iSurgeon.surgeon$dispatch("2066105497", new Object[]{this, eventName, param});
            return;
        }
        kotlin.jvm.internal.i.f(eventName, CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
        if (param == null) {
            WVStandardEventCenter.postNotificationToJS(eventName, new JSONObject().toJSONString());
        } else {
            WVStandardEventCenter.postNotificationToJS(eventName, param.toJSONString());
        }
    }

    @Override // com.aliexpress.adc.module.service.IAdcService
    public boolean reload(@NotNull Fragment fragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1717067465")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1717067465", new Object[]{this, fragment})).booleanValue();
        }
        kotlin.jvm.internal.i.f(fragment, "fragment");
        if (!(fragment instanceof xr.b)) {
            return false;
        }
        as.c pageView = ((xr.b) fragment).getPageView();
        if (pageView != null) {
            pageView.reload();
        }
        return true;
    }

    @Override // com.aliexpress.adc.module.service.IAdcService
    public void sendClickTrack(@Nullable as.g webView, @Nullable JSONObject obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196315520")) {
            iSurgeon.surgeon$dispatch("196315520", new Object[]{this, webView, obj});
        } else {
            UserTrackApi.INSTANCE.e(webView, obj);
        }
    }

    @Override // com.aliexpress.adc.module.service.IAdcService
    public void sendExposeTrack(@Nullable as.g webView, @Nullable JSONObject obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "871130550")) {
            iSurgeon.surgeon$dispatch("871130550", new Object[]{this, webView, obj});
        } else {
            UserTrackApi.INSTANCE.f(webView, obj);
        }
    }

    @Override // com.aliexpress.adc.module.service.IAdcService
    public void sendPageEnterTrack(@Nullable as.g webView, @Nullable JSONObject obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1352213599")) {
            iSurgeon.surgeon$dispatch("1352213599", new Object[]{this, webView, obj});
        } else {
            UserTrackApi.INSTANCE.g(webView, obj);
        }
    }

    @Override // com.aliexpress.adc.module.service.IAdcService
    public void setPreloadForHomeTab(@Nullable String url, @Nullable Map<String, String> param) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1377262903")) {
            iSurgeon.surgeon$dispatch("-1377262903", new Object[]{this, url, param});
            return;
        }
        try {
            com.aliexpress.adc.utils.d.c("HomeTabSceneHelper", "url = " + url);
            boolean zA = kotlin.jvm.internal.i.a(param != null ? param.get("isCache") : null, "true");
            if (param == null || (str = param.get("sceneType")) == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            new rq.e().b(url, str, Boolean.valueOf(zA));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.adc.module.service.IAdcService
    public void startDownloadResource(@NotNull List<String> urlList, @NotNull String bizName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1051727353")) {
            iSurgeon.surgeon$dispatch("-1051727353", new Object[]{this, urlList, bizName});
            return;
        }
        kotlin.jvm.internal.i.f(urlList, "urlList");
        kotlin.jvm.internal.i.f(bizName, "bizName");
        try {
            if (AdcConfigManager.a.e("enable_download_resource_for_biz", true)) {
                if (j.a.f()) {
                    com.aliexpress.adc.utils.d.c("UPRManager", "startDownloadResource, urlList = " + urlList + " , bizName = " + bizName);
                }
                if (!TextUtils.isEmpty(bizName) && !urlList.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (String str : urlList) {
                        if (t.l(str, ".js", false)) {
                            arrayList.add(str);
                        }
                        if (t.l(str, ".css", false)) {
                            arrayList2.add(str);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        UprManager.a.f(bizName, arrayList);
                    }
                    if (!arrayList2.isEmpty()) {
                        UprManager.a.f(bizName, arrayList2);
                    }
                }
                return;
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.adc.module.service.IAdcService
    public void startPreRender(@Nullable String url, @Nullable String sceneType, @Nullable Map<String, String> param) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1317920194")) {
            iSurgeon.surgeon$dispatch("1317920194", new Object[]{this, url, sceneType, param});
        } else {
            s.a.c(url, sceneType, param);
        }
    }

    @Override // com.aliexpress.adc.module.service.IAdcService
    public void startPrefetchPages(@NotNull List<String> urlList, @NotNull String sceneType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1572158358")) {
            iSurgeon.surgeon$dispatch("1572158358", new Object[]{this, urlList, sceneType});
            return;
        }
        kotlin.jvm.internal.i.f(urlList, "urlList");
        kotlin.jvm.internal.i.f(sceneType, "sceneType");
        TaskUtil.h(new com.aliexpress.component.ahe.view.c(urlList, sceneType, 4), "Adc#startPrefetchPages");
    }
}
