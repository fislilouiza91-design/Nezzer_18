package kx;

import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.x0;
import com.ahe.jscore.sdk.context.AHEJSContextConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.ahe.handler.AHEAeSearchDispatchEventHandler;
import com.aliexpress.android.aesearch.common.ahe.handler.AHESearchUTEventHandler;
import com.aliexpress.android.aesearch.common.ahe.widget.AHEAEPlayerLayoutWidgetNodeV2;
import com.aliexpress.android.aesearch.common.ahe.widget.imageview.SearchImageWidgetNode;
import com.aliexpress.android.aesearch.srp.page.SearchResultFragment$createAHEEngine$1;
import com.aliexpress.component.ahe.event.AHEAeUTEventHandler;
import com.aliexpress.component.searchframework.natviejs.AHEAeSearchPopPrivacyEventHandler;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    public static x0 a(String str, AHEJSContextConfig aHEJSContextConfig, SearchResultFragment$createAHEEngine$1 searchResultFragment$createAHEEngine$1, int i) {
        if ((i & 2) != 0) {
            aHEJSContextConfig = null;
        }
        if ((i & 8) != 0) {
            searchResultFragment$createAHEEngine$1 = null;
        }
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "596671915")) {
            return (x0) iSurgeon.surgeon$dispatch("596671915", new Object[]{a, str, aHEJSContextConfig, null, searchResultFragment$createAHEEngine$1});
        }
        AHEEngineConfig.a aVarD = new AHEEngineConfig.a(str).k(true).d();
        if (aHEJSContextConfig != null) {
            aVarD.b(aHEJSContextConfig);
        }
        if (searchResultFragment$createAHEEngine$1 != null) {
            aVarD.c(new c(searchResultFragment$createAHEEngine$1));
        }
        x0 x0Var = new x0(aVarD.a());
        x0Var.n(AHEAeUTEventHandler.DX_EVENT_AEUT, new AHESearchUTEventHandler());
        x0Var.n(-821941596715202724L, new AHEAeSearchDispatchEventHandler());
        x0Var.n(AHEAeSearchPopPrivacyEventHandler.AHE_EVENT_AESEARCHPOPPRIVACY, new com.aliexpress.android.aesearch.common.ahe.handler.AHEAeSearchPopPrivacyEventHandler());
        x0Var.q(6256647637976761615L, new SearchImageWidgetNode.Builder());
        x0Var.q(AHEAEPlayerLayoutWidgetNodeV2.AHE_WIDGET_AEPLAYERLAYOUT, new AHEAEPlayerLayoutWidgetNodeV2.Builder());
        return x0Var;
    }
}
