package com.aliexpress.adc.adapter.prerender;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.SnapshotApi;
import com.aliexpress.adc.manifest.ManifestManager;
import com.aliexpress.adc.utils.v;
import com.aliexpress.adc.utils.w;
import com.aliexpress.adc.utils.x;
import com.aliexpress.adc.webview.base.WebviewFetchType;
import com.aliexpress.adc.webview.base.prerender.PreRenderCallback;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nPreRenderManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreRenderManager.kt\ncom/aliexpress/adc/adapter/prerender/PreRenderManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,370:1\n1855#2,2:371\n*S KotlinDebug\n*F\n+ 1 PreRenderManager.kt\ncom/aliexpress/adc/adapter/prerender/PreRenderManager\n*L\n361#1:371,2\n*E\n"})
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    @NotNull
    public static final a b;

    @NotNull
    public static final o c;

    public static final class a extends AdcPreInitManager {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final boolean d = com.aliexpress.adc.config.d.d.c("enable_key_ignore_query_params", true);

        @Override // com.aliexpress.adc.adapter.prerender.AdcPreInitManager
        public final AdcUCPreRenderWebview b(MutableContextWrapper mutableContextWrapper) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-251070337")) {
                return (AdcUCPreRenderWebview) iSurgeon.surgeon$dispatch("-251070337", new Object[]{this, mutableContextWrapper});
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.aliexpress.adc.utils.d.p("createPrerender start");
            AdcUCPreRenderWebview adcUCPreRenderWebviewB = up.a.a.b(mutableContextWrapper);
            com.aliexpress.adc.utils.d.p("createPrerender cost: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
            return adcUCPreRenderWebviewB;
        }

        @Override // com.aliexpress.adc.adapter.prerender.AdcPreInitManager
        @NotNull
        public final String d(@NotNull String str) {
            String path;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1663815018")) {
                return (String) iSurgeon.surgeon$dispatch("-1663815018", new Object[]{this, str});
            }
            kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
            try {
                if (this.d && (path = Uri.parse(str).getPath()) != null && path.length() != 0) {
                    StringBuilder sb = new StringBuilder(path);
                    try {
                        sb.append("-" + tg0.e.q().g() + '-' + tg0.i.e().getAppLanguage() + '-' + bb0.b.j().getAppCurrencyCode());
                        Result.constructor-impl(sb);
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                    String string = sb.toString();
                    kotlin.jvm.internal.i.e(string, "cacheKeyBuilder.toString()");
                    com.aliexpress.adc.utils.d.p("getPreRenderCacheKey, cacheKey = ".concat(string));
                    return string;
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
            return w.a.c(str, kotlin.collections.r.i(new String[]{"spm", "adc_scenetype", "embed", SnapshotApi.NAME, "wh_html", "noUC", "adc_direct_ssr", "adc_strategy"}), false);
        }

        @Override // com.aliexpress.adc.adapter.prerender.AdcPreInitManager
        public final void e(@NotNull String str, @NotNull AEApp aEApp, @NotNull bs.a aVar, @Nullable LinkedHashMap linkedHashMap) {
            jq.c cVarA;
            boolean zBooleanValue = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-359086610")) {
                iSurgeon.surgeon$dispatch("-359086610", new Object[]{this, str, aEApp, aVar, linkedHashMap});
                return;
            }
            kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
            kotlin.jvm.internal.i.f(aEApp, "context");
            try {
                aVar.addJsBridge(vp.b.a.b(aVar), "__pha_bridge_engine__");
            } catch (Throwable th) {
                com.aliexpress.adc.utils.d.p(InitSecurityBridge.BLANK_STRING + th);
                g(aVar, "addBridgeError", "true");
            }
            tp.b bVar = new tp.b(aVar, aEApp);
            tp.a aVar2 = new tp.a();
            aVar2.g = aVar;
            if (aVar instanceof WVUCWebView) {
                WVUCWebView wVUCWebView = (WVUCWebView) aVar;
                wVUCWebView.setWebViewClient(bVar);
                wVUCWebView.setWebChromeClient(aVar2);
            }
            String str2 = (String) linkedHashMap.get("AppControllerInstanceId");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1275799111")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1275799111", new Object[]{this, str, aVar, str2})).booleanValue();
            } else if (str2 == null || (cVarA = jq.b.a.a(Long.parseLong(str2))) == null) {
                zBooleanValue = false;
            } else {
                int iK = cVarA.k();
                h(aVar, cVarA);
                qp.a.a.c(x.b(str), aVar, new c(iK, new e(aVar, str, this), this, aVar));
            }
            g(aVar, "opt", String.valueOf(zBooleanValue));
            if (zBooleanValue) {
                return;
            }
            com.aliexpress.adc.utils.d.p("[preRender] opt: false");
            h(aVar, null);
            try {
                if (com.aliexpress.adc.config.d.d.q()) {
                    com.aliexpress.adc.ssr.chunk.g.a aVar3 = com.aliexpress.adc.ssr.chunk.g.f;
                    Uri uri = Uri.parse(str);
                    kotlin.jvm.internal.i.e(uri, "parse(url)");
                    String strA = aVar3.a(er.a.m(uri));
                    if (strA == null || strA.length() == 0) {
                        com.aliexpress.adc.utils.d.p("not hit preRender cache");
                        aVar.loadUrl(str, null);
                    } else {
                        com.aliexpress.adc.utils.d.p("hit preRender cache");
                        aVar.injectJsEarly("adc.config.enablePreRenderRefresh=true;");
                        aVar.loadDataWithBaseURL(str, strA, "text/html", "utf-8", str);
                    }
                } else {
                    aVar.loadUrl(str, null);
                }
            } catch (Throwable th2) {
                com.aliexpress.adc.utils.d.k(th2);
            }
            g(aVar, "loadUrl", "true");
            j.f(16, str, "loadUrl", false);
        }

        public final void g(bs.a aVar, String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1671330907")) {
                iSurgeon.surgeon$dispatch("-1671330907", new Object[]{this, aVar, str, str2});
                return;
            }
            bs.c preRenderInfo = aVar.getPreRenderInfo();
            if (preRenderInfo != null) {
                preRenderInfo.c(str, str2);
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void h(bs.a aVar, jq.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-730543872")) {
                iSurgeon.surgeon$dispatch("-730543872", new Object[]{this, aVar, cVar});
                return;
            }
            try {
                vp.f fVarB = vp.b.a.b(aVar);
                if (cVar == null) {
                    return;
                }
                fVarB.bindAppController(cVar, aVar);
                aVar.addJsBridge(fVarB, "__pha_bridge_engine__");
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public static final class b implements PreRenderCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public long a;
        public boolean b;
        public final /* synthetic */ String c;

        public b(String str) {
            this.c = str;
        }

        @Override // com.aliexpress.adc.webview.base.prerender.PreRenderCallback
        public final boolean a(@NotNull String str, @NotNull PreRenderCallback.RenderStatusType renderStatusType) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2062914813") ? ((Boolean) iSurgeon.surgeon$dispatch("2062914813", new Object[]{this, str, renderStatusType})).booleanValue() : PreRenderCallback.a.d(this, str, renderStatusType);
        }

        @Override // com.aliexpress.adc.webview.base.prerender.PreRenderCallback
        public final void b(@NotNull PreRenderCallback.RenderStatusType renderStatusType, @Nullable HashMap map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-363739443")) {
                iSurgeon.surgeon$dispatch("-363739443", new Object[]{this, renderStatusType, map});
            } else {
                PreRenderCallback.a.a(this, renderStatusType, map);
            }
        }

        @Override // com.aliexpress.adc.webview.base.prerender.PreRenderCallback
        public final void c(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "378227265")) {
                iSurgeon.surgeon$dispatch("378227265", new Object[]{this, Long.valueOf(j)});
                return;
            }
            j jVar = j.a;
            String str = this.c;
            jVar.g(j, str);
            this.a = System.currentTimeMillis();
            com.aliexpress.adc.utils.d.p("onStart:  waitTime = " + j + " , url = " + str);
        }

        @Override // com.aliexpress.adc.webview.base.prerender.PreRenderCallback
        public final void d(@NotNull bs.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1067794658")) {
                iSurgeon.surgeon$dispatch("1067794658", new Object[]{this, cVar});
                return;
            }
            kotlin.jvm.internal.i.f(cVar, "info");
            if (this.b) {
                return;
            }
            this.b = true;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
            String str = this.c;
            cVar.c(DialogData.ActionBtn.ACTION_URL, str);
            cVar.c("costTime", String.valueOf(jCurrentTimeMillis));
            j.a.h(cVar);
            com.aliexpress.adc.utils.d.p("onRenderSuccess cost: " + jCurrentTimeMillis + " ms , renderUrl: " + str);
        }

        @Override // com.aliexpress.adc.webview.base.prerender.PreRenderCallback
        public final void e(@NotNull PreRenderCallback.RenderRequestType renderRequestType, @Nullable HashMap map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-635273013")) {
                iSurgeon.surgeon$dispatch("-635273013", new Object[]{this, renderRequestType, map});
            } else {
                PreRenderCallback.a.c(this, renderRequestType, map);
            }
        }

        public final void f(@NotNull String str, @NotNull PreRenderCallback.RenderStatusType renderStatusType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "771604224")) {
                iSurgeon.surgeon$dispatch("771604224", new Object[]{this, str, renderStatusType});
                return;
            }
            kotlin.jvm.internal.i.f(renderStatusType, "errorType");
            PreRenderCallback.a.b(this, str, renderStatusType);
            com.aliexpress.adc.utils.d.p("onPreRenderFailed:" + str + ' ' + renderStatusType);
        }

        public final void g(@Nullable HashMap map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "176849322")) {
                iSurgeon.surgeon$dispatch("176849322", new Object[]{this, map});
            } else {
                com.aliexpress.adc.utils.d.p("onPreRenderSuccess");
            }
        }

        public final void h(@NotNull String str, @Nullable HashMap map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1800732605")) {
                iSurgeon.surgeon$dispatch("-1800732605", new Object[]{this, str, map});
                return;
            }
            kotlin.jvm.internal.i.f(str, "msg");
            com.aliexpress.adc.utils.d.p("onRequestWarning " + str + ", param:" + map);
        }
    }

    static {
        a aVar = new a();
        b = aVar;
        c = new o(aVar);
    }

    public final boolean a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1522353080")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1522353080", new Object[]{this, str})).booleanValue();
        }
        if (str != null) {
            try {
                if (str.length() != 0) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    Iterator<T> it = (InstrumentAPI.support(iSurgeon2, "328205462") ? (List) iSurgeon2.surgeon$dispatch("328205462", new Object[]{a}) : com.aliexpress.adc.config.d.d.i("prerender_black_list")).iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        if (com.aliexpress.adc.utils.j.a.h((String) it.next(), str)) {
                            z = true;
                        }
                    }
                    return z;
                }
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        return false;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2079431129") ? ((Boolean) iSurgeon.surgeon$dispatch("2079431129", new Object[]{this})).booleanValue() : com.aliexpress.adc.config.d.d.c("enable_prerender", true);
    }

    public final boolean c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-112867066")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-112867066", new Object[]{this, str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, "activityId");
        try {
            if (!TextUtils.isEmpty(str)) {
                com.aliexpress.adc.config.d dVar = com.aliexpress.adc.config.d.d;
                if (dVar.c("enable_home_tab_prerender", true) && kotlin.text.w.u(dVar.h("prerender_activity_id", "300003448"), str, false)) {
                    com.aliexpress.adc.config.d.a aVarS = dVar.s();
                    if (aVarS != null) {
                        if (aVarS.c()) {
                            com.aliexpress.adc.utils.d.p("PreRenderManager overEndTime , activityId = ".concat(str));
                            return false;
                        }
                        if (aVarS.a()) {
                            com.aliexpress.adc.utils.d.p("PreRenderManager duringStartDelayTime , activityId = ".concat(str));
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return false;
        }
    }

    @Nullable
    public final as.g d(@NotNull Context context, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1724486805")) {
            return (as.g) iSurgeon.surgeon$dispatch("1724486805", new Object[]{this, context, str});
        }
        com.aliexpress.adc.ui.impl.c cVar = com.aliexpress.adc.ui.impl.c.a;
        cVar.a("getPreRender 1");
        if (!b()) {
            return null;
        }
        cVar.a("getPreRender 2");
        bs.a aVarC = b.c(context, str);
        if (aVarC == null) {
            return null;
        }
        cVar.a("getPreRender 3");
        JSONObject jSONObjectB = aVarC.getWvPerformance().b();
        if (jSONObjectB != null) {
            jSONObjectB.put("isPreRender", "true");
            String strValueOf = String.valueOf(v.a());
            jSONObjectB.put("preRenderAttached", strValueOf);
            jSONObjectB.put("fsp", strValueOf);
            jSONObjectB.put("fspTimestamp", strValueOf);
        }
        cVar.a("record prerender fsp");
        j.a.e(aVarC.getPreRenderInfo());
        aVarC.setWebviewFetchType(WebviewFetchType.PRE_RENDER);
        aVarC.getWebviewState().i();
        return aVarC;
    }

    public final boolean e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "49090062")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("49090062", new Object[]{this, str})).booleanValue();
        }
        if (b()) {
            return b.hasSuccessPreRender(str);
        }
        return false;
    }

    public final void f(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1588967598")) {
            iSurgeon.surgeon$dispatch("-1588967598", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        if (b()) {
            String strH = w.a.h(str, kotlin.collections.r.i(new String[]{"adc_scenetype", "embed"}));
            b bVar = new b(strH);
            JSONObject jSONObject = new JSONObject();
            if (er.a.a.s(strH)) {
                try {
                    Result.constructor-impl(jSONObject.put("AppControllerInstanceId", Long.valueOf(jq.a.b(ManifestManager.c.b().k(x.b(strH), null), strH).c())));
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
            c.b(new o.a(strH, bVar, jSONObject, System.currentTimeMillis()));
        }
    }
}
