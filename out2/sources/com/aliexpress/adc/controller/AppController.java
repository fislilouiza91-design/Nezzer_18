package com.aliexpress.adc.controller;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestManager;
import com.aliexpress.adc.manifest.model.ManifestModel;
import com.aliexpress.adc.manifest.model.PageModel;
import com.aliexpress.adc.monitor.g;
import com.aliexpress.adc.monitor.i;
import com.aliexpress.adc.offlineresource.ResourceCacheInterceptor;
import com.aliexpress.adc.ui.base.BaseAdcAppFragment;
import com.aliexpress.adc.ui.model.bean.AdcAppInfoBean;
import com.aliexpress.adc.ui.model.mvvm.AdcAppViewModel;
import com.aliexpress.adc.utils.l;
import com.aliexpress.adc.utils.x;
import com.aliexpress.adc.utils.y;
import com.aliexpress.android.placeorder.types.DialogData;
import cr.b;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import jq.c;
import jq.d;
import jq.e;
import kotlin.Result;
import kotlin.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AppController implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;
    public final int b;
    public final boolean c;
    public final long d;

    @Nullable
    public Context e;

    @Nullable
    public BaseAdcAppFragment f;
    public boolean g;

    @NotNull
    public final e h;

    @NotNull
    public final JSONObject i;

    @Nullable
    public d j;

    @NotNull
    public final g k;

    @Nullable
    public b l;

    @Nullable
    public final l.b m;

    @NotNull
    public final Handler n;

    @NotNull
    public final kotlin.e o;

    public static final class a implements ManifestManager.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Uri b;

        public a(Uri uri) {
            this.b = uri;
        }

        @Override // com.aliexpress.adc.manifest.ManifestManager.b
        public final void a(@Nullable ManifestModel manifestModel) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1619574532")) {
                iSurgeon.surgeon$dispatch("-1619574532", new Object[]{this, manifestModel});
                return;
            }
            AppController appController = AppController.this;
            Uri uri = this.b;
            if (manifestModel != null) {
                try {
                    l.b bVarM = appController.m();
                    if (bVarM != null) {
                        bVarM.g("callback");
                    }
                    l.b bVarM2 = appController.m();
                    if (bVarM2 != null) {
                        bVarM2.g("parseUrl");
                    }
                    l.b bVarM3 = appController.m();
                    if (bVarM3 != null) {
                        bVarM3.g("processCacheHtml");
                    }
                    ManifestModel.processPagesLayout(manifestModel, uri);
                    l.b bVarM4 = appController.m();
                    if (bVarM4 != null) {
                        bVarM4.g("processPagesLayout");
                    }
                    AppController.l(appController, uri, manifestModel);
                    l.b bVarM5 = appController.m();
                    if (bVarM5 != null) {
                        bVarM5.g("onLoaded");
                    }
                    l.b bVarM6 = appController.m();
                    if (bVarM6 != null) {
                        bVarM6.d();
                    }
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
            }
            obj = Result.constructor-impl(kotlin.l.a);
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                i.a.b("AppController", th2);
            }
        }
    }

    public AppController(@NotNull String str, @Nullable Uri uri, int i, boolean z) {
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        this.a = str;
        this.b = i;
        this.c = z;
        this.i = new JSONObject(new ConcurrentHashMap());
        l.b bVarF = new l.b().f("appController");
        this.m = bVarF;
        this.n = new Handler(Looper.getMainLooper());
        this.o = f.b(new kv1.a<ResourceCacheInterceptor>() { // from class: com.aliexpress.adc.controller.AppController$resourceCacheInterceptor$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ResourceCacheInterceptor m16invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-479606699") ? (ResourceCacheInterceptor) iSurgeon.surgeon$dispatch("-479606699", new Object[]{this}) : new ResourceCacheInterceptor();
            }
        });
        this.d = jq.b.a.b(this);
        this.h = new e();
        g gVar = new g();
        this.k = gVar;
        uri = uri == null ? x.b(str) : uri;
        gVar.q(uri, str);
        if (bVarF != null) {
            bVarF.g("start");
        }
        ManifestManager.c.b().e(i, str, new a(uri));
    }

    public static final void l(AppController appController, Uri uri, ManifestModel manifestModel) {
        b bVar;
        appController.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "143688561")) {
            iSurgeon.surgeon$dispatch("143688561", new Object[]{appController, uri, manifestModel});
            return;
        }
        ArrayList<String> arrayList = manifestModel.offlineResources;
        if (arrayList != null && !arrayList.isEmpty()) {
            ResourceCacheInterceptor resourceCacheInterceptorN = appController.n();
            ArrayList<String> arrayList2 = manifestModel.offlineResources;
            kotlin.jvm.internal.i.e(arrayList2, "manifestModel.offlineResources");
            resourceCacheInterceptorN.d(arrayList2);
        }
        appController.n().e(er.a.a.j(uri), manifestModel.sandboxResourceConfigModel);
        PageModel firstPage = manifestModel.getFirstPage();
        e eVar = appController.h;
        eVar.f(firstPage);
        if (appController.l == null) {
            appController.l = new b(appController, uri, manifestModel);
        }
        if (appController.c && (bVar = appController.l) != null) {
            bVar.c();
        }
        d dVar = appController.j;
        if (dVar != null) {
            dVar.onPageLoad(eVar.b());
        }
        appController.k.f(manifestModel);
    }

    @Override // jq.c
    public final void a(@NotNull BaseAdcAppFragment baseAdcAppFragment, @Nullable d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1039216018")) {
            iSurgeon.surgeon$dispatch("-1039216018", new Object[]{this, baseAdcAppFragment, dVar});
            return;
        }
        this.e = baseAdcAppFragment.getContext();
        this.f = baseAdcAppFragment;
        e eVar = this.h;
        eVar.e(baseAdcAppFragment);
        if (eVar.b() == null) {
            this.j = dVar;
        } else if (dVar != null) {
            dVar.onPageLoad(eVar.b());
        }
    }

    @Override // jq.c
    @Nullable
    public final ManifestModel b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2080446647")) {
            return (ManifestModel) iSurgeon.surgeon$dispatch("2080446647", new Object[]{this});
        }
        return null;
    }

    @Override // jq.c
    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-840398027") ? ((Long) iSurgeon.surgeon$dispatch("-840398027", new Object[]{this})).longValue() : this.d;
    }

    @Override // jq.c
    @NotNull
    public final g d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1282665136") ? (g) iSurgeon.surgeon$dispatch("1282665136", new Object[]{this}) : this.k;
    }

    @Override // jq.c
    public final void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2057932332")) {
            iSurgeon.surgeon$dispatch("-2057932332", new Object[]{this});
        } else {
            if (this.g) {
                return;
            }
            this.g = true;
            this.n.removeCallbacksAndMessages(null);
            jq.b.a.c(this.d);
        }
    }

    @Override // jq.c
    @Nullable
    public final AdcAppInfoBean e() {
        BaseAdcAppFragment baseAdcAppFragment;
        AdcAppViewModel adcAppViewModel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "318520409")) {
            return (AdcAppInfoBean) iSurgeon.surgeon$dispatch("318520409", new Object[]{this});
        }
        Context context = this.e;
        if (context == null || !(context instanceof FragmentActivity) || (baseAdcAppFragment = this.f) == null || baseAdcAppFragment.isDetached() || (adcAppViewModel = (AdcAppViewModel) y.a(baseAdcAppFragment, AdcAppViewModel.class)) == null) {
            return null;
        }
        return adcAppViewModel.getMAppInfoBean();
    }

    @Override // jq.c
    @NotNull
    public final ResourceCacheInterceptor f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "627855982") ? (ResourceCacheInterceptor) iSurgeon.surgeon$dispatch("627855982", new Object[]{this}) : n();
    }

    @Override // jq.c
    @NotNull
    public JSONObject g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-217291578") ? (JSONObject) iSurgeon.surgeon$dispatch("-217291578", new Object[]{this}) : this.i;
    }

    @Override // jq.c
    @Nullable
    public final Context getContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1261973989") ? (Context) iSurgeon.surgeon$dispatch("-1261973989", new Object[]{this}) : this.e;
    }

    @Override // jq.c
    @NotNull
    public final Handler getHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-515948258") ? (Handler) iSurgeon.surgeon$dispatch("-515948258", new Object[]{this}) : this.n;
    }

    @Override // jq.c
    @Nullable
    public final b h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "662578707") ? (b) iSurgeon.surgeon$dispatch("662578707", new Object[]{this}) : this.l;
    }

    @Override // jq.c
    @NotNull
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-995155474") ? (String) iSurgeon.surgeon$dispatch("-995155474", new Object[]{this}) : this.a;
    }

    @Override // jq.c
    public final boolean isDisposed() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1413548145") ? ((Boolean) iSurgeon.surgeon$dispatch("1413548145", new Object[]{this})).booleanValue() : this.g;
    }

    @Override // jq.c
    @NotNull
    public final e j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1709676776") ? (e) iSurgeon.surgeon$dispatch("-1709676776", new Object[]{this}) : this.h;
    }

    @Override // jq.c
    public final int k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-220578532") ? ((Integer) iSurgeon.surgeon$dispatch("-220578532", new Object[]{this})).intValue() : this.b;
    }

    @Nullable
    public final l.b m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1764494473") ? (l.b) iSurgeon.surgeon$dispatch("-1764494473", new Object[]{this}) : this.m;
    }

    public final ResourceCacheInterceptor n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1302328779") ? (ResourceCacheInterceptor) iSurgeon.surgeon$dispatch("1302328779", new Object[]{this}) : (ResourceCacheInterceptor) this.o.getValue();
    }
}
