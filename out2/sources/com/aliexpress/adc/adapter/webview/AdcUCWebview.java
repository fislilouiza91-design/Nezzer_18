package com.aliexpress.adc.adapter.webview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Message;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.util.AttributeSet;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.bridge.error.ADCError;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.adc.sdk.monitor.ErrorCode;
import com.aliexpress.adc.ui.model.mvvm.AdcPageViewModel;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.v;
import com.aliexpress.adc.utils.x;
import com.aliexpress.adc.utils.y;
import com.aliexpress.adc.webview.impl.uc.BaseUCWebview;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.inject.traffic.ITrafficDIService;
import com.uc.webview.export.WebSettings;
import ir.f;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rp.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0004\u0010\rJ#\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0012H\u0016¢\u0006\u0004\b$\u0010 J#\u0010'\u001a\u00020\u00122\b\u0010%\u001a\u0004\u0018\u00010\u00162\b\u0010&\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/aliexpress/adc/adapter/webview/AdcUCWebview;", "Lcom/aliexpress/adc/webview/impl/uc/BaseUCWebview;", "Landroid/taobao/windvane/extra/uc/WVUCWebView$Builder;", "builder", "<init>", "(Landroid/taobao/windvane/extra/uc/WVUCWebView$Builder;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, "Lcom/aliexpress/adc/monitor/g;", "monitorManager", "Lkotlin/l;", "preloadInject", "(Ljava/lang/String;Lcom/aliexpress/adc/monitor/g;)V", "id", InitSecurityBridge.BLANK_STRING, AHEWrapperView.DATA, "onMessage", "(ILjava/lang/Object;)V", "Landroid/os/Message;", "msg", InitSecurityBridge.BLANK_STRING, "handleMessage", "(Landroid/os/Message;)Z", "onAttachedToWindow", "()V", "Landroid/view/View;", "getWebview", "()Landroid/view/View;", "onPause", "o", "interfaceName", "addJavascriptInterface", "(Ljava/lang/Object;Ljava/lang/String;)V", "adc-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class AdcUCWebview extends BaseUCWebview {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public long k;

    public static final class a implements g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ com.aliexpress.adc.monitor.g a;

        public a(com.aliexpress.adc.monitor.g gVar) {
            this.a = gVar;
        }

        @Override // rp.g
        public final void onResult(boolean z) {
            JSONObject jSONObjectK;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "870341464")) {
                iSurgeon.surgeon$dispatch("870341464", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            com.aliexpress.adc.monitor.g gVar = this.a;
            if (gVar == null || (jSONObjectK = gVar.k()) == null) {
                return;
            }
            jSONObjectK.put("hitUPRPreload", Boolean.valueOf(z));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdcUCWebview(@NotNull WVUCWebView.Builder builder) {
        super(builder);
        i.f(builder, "builder");
        c();
    }

    public void addJavascriptInterface(@Nullable Object o, @Nullable String interfaceName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1358422109")) {
            iSurgeon.surgeon$dispatch("-1358422109", new Object[]{this, o, interfaceName});
        } else {
            super.addJavascriptInterface(o, interfaceName);
        }
    }

    public final void c() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-524660692")) {
            iSurgeon.surgeon$dispatch("-524660692", new Object[]{this});
            return;
        }
        String userAgentString = getSettings().getUserAgentString();
        if (userAgentString != null) {
            userAgentString = userAgentString.concat(" PHA/1.0");
        }
        getSettings().setUserAgentString(userAgentString);
        try {
            d();
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            d.k(th2);
        }
    }

    @SuppressLint({"ObsoleteSdkInt"})
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "901598837")) {
            iSurgeon.surgeon$dispatch("901598837", new Object[]{this});
            return;
        }
        WebSettings settings = getSettings();
        if (settings == null) {
            return;
        }
        settings.setSavePassword(false);
        removeJavascriptInterface("searchBoxJavaBridge_");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        HashMap map = new HashMap();
        ITrafficDIService serviceInstance = c.getServiceInstance(ITrafficDIService.class);
        if (serviceInstance != null) {
            String ua2 = serviceInstance.getUA2(this);
            i.e(ua2, "service.getUA2(this)");
            map.put("useragent", ua2);
        }
        map.put("javascript", "true");
        map.put("zoomdensity", "medium");
        map.put("domstorage", "true");
        map.put("cachemode", ManifestProperty.FetchType.DEFAULT);
        map.put("appcache", "true");
        String path = getInnerContext().getCacheDir().getPath();
        i.e(path, "getInnerContext().cacheDir.path");
        map.put("appcachepath", path);
        me.a.a(this, map);
        settings.setMixedContentMode(0);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        if (AdcConfigManager.a.e("enable_temp_support_auto_play", true)) {
            settings.setMediaPlaybackRequiresUserGesture(false);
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
    @Override // com.aliexpress.adc.webview.impl.uc.BaseUCWebview, as.i
    @NotNull
    public View getWebview() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1823418841") ? (View) iSurgeon.surgeon$dispatch("-1823418841", new Object[]{this}) : this;
    }

    @Override // com.aliexpress.adc.webview.impl.uc.BaseUCWebview
    public boolean handleMessage(@NotNull Message msg) {
        Fragment fragmentB;
        AdcPageViewModel adcPageViewModel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "795183866")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("795183866", new Object[]{this, msg})).booleanValue();
        }
        i.f(msg, "msg");
        as.c pageView = getPageView();
        if (pageView != null && (fragmentB = pageView.b()) != null && (adcPageViewModel = (AdcPageViewModel) y.a(fragmentB, AdcPageViewModel.class)) != null) {
            switch (msg.what) {
                case SecExceptionCode.SEC_ERROR_DYN_ENC_INVALID_PARAM /* 401 */:
                    d.v("page load finish");
                    adcPageViewModel.setLoadingStatus(false);
                    if (this.k != 0 && System.currentTimeMillis() - this.k > OrderTotalData.PriceReminder.DEFAULT_DURATION_MS) {
                        adcPageViewModel.setErrorStatus(false);
                    }
                    break;
                case SecExceptionCode.SEC_ERROR_DYN_ENC_NO_MEMORY /* 402 */:
                    adcPageViewModel.setErrorStatus(true);
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "752335687")) {
                        iSurgeon2.surgeon$dispatch("752335687", new Object[]{this});
                    } else {
                        addAdcError(new ADCError(ADCErrorType.UI_ERROR, "ui error", ErrorCode.ERROR_OTHER_UI.getCode()));
                        addPerformance("loadUIError", "1", true);
                    }
                    this.k = System.currentTimeMillis();
                    return true;
                case SecExceptionCode.SEC_ERROR_DYN_ENC_GET_SYS_PROPERTIES_FAILED /* 403 */:
                    adcPageViewModel.setLoadingStatus(false);
                    return true;
                default:
                    return super.handleMessage(msg);
            }
        }
        return true;
    }

    @Override // com.aliexpress.adc.webview.impl.uc.BaseUCWebview
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "564685306")) {
            iSurgeon.surgeon$dispatch("564685306", new Object[]{this});
        } else {
            super.onAttachedToWindow();
            addPerformance("adcWebviewAttachedTime", String.valueOf(v.a()), true);
        }
    }

    public void onMessage(int id, @Nullable Object data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1007165253")) {
            iSurgeon.surgeon$dispatch("1007165253", new Object[]{this, Integer.valueOf(id), data});
            return;
        }
        try {
            Map map = data instanceof Map ? (Map) data : null;
            Object obj = map != null ? map.get(DialogData.ActionBtn.ACTION_URL) : null;
            String str = obj instanceof String ? (String) obj : null;
            Map map2 = data instanceof Map ? (Map) data : null;
            Object obj2 = map2 != null ? map2.get("cause") : null;
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            if (!er.a.t(str) || ((str2 == null || !w.u(str2, "500", false)) && ((str2 == null || !w.u(str2, "502", false)) && ((str2 == null || !w.u(str2, "503", false)) && ((str2 == null || !w.u(str2, "504", false)) && (str2 == null || !w.u(str2, "402", false))))))) {
                Result.constructor-impl(l.a);
                super.onMessage(id, data);
                return;
            }
            setVisibility(0);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.adc.webview.impl.uc.BaseUCWebview, as.g
    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397144395")) {
            iSurgeon.surgeon$dispatch("397144395", new Object[]{this});
            return;
        }
        super.onPause();
        f fVarS = ir.c.a().s();
        if (fVarS != null) {
            fVarS.a();
        }
    }

    @Override // com.aliexpress.adc.webview.impl.uc.BaseUCWebview, as.g
    public void preloadInject(@Nullable String url, @Nullable com.aliexpress.adc.monitor.g monitorManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-34595351")) {
            iSurgeon.surgeon$dispatch("-34595351", new Object[]{this, url, monitorManager});
            return;
        }
        super.preloadInject(url, monitorManager);
        if (url == null) {
            return;
        }
        try {
            qp.a.a.c(x.b(url), this, new a(monitorManager));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdcUCWebview(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        c();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdcUCWebview(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        c();
    }
}
