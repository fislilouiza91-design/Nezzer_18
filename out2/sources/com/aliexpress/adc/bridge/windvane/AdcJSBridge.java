package com.aliexpress.adc.bridge.windvane;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.webview.h;
import as.c;
import as.g;
import com.alibaba.aliexpress.painter.util.ImageRateUtil;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.JSBridgeV2;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.bridge.handlers.b;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.modle.AdcContainerType;
import com.aliexpress.adc.ui.model.bean.AdcAppInfoBean;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.j;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/adc/bridge/windvane/AdcJSBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "action", "Las/g;", IGlobalHouyiService.Constant.TYPE_WEBVIEW, "Lcom/aliexpress/adc/ui/model/bean/AdcAppInfoBean;", "appInfoBean", "Lkotlin/l;", "reportAndAnalyze", "(Ljava/lang/String;Las/g;Lcom/aliexpress/adc/ui/model/bean/AdcAppInfoBean;)V", "params", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callbckContext", InitSecurityBridge.BLANK_STRING, "execute", "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AdcJSBridge extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a implements b.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ WVCallBackContext a;

        public a(WVCallBackContext wVCallBackContext) {
            this.a = wVCallBackContext;
        }

        @Override // com.aliexpress.adc.bridge.handlers.b.a
        public final void a(@Nullable ADCErrorType aDCErrorType, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "941493805")) {
                iSurgeon.surgeon$dispatch("941493805", new Object[]{this, aDCErrorType, str});
                return;
            }
            i.f(str, "errorMessage");
            WVCallBackContext wVCallBackContext = this.a;
            if (wVCallBackContext != null) {
                wVCallBackContext.error();
            }
        }

        @Override // com.aliexpress.adc.bridge.handlers.b.a
        public final void onSuccess(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "788972972")) {
                iSurgeon.surgeon$dispatch("788972972", new Object[]{this, jSONObject});
                return;
            }
            WVCallBackContext wVCallBackContext = this.a;
            if (wVCallBackContext != null) {
                wVCallBackContext.success();
            }
        }
    }

    private final void reportAndAnalyze(String action, g webview, AdcAppInfoBean appInfoBean) {
        String strB;
        AdcContainerType mContainerType;
        String strName;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "301221954")) {
            iSurgeon.surgeon$dispatch("301221954", new Object[]{this, action, webview, appInfoBean});
            return;
        }
        if (!webview.isDestroied() && AdcConfigManager.a.e("enable_sample_js_error", true)) {
            if (ImageRateUtil.a(5) || j.a.f()) {
                String url = webview.getUrl();
                HashMap map = new HashMap();
                String str = InitSecurityBridge.BLANK_STRING;
                if (url == null) {
                    url = InitSecurityBridge.BLANK_STRING;
                }
                map.put(DialogData.ActionBtn.ACTION_URL, url);
                map.put("action", action);
                if (appInfoBean == null || (strB = nr.b.b(appInfoBean.isPageRebuild())) == null) {
                    strB = InitSecurityBridge.BLANK_STRING;
                }
                map.put("isRebuild", strB);
                if (appInfoBean != null && (mContainerType = appInfoBean.getMContainerType()) != null && (strName = mContainerType.name()) != null) {
                    str = strName;
                }
                map.put("containerType", str);
                com.aliexpress.adc.monitor.i.a.d(map);
            }
        }
    }

    public static /* synthetic */ void reportAndAnalyze$default(AdcJSBridge adcJSBridge, String str, g gVar, AdcAppInfoBean adcAppInfoBean, int i, Object obj) {
        if ((i & 4) != 0) {
            adcAppInfoBean = null;
        }
        adcJSBridge.reportAndAnalyze(str, gVar, adcAppInfoBean);
    }

    public boolean execute(@NotNull String action, @Nullable String params, @Nullable WVCallBackContext callbckContext) {
        c pageView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "885127868")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("885127868", new Object[]{this, action, params, callbckContext})).booleanValue();
        }
        i.f(action, "action");
        try {
            List listM = w.M(action, new String[]{"."}, 0, 6);
            if (listM.size() != 2) {
                listM = w.M(action, new String[]{"_"}, 0, 6);
            }
            h hVar = ((WVApiPlugin) this).mWebView;
            AdcAppInfoBean adcAppInfoBeanE = null;
            g gVar = hVar instanceof g ? (g) hVar : null;
            jq.c cVarA = (gVar == null || (pageView = gVar.getPageView()) == null) ? null : pageView.a();
            if (gVar != null) {
                if (cVarA != null) {
                    try {
                        adcAppInfoBeanE = cVarA.e();
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                }
                reportAndAnalyze(action, gVar, adcAppInfoBeanE);
            }
            Result.constructor-impl(l.a);
            if (listM.size() == 2 && gVar != null && cVarA != null) {
                String str = (String) listM.get(0);
                String str2 = (String) listM.get(1);
                vp.g gVar2 = new vp.g();
                JSONObject paramsToOptions = JSBridgeV2.parseParamsToOptions(params);
                gVar2.b = str;
                gVar2.c = str2;
                if (callbckContext != null) {
                    callbckContext.getToken();
                }
                gVar2.a = gVar;
                gVar2.d = paramsToOptions;
                a aVar = new a(callbckContext);
                gVar2.e = aVar;
                vp.a.a.c(aVar, cVarA, gVar2);
                return true;
            }
        } catch (Throwable th2) {
            Throwable thA = s6.a.a(th2);
            if (thA != null) {
                d.z("execute error:" + thA);
            }
        }
        return false;
    }
}
