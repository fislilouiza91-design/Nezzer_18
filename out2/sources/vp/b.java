package vp;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.JSBridgeForSystemWebview;
import com.aliexpress.adc.bridge.JSBridgePreRender;
import com.aliexpress.adc.bridge.JSBridgePreRenderV2;
import com.aliexpress.adc.bridge.JSBridgeV2;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.webview.impl.page.AdcWebPageView;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public final Object a(@NotNull as.g gVar, @NotNull AdcWebPageView adcWebPageView, @NotNull jq.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261294703")) {
            return iSurgeon.surgeon$dispatch("-1261294703", new Object[]{this, gVar, adcWebPageView, cVar});
        }
        i.f(cVar, "controller");
        return gVar.isUCWeb() ? new JSBridgeV2(cVar, adcWebPageView) : new JSBridgeForSystemWebview(cVar, adcWebPageView);
    }

    @NotNull
    public final f b(@NotNull as.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-996159746")) {
            return (f) iSurgeon.surgeon$dispatch("-996159746", new Object[]{this, gVar});
        }
        if (gVar.isUCWeb()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1650526801") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1650526801", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_use_uc_bridge", true)) {
                return new JSBridgePreRenderV2(gVar);
            }
        }
        return new JSBridgePreRender(gVar);
    }
}
