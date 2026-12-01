package k8;

import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.AHEOptimizeConfig;
import com.ahe.android.hybridengine.x0;
import com.ahe.jscore.sdk.context.AHEJSContextConfig;
import com.alibaba.aliexpress.android.search.core.ahe.handler.AHEDataParserGetSearchDowngradeConfig;
import com.alibaba.aliexpress.android.search.core.ahe.handler.AHESearchUTEventHandler;
import com.alibaba.aliexpress.android.search.util.ahe.AHEAeSearchDispatchEventHandler;
import com.alibaba.aliexpress.android.search.util.ahe.AHEDataParserGetHomeDowngradeConfig;
import com.alibaba.aliexpress.android.search.util.ahe.AHESearchFilterProperty;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.ahe.widget.AHEAEPlayerLayoutWidgetNodeV2;
import com.aliexpress.android.aesearch.common.ahe.widget.imageview.SearchImageWidgetNode;
import com.aliexpress.component.searchframework.natviejs.AHEAeSearchPopPrivacyEventHandler;
import java.util.HashSet;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f14397a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static /* synthetic */ x0 b(a aVar, boolean z10, int i10) {
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            return aVar.a(z10);
        }

        @NotNull
        public final x0 a(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            AHEOptimizeConfig aHEOptimizeConfigA = null;
            if (InstrumentAPI.support(iSurgeon, "-260555377")) {
                return (x0) iSurgeon.surgeon$dispatch("-260555377", new Object[]{this, "search", Boolean.valueOf(z10), null});
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "212003001")) {
                return (x0) iSurgeon2.surgeon$dispatch("212003001", new Object[]{this, "search", Boolean.valueOf(z10), Boolean.TRUE, null});
            }
            k8.a aVar = new k8.a();
            za.b bVar = za.b.f17439a;
            boolean zJ = bVar.j();
            if (z10 && zJ) {
                HashSet hashSet = new HashSet();
                hashSet.add("ahe_app_us_local_card");
                if (bVar.i()) {
                    hashSet.add("ahe_app_rcmd_new_card");
                }
                aHEOptimizeConfigA = new AHEOptimizeConfig.a().b().c(hashSet).a();
            }
            x0 x0Var = new x0(new AHEEngineConfig.a("search").k(true).h(aHEOptimizeConfigA).d().c(aVar).b(new AHEJSContextConfig.Builder().registerJSModule(AHESearchFilterProperty.class).build()).e(bVar.n()).a());
            x0Var.n(AHEAeSearchDispatchEventHandler.AHE_EVENT_AESEARCHDISPATCH, new AHEAeSearchDispatchEventHandler());
            x0Var.n(AHESearchUTEventHandler.AHE_EVENT_AEUT, new AHESearchUTEventHandler());
            x0Var.n(3389151612771279419L, new AHEAeSearchPopPrivacyEventHandler());
            x0Var.m(AHEDataParserGetHomeDowngradeConfig.AHE_PARSER_GETHOMEDOWNGRADECONFIG, new AHEDataParserGetHomeDowngradeConfig());
            x0Var.m(AHEDataParserGetSearchDowngradeConfig.AHE_PARSER_GETSEARCHDOWNGRADECONFIG, new AHEDataParserGetSearchDowngradeConfig());
            x0Var.q(6256647637976761615L, new SearchImageWidgetNode.Builder());
            x0Var.q(-2408717702002763649L, new AHEAEPlayerLayoutWidgetNodeV2.Builder());
            return x0Var;
        }

        @NotNull
        public final x0 c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1461422688") ? (x0) iSurgeon.surgeon$dispatch("-1461422688", new Object[]{this}) : b(this, false, 6);
        }
    }
}
