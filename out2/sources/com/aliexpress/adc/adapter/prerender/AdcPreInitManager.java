package com.aliexpress.adc.adapter.prerender;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.aliexpress.adc.utils.w;
import com.aliexpress.adc.webview.base.prerender.PreRenderCallback;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class AdcPreInitManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public final ArrayList b = new ArrayList();
    public final HashMap c = new HashMap();

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "519028578")) {
            iSurgeon.surgeon$dispatch("519028578", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.b.remove(str);
            this.a.remove(str);
        }
    }

    public abstract AdcUCPreRenderWebview b(@NonNull MutableContextWrapper mutableContextWrapper);

    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x014a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x014c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0154  */
    /* JADX WARN: Code duplicated, block: B:58:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0159  */
    /* JADX WARN: Code duplicated, block: B:60:0x015c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0182  */
    /* JADX WARN: Code duplicated, block: B:64:0x0187  */
    /* JADX WARN: Code duplicated, block: B:67:0x018d  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0131, please report this as an issue */
    public final bs.a c(Context context, String str) {
        String str2;
        boolean z;
        bs.a aVar;
        int i;
        boolean z2;
        int iB;
        PreRenderCallback preRenderCallback;
        PreRenderCallback.RenderStatusType renderStatusType;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "565657832")) {
            return (bs.a) iSurgeon.surgeon$dispatch("565657832", new Object[]{this, str, context});
        }
        ConcurrentHashMap concurrentHashMap = this.a;
        if (!concurrentHashMap.isEmpty()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "959754383")) {
                return (bs.a) iSurgeon2.surgeon$dispatch("959754383", new Object[]{this, str, context, null});
            }
            if (!str.isEmpty()) {
                com.aliexpress.adc.utils.d.p("getPreRender for url: ".concat(str));
                int iA = i0.b.a(str);
                if (iA != 0) {
                    com.aliexpress.adc.utils.d.p("Interceptors onEnter result = " + iA);
                    return null;
                }
                String strD = d(str);
                com.aliexpress.adc.utils.d.p("getPreRender realKey = " + strD);
                bs.a aVar2 = (bs.a) concurrentHashMap.get(strD);
                HashMap map = this.c;
                if (aVar2 == null) {
                    str2 = "PreRender.success";
                    z = false;
                    aVar = aVar2;
                    i = 2;
                } else if (aVar2.isPreRenderSuccess()) {
                    str2 = "PreRender.success";
                    z = false;
                    aVar = aVar2;
                    i = -1;
                } else {
                    com.aliexpress.adc.utils.d.p("PreRender is not Success");
                    PreRenderCallback preRenderCallback2 = (PreRenderCallback) map.get(strD);
                    if (preRenderCallback2 == null || !preRenderCallback2.a(str, PreRenderCallback.RenderStatusType.TYPE_NOT_READY)) {
                        aVar2 = null;
                        z = true;
                    } else {
                        aVar2.setPreRenderSuccess(true);
                        z = false;
                    }
                    str2 = "H5.preRenderDidNotReportSuccess";
                    aVar = aVar2;
                    i = 1;
                }
                if (aVar != null) {
                    if (aVar.getExpireTime() < System.currentTimeMillis()) {
                        aVar.evaluateJavaScript("adc.config.enablePreRenderRefresh=true;");
                    }
                    String str3 = TextUtils.isEmpty(null) ? str : null;
                    aVar.setRealUrl(str3);
                    com.aliexpress.adc.utils.d.p("hit pre render,key = [" + strD + "],url=[" + str + "],realUrl=[" + str3 + "]");
                } else {
                    if (!z) {
                        if (concurrentHashMap.isEmpty()) {
                            str2 = "PreRender.cacheEmpty";
                        } else {
                            str2 = "PreRender.urlNotEqual";
                            z2 = true;
                        }
                        iB = i0.b.b(str, aVar);
                        if (iB != 0) {
                            com.aliexpress.adc.utils.d.p("Interceptors onLeave result = " + iB);
                        }
                        preRenderCallback = (PreRenderCallback) map.get(strD);
                        if (preRenderCallback != null) {
                            if (aVar != null) {
                                a(strD);
                                renderStatusType = PreRenderCallback.RenderStatusType.TYPE_HIT;
                            } else if (z2) {
                                renderStatusType = PreRenderCallback.RenderStatusType.TYPE_SRC_NOT_EQUAL;
                            } else if (z) {
                                renderStatusType = PreRenderCallback.RenderStatusType.TYPE_NOT_READY;
                            } else {
                                renderStatusType = PreRenderCallback.RenderStatusType.TYPE_MISS;
                            }
                            map.remove(strD);
                            HashMap map2 = new HashMap(3);
                            map2.put("expireTimeout", String.valueOf(0L));
                            map2.put(DialogData.ActionBtn.ACTION_URL, str);
                            map2.put("reason", str2);
                            preRenderCallback.b(renderStatusType, map2);
                        } else {
                            a(strD);
                        }
                        if (aVar != null) {
                            aVar.setOuterContext(context);
                        }
                        j.f(Integer.valueOf(i), str, InitSecurityBridge.BLANK_STRING, aVar != null);
                        return aVar;
                    }
                    com.aliexpress.adc.utils.d.p("PreRender is not Success, should not return the cached webView");
                }
                z2 = false;
                iB = i0.b.b(str, aVar);
                if (iB != 0) {
                    com.aliexpress.adc.utils.d.p("Interceptors onLeave result = " + iB);
                }
                preRenderCallback = (PreRenderCallback) map.get(strD);
                if (preRenderCallback != null) {
                    if (aVar != null) {
                        a(strD);
                        renderStatusType = PreRenderCallback.RenderStatusType.TYPE_HIT;
                    } else if (z2) {
                        renderStatusType = PreRenderCallback.RenderStatusType.TYPE_SRC_NOT_EQUAL;
                    } else if (z) {
                        renderStatusType = PreRenderCallback.RenderStatusType.TYPE_NOT_READY;
                    } else {
                        renderStatusType = PreRenderCallback.RenderStatusType.TYPE_MISS;
                    }
                    map.remove(strD);
                    HashMap map3 = new HashMap(3);
                    map3.put("expireTimeout", String.valueOf(0L));
                    map3.put(DialogData.ActionBtn.ACTION_URL, str);
                    map3.put("reason", str2);
                    preRenderCallback.b(renderStatusType, map3);
                } else {
                    a(strD);
                }
                if (aVar != null) {
                    aVar.setOuterContext(context);
                }
                j.f(Integer.valueOf(i), str, InitSecurityBridge.BLANK_STRING, aVar != null);
                return aVar;
            }
        }
        return null;
    }

    public String d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "206228582") ? (String) iSurgeon.surgeon$dispatch("206228582", new Object[]{this, str}) : str;
    }

    public void e(@NonNull String str, @NonNull AEApp aEApp, @NonNull bs.a aVar, LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1236700642")) {
            iSurgeon.surgeon$dispatch("-1236700642", new Object[]{this, str, aEApp, aVar, linkedHashMap});
        } else {
            aVar.loadUrl(str, null);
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
    public final boolean f(String str, @NonNull AEApp aEApp, @NonNull PreRenderCallback preRenderCallback, LinkedHashMap linkedHashMap, long j) {
        String string;
        String str2;
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1380637463")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1380637463", new Object[]{this, str, aEApp, preRenderCallback, linkedHashMap, Long.valueOf(j)})).booleanValue();
        }
        if (str == null || str.isEmpty()) {
            j.f(10, PerformanceApi.METHOD_REPORT, "url null", false);
            return false;
        }
        String strD = d(str);
        com.aliexpress.adc.utils.d.p("triggerRender realKey = " + strD);
        ConcurrentHashMap concurrentHashMap = this.a;
        if (concurrentHashMap.containsKey(strD)) {
            preRenderCallback.e(PreRenderCallback.RenderRequestType.TYPE_ALREADY_IN_TASK, null);
            j.f(11, str, "already contains", false);
            return false;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1717429237")) {
            str2 = (String) iSurgeon2.surgeon$dispatch("-1717429237", new Object[]{this, str});
        } else {
            try {
                Uri uri = Uri.parse(str);
                ArrayList arrayList = new ArrayList();
                arrayList.add("_wv_preload");
                arrayList.add("adc_direct_ssr");
                arrayList.add("adc_strategy");
                HashMap map = new HashMap();
                map.put("_wv_preload", "true");
                map.put("adc_direct_ssr", "true");
                map.put("adc_strategy", "prerender");
                string = w.f(uri, arrayList, map).toString();
                try {
                    com.aliexpress.adc.utils.d.p("convertToPreRenderUrl result = " + string);
                } catch (Throwable th) {
                    th = th;
                    com.aliexpress.adc.utils.d.k(th);
                }
            } catch (Throwable th2) {
                th = th2;
                string = str;
            }
            str2 = string;
        }
        com.aliexpress.adc.utils.d.p("triggerRender() called with: key = [" + strD + "]");
        if (!b0.a.a().c()) {
            com.aliexpress.adc.utils.d.p("triggerRender() isUCSupport = false");
            j.f(12, str2, "uc not support", false);
        }
        StringBuilder sb = new StringBuilder("start");
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        ArrayList<String> arrayList3 = new ArrayList();
        int iE = com.aliexpress.adc.config.d.d.e(3, "pre_render_limit");
        if (size > iE) {
            int i = iE - 1;
            while (i < size) {
                if (i >= 0) {
                    String str4 = (String) arrayList2.get(i);
                    bs.a aVar = (bs.a) concurrentHashMap.get(str4);
                    if (aVar != null) {
                        aVar.destroy();
                    }
                    HashMap mapB = androidx.appcompat.widget.k.b("key", str4);
                    mapB.put("reason", "exceed maxsize:" + iE);
                    preRenderCallback.e(PreRenderCallback.RenderRequestType.EXCEED_MAX_SIZE, mapB);
                    arrayList3.add(str4);
                }
                i++;
                size = size;
            }
        }
        for (String str5 : arrayList3) {
            concurrentHashMap.remove(str5);
            arrayList2.remove(str5);
            sb.append("; remove key");
        }
        AdcUCPreRenderWebview adcUCPreRenderWebviewB = b(new MutableContextWrapper(aEApp));
        if (adcUCPreRenderWebviewB == null) {
            preRenderCallback.e(PreRenderCallback.RenderRequestType.TYPE_REQ_INIT_WEBVIEW_ERROR, null);
            j.f(13, str2, "new webview error", false);
            return false;
        }
        sb.append("; setCallback; injectJS");
        adcUCPreRenderWebviewB.setCallback(preRenderCallback);
        adcUCPreRenderWebviewB.preRenderInit(str);
        adcUCPreRenderWebviewB.setIsPreRender(true);
        if (linkedHashMap.containsKey("injectJs")) {
            String str6 = (String) linkedHashMap.get("injectJs");
            if (!TextUtils.isEmpty(str6)) {
                adcUCPreRenderWebviewB.injectJsEarly(str6);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1658085079")) {
            iSurgeon3.surgeon$dispatch("-1658085079", new Object[]{this, adcUCPreRenderWebviewB});
        } else if (com.aliexpress.adc.config.d.d.c("enable_prerender_refresh", false)) {
            adcUCPreRenderWebviewB.injectJsEarly("adc.config.enablePreRenderRefresh=true;");
        }
        sb.append("; setTimeout");
        long j2 = Long.MAX_VALUE;
        if (linkedHashMap.containsKey("timeout") && (str3 = (String) linkedHashMap.get("timeout")) != null && !TextUtils.isEmpty(str3)) {
            try {
                int i2 = Integer.parseInt(str3);
                long jCurrentTimeMillis = System.currentTimeMillis() + ((long) i2);
                try {
                    com.aliexpress.adc.utils.d.p("time=" + i2);
                } catch (Exception unused) {
                }
                j2 = jCurrentTimeMillis;
            } catch (Exception unused2) {
            }
        }
        adcUCPreRenderWebviewB.setExpireTime(j2);
        DisplayMetrics displayMetrics = aEApp.getResources().getDisplayMetrics();
        View view = adcUCPreRenderWebviewB.getView();
        view.setTop(0);
        view.setBottom(displayMetrics.heightPixels);
        view.setLeft(0);
        view.setRight(displayMetrics.widthPixels);
        view.measure(displayMetrics.widthPixels, displayMetrics.heightPixels);
        adcUCPreRenderWebviewB.injectJsEarly("javascript:window._wv_preload=true");
        adcUCPreRenderWebviewB.getPreRenderInfo().c(DialogData.ActionBtn.ACTION_URL, str);
        sb.append("; onStart; loadEnd; loadEnd");
        preRenderCallback.c(j);
        e(str2, aEApp, adcUCPreRenderWebviewB, linkedHashMap);
        concurrentHashMap.put(strD, adcUCPreRenderWebviewB);
        arrayList2.add(0, strD);
        this.c.put(strD, preRenderCallback);
        preRenderCallback.e(PreRenderCallback.RenderRequestType.TYPE_REQUEST_SUCCESS, null);
        j.f(15, str2, sb.toString(), false);
        return true;
    }

    @Keep
    public boolean hasSuccessPreRender(String str) {
        bs.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1130836371")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1130836371", new Object[]{this, str})).booleanValue();
        }
        ConcurrentHashMap concurrentHashMap = this.a;
        try {
            return (concurrentHashMap.isEmpty() || (aVar = (bs.a) concurrentHashMap.get(d(str))) == null || !aVar.isPreRenderSuccess()) ? false : true;
        } catch (Throwable unused) {
        }
    }
}
