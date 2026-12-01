package com.aliexpress.adc.adapter.webview;

import android.content.Context;
import android.view.View;
import android.webkit.WebSettings;
import com.alibaba.droid.ripper.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.adc.monitor.g;
import com.aliexpress.adc.utils.v;
import com.aliexpress.adc.webview.impl.system.BaseSystemWebview;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.inject.traffic.ITrafficDIService;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/adc/adapter/webview/AdcSystemWebview;", "Lcom/aliexpress/adc/webview/impl/system/BaseSystemWebview;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, "Lcom/aliexpress/adc/monitor/g;", "monitorManager", "Lkotlin/l;", "preloadInject", "(Ljava/lang/String;Lcom/aliexpress/adc/monitor/g;)V", "onAttachedToWindow", "()V", "Landroid/view/View;", "getWebview", "()Landroid/view/View;", "adc-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AdcSystemWebview extends BaseSystemWebview {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
    public AdcSystemWebview(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "479368749")) {
            iSurgeon.surgeon$dispatch("479368749", new Object[]{this});
            return;
        }
        String userAgentString = getSettings().getUserAgentString();
        getSettings().setUserAgentString(userAgentString != null ? userAgentString.concat(" PHA/1.0") : userAgentString);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1826478508")) {
            iSurgeon2.surgeon$dispatch("-1826478508", new Object[]{this});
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
        ITrafficDIService iTrafficDIService = (ITrafficDIService) c.getServiceInstance(ITrafficDIService.class);
        if (iTrafficDIService != null) {
            String ua = iTrafficDIService.getUA(this);
            i.e(ua, "service.getUA(this)");
            map.put("useragent", ua);
        }
        map.put("javascript", "true");
        map.put("zoomdensity", "medium");
        map.put("domstorage", "true");
        map.put("cachemode", ManifestProperty.FetchType.DEFAULT);
        map.put("appcache", "true");
        String path = getInnerContext().getCacheDir().getPath();
        i.e(path, "getInnerContext().cacheDir.path");
        map.put("appcachepath", path);
        settings.setMixedContentMode(0);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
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
    @Override // com.aliexpress.adc.webview.impl.system.BaseSystemWebview, as.i
    @NotNull
    public View getWebview() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1220397720") ? (View) iSurgeon.surgeon$dispatch("-1220397720", new Object[]{this}) : this;
    }

    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "466269819")) {
            iSurgeon.surgeon$dispatch("466269819", new Object[]{this});
        } else {
            super.onAttachedToWindow();
            addPerformance("adcWebviewAttachedTime", String.valueOf(v.a()), true);
        }
    }

    @Override // com.aliexpress.adc.webview.impl.system.BaseSystemWebview, as.g
    public void preloadInject(@Nullable String url, @Nullable g monitorManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "207025002")) {
            iSurgeon.surgeon$dispatch("207025002", new Object[]{this, url, monitorManager});
        } else {
            super.preloadInject(url, monitorManager);
        }
    }
}
