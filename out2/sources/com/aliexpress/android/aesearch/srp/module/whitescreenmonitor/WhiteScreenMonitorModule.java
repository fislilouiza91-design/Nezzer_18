package com.aliexpress.android.aesearch.srp.module.whitescreenmonitor;

import androidx.lifecycle.z0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.types.ErrorClassification;
import com.aliexpress.android.aesearch.srp.page.SearchPageViewModel;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.framework.base.detect.WhiteScreenRecorder;
import j00.c;
import j00.d;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v00.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class WhiteScreenMonitorModule extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c = "whiteScreenMonitor";
    public a d;

    @Nullable
    public SearchPageViewModel e;

    public static final Map p(WhiteScreenMonitorModule whiteScreenMonitorModule, SearchPageViewModel searchPageViewModel) {
        JSONObject jSONObjectE;
        whiteScreenMonitorModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "977661903")) {
            return (Map) iSurgeon.surgeon$dispatch("977661903", new Object[]{whiteScreenMonitorModule, searchPageViewModel});
        }
        fy.a aVarH1 = searchPageViewModel.h1();
        if (aVarH1 == null || (jSONObjectE = aVarH1.e()) == null) {
            return i0.e();
        }
        JSONObject jSONObject = jSONObjectE.getJSONObject("trace");
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("utLogMap") : null;
        return i0.i(new Pair[]{new Pair("query", jSONObject2 != null ? jSONObject2.getString("query") : null), new Pair("query_from", jSONObject2 != null ? jSONObject2.getString("query_from") : null), new Pair("filter_by", jSONObject2 != null ? jSONObject2.getString("filter_by") : null), new Pair("searchResultType", jSONObjectE.getString("searchResultType")), new Pair("researched", jSONObjectE.getString("researched")), new Pair("finished", jSONObjectE.getString("finished"))});
    }

    public static final void q(WhiteScreenMonitorModule whiteScreenMonitorModule, WhiteScreenRecorder whiteScreenRecorder) {
        whiteScreenMonitorModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1615290605")) {
            iSurgeon.surgeon$dispatch("1615290605", new Object[]{whiteScreenMonitorModule, whiteScreenRecorder});
            return;
        }
        for (Map.Entry<String, String> entry : whiteScreenMonitorModule.s().entrySet()) {
            whiteScreenRecorder.k(entry.getKey(), entry.getValue());
        }
    }

    public static final boolean r(WhiteScreenMonitorModule whiteScreenMonitorModule, String str) {
        whiteScreenMonitorModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "716576375")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("716576375", new Object[]{whiteScreenMonitorModule, str})).booleanValue();
        }
        a aVar = whiteScreenMonitorModule.d;
        if (aVar == null) {
            i.o("viewModel");
            throw null;
        }
        if (!aVar.a1(str)) {
            return false;
        }
        WhiteScreenRecorder whiteScreenRecorderT = whiteScreenMonitorModule.t();
        if (whiteScreenRecorderT != null) {
            whiteScreenRecorderT.k("search_stage", str);
        }
        return true;
    }

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1910962657") ? (String) iSurgeon.surgeon$dispatch("1910962657", new Object[]{this}) : this.c;
    }

    @Override // j00.c
    public final void f(@NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1907587051")) {
            iSurgeon.surgeon$dispatch("1907587051", new Object[]{this, dVar});
            return;
        }
        this.d = (a) new z0(dVar.c(), new a.C0049a()).a(a.class);
        this.e = (SearchPageViewModel) new z0(dVar.c()).a(SearchPageViewModel.class);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1812981548")) {
            iSurgeon2.surgeon$dispatch("1812981548", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-451193102")) {
            iSurgeon3.surgeon$dispatch("-451193102", new Object[]{this});
        } else {
            o("event_search_request_start", new l<e, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.WhiteScreenMonitorModule$subscribeRequestStart$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((e) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable e eVar) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-36782846")) {
                        iSurgeon4.surgeon$dispatch("-36782846", new Object[]{this, eVar});
                        return;
                    }
                    if (eVar == null || i.a(eVar.a(), "ChangeFromNextPage")) {
                        return;
                    }
                    WhiteScreenMonitorModule whiteScreenMonitorModule = this.this$0;
                    try {
                        WhiteScreenRecorder whiteScreenRecorderT = whiteScreenMonitorModule.t();
                        if (whiteScreenRecorderT == null) {
                            return;
                        }
                        a aVar = whiteScreenMonitorModule.d;
                        if (aVar == null) {
                            i.o("viewModel");
                            throw null;
                        }
                        aVar.W0();
                        whiteScreenRecorderT.i(WhiteScreenRecorder.RequestStage.STAGE_START);
                        WhiteScreenMonitorModule.r(whiteScreenMonitorModule, "page_init");
                    } catch (Exception e) {
                        qx.a.a.a("ProductList", "80001", "white screen recorder: " + e.getMessage(), null);
                    }
                }
            });
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1899258022")) {
            iSurgeon4.surgeon$dispatch("-1899258022", new Object[]{this});
        } else {
            o("event_search_data_received", new l<v00.c, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.WhiteScreenMonitorModule$subscribeDataReceived$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((v00.c) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable v00.c cVar) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-603559422")) {
                        iSurgeon5.surgeon$dispatch("-603559422", new Object[]{this, cVar});
                        return;
                    }
                    if (cVar == null) {
                        return;
                    }
                    WhiteScreenMonitorModule whiteScreenMonitorModule = this.this$0;
                    try {
                        WhiteScreenRecorder whiteScreenRecorderT = whiteScreenMonitorModule.t();
                        if (whiteScreenRecorderT == null) {
                            return;
                        }
                        whiteScreenRecorderT.i(WhiteScreenRecorder.RequestStage.STAGE_SUCCESS);
                        WhiteScreenMonitorModule.r(whiteScreenMonitorModule, "request_success");
                        WhiteScreenMonitorModule.r(whiteScreenMonitorModule, "appbar_start");
                        if (cVar.c()) {
                            WhiteScreenMonitorModule.q(whiteScreenMonitorModule, whiteScreenRecorderT);
                            a aVar = whiteScreenMonitorModule.d;
                            if (aVar == null) {
                                i.o("viewModel");
                                throw null;
                            }
                            if (aVar.Z0()) {
                                whiteScreenRecorderT.g(1, "empty result (RenderData with NoResultFloor only)");
                            }
                            WhiteScreenMonitorModule.r(whiteScreenMonitorModule, "request_fail");
                        }
                    } catch (Exception e) {
                        qx.a.a.a("ProductList", "80001", "white screen recorder: " + e.getMessage(), null);
                    }
                }
            });
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-371875956")) {
            iSurgeon5.surgeon$dispatch("-371875956", new Object[]{this});
        } else {
            o("event_search_request_error", new l<v00.d, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.WhiteScreenMonitorModule$subscribeRequestError$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public /* synthetic */ class a {
                    public static final /* synthetic */ int[] a;

                    static {
                        int[] iArr = new int[ErrorClassification.values().length];
                        iArr[ErrorClassification.NETWORK.ordinal()] = 1;
                        iArr[ErrorClassification.EMPTY.ordinal()] = 2;
                        iArr[ErrorClassification.RENDER_ERROR.ordinal()] = 3;
                        a = iArr;
                    }
                }

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((v00.d) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable v00.d dVar2) {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "1590523970")) {
                        iSurgeon6.surgeon$dispatch("1590523970", new Object[]{this, dVar2});
                        return;
                    }
                    if (dVar2 == null) {
                        return;
                    }
                    WhiteScreenMonitorModule whiteScreenMonitorModule = this.this$0;
                    try {
                        WhiteScreenRecorder whiteScreenRecorderT = whiteScreenMonitorModule.t();
                        if (whiteScreenRecorderT == null) {
                            return;
                        }
                        whiteScreenRecorderT.i(WhiteScreenRecorder.RequestStage.STAGE_FAILED);
                        WhiteScreenMonitorModule.r(whiteScreenMonitorModule, "request_fail");
                        WhiteScreenMonitorModule.q(whiteScreenMonitorModule, whiteScreenRecorderT);
                        com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.a aVar = whiteScreenMonitorModule.d;
                        if (aVar == null) {
                            i.o("viewModel");
                            throw null;
                        }
                        int i = a.a[aVar.U0(dVar2.d(), dVar2.c()).ordinal()];
                        if (i == 1) {
                            whiteScreenRecorderT.h(dVar2.a() != 0 ? dVar2.a() : 3, dVar2.b());
                            return;
                        }
                        if (i == 2) {
                            com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.a aVar2 = whiteScreenMonitorModule.d;
                            if (aVar2 == null) {
                                i.o("viewModel");
                                throw null;
                            }
                            if (aVar2.Z0()) {
                                whiteScreenRecorderT.g(1, dVar2.b());
                                return;
                            }
                            return;
                        }
                        if (i != 3) {
                            return;
                        }
                        com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.a aVar3 = whiteScreenMonitorModule.d;
                        if (aVar3 == null) {
                            i.o("viewModel");
                            throw null;
                        }
                        if (aVar3.Z0()) {
                            whiteScreenRecorderT.g(11, dVar2.b());
                        }
                    } catch (Exception e) {
                        qx.a.a.a("ProductList", "80001", "white screen recorder: " + e.getMessage(), null);
                    }
                }
            });
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1290141160")) {
            iSurgeon6.surgeon$dispatch("-1290141160", new Object[]{this});
        } else {
            o("event_first_page_cells_count", new l<Integer, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.WhiteScreenMonitorModule$subscribeCellCount$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Integer) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable Integer num) {
                    ISurgeon iSurgeon7 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon7, "-2124685354")) {
                        iSurgeon7.surgeon$dispatch("-2124685354", new Object[]{this, num});
                        return;
                    }
                    if (num != null) {
                        WhiteScreenMonitorModule whiteScreenMonitorModule = this.this$0;
                        try {
                            a aVar = whiteScreenMonitorModule.d;
                            if (aVar == null) {
                                i.o("viewModel");
                                throw null;
                            }
                            aVar.X0(num.intValue());
                            WhiteScreenMonitorModule.r(whiteScreenMonitorModule, "waller_start");
                        } catch (Exception e) {
                            qx.a.a.a("ProductList", "80001", "white screen recorder: " + e.getMessage(), null);
                        }
                    }
                }
            });
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "73051578")) {
            iSurgeon7.surgeon$dispatch("73051578", new Object[]{this});
        } else {
            n("event_waterfall_render_complete", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.WhiteScreenMonitorModule$subscribeWaterfallComplete$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m564invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m564invoke() {
                    fy.a aVarH1;
                    ISurgeon iSurgeon8 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon8, "1186212643")) {
                        iSurgeon8.surgeon$dispatch("1186212643", new Object[]{this});
                        return;
                    }
                    WhiteScreenMonitorModule whiteScreenMonitorModule = this.this$0;
                    try {
                        WhiteScreenRecorder whiteScreenRecorderT = whiteScreenMonitorModule.t();
                        if (whiteScreenRecorderT != null && WhiteScreenMonitorModule.r(whiteScreenMonitorModule, "tti_complete")) {
                            a aVar = whiteScreenMonitorModule.d;
                            if (aVar == null) {
                                i.o("viewModel");
                                throw null;
                            }
                            if (aVar.Y0(aVar.V0())) {
                                a aVar2 = whiteScreenMonitorModule.d;
                                if (aVar2 == null) {
                                    i.o("viewModel");
                                    throw null;
                                }
                                if (aVar2.Z0()) {
                                    Map<String, String> mapS = whiteScreenMonitorModule.s();
                                    a aVar3 = whiteScreenMonitorModule.d;
                                    if (aVar3 == null) {
                                        i.o("viewModel");
                                        throw null;
                                    }
                                    whiteScreenRecorderT.g(2, aVar3.T0(mapS));
                                }
                            }
                            SearchPageViewModel searchPageViewModel = whiteScreenMonitorModule.e;
                            Map<String, AHETemplateItem> mapA = (searchPageViewModel == null || (aVarH1 = searchPageViewModel.h1()) == null) ? null : aVarH1.a();
                            if (mapA == null || mapA.isEmpty()) {
                                a aVar4 = whiteScreenMonitorModule.d;
                                if (aVar4 == null) {
                                    i.o("viewModel");
                                    throw null;
                                }
                                if (aVar4.Z0()) {
                                    Map<String, String> mapS2 = whiteScreenMonitorModule.s();
                                    a aVar5 = whiteScreenMonitorModule.d;
                                    if (aVar5 == null) {
                                        i.o("viewModel");
                                        throw null;
                                    }
                                    whiteScreenRecorderT.g(12, aVar5.T0(mapS2));
                                }
                            }
                            WhiteScreenMonitorModule.q(whiteScreenMonitorModule, whiteScreenRecorderT);
                            WhiteScreenMonitorModule.r(whiteScreenMonitorModule, "render_finish");
                        }
                    } catch (Exception e) {
                        qx.a.a.a("ProductList", "80001", "white screen recorder: " + e.getMessage(), null);
                    }
                }
            });
        }
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "-1745354111")) {
            iSurgeon8.surgeon$dispatch("-1745354111", new Object[]{this});
        } else {
            n("event_apm_interactive", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.WhiteScreenMonitorModule$subscribeApmInteractive$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m563invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m563invoke() {
                    ISurgeon iSurgeon9 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon9, "-197746996")) {
                        iSurgeon9.surgeon$dispatch("-197746996", new Object[]{this});
                        return;
                    }
                    WhiteScreenMonitorModule whiteScreenMonitorModule = this.this$0;
                    try {
                        WhiteScreenRecorder whiteScreenRecorderT = whiteScreenMonitorModule.t();
                        if (whiteScreenRecorderT == null) {
                            return;
                        }
                        WhiteScreenMonitorModule.r(whiteScreenMonitorModule, "apm_complete");
                        whiteScreenRecorderT.e();
                    } catch (Exception e) {
                        qx.a.a.a("ProductList", "80001", "white screen recorder: " + e.getMessage(), null);
                    }
                }
            });
        }
        ISurgeon iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "-173725854")) {
            iSurgeon9.surgeon$dispatch("-173725854", new Object[]{this});
        } else {
            o("event_card_render_failed", new l<u10.a, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.WhiteScreenMonitorModule$subscribeCardRenderFailed$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((u10.a) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable u10.a aVar) {
                    ISurgeon iSurgeon10 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon10, "1062153036")) {
                        iSurgeon10.surgeon$dispatch("1062153036", new Object[]{this, aVar});
                        return;
                    }
                    if (aVar != null && aVar.c() < 6) {
                        WhiteScreenMonitorModule whiteScreenMonitorModule = this.this$0;
                        try {
                            WhiteScreenRecorder whiteScreenRecorderT = whiteScreenMonitorModule.t();
                            if (whiteScreenRecorderT == null) {
                                return;
                            }
                            a aVar2 = whiteScreenMonitorModule.d;
                            if (aVar2 == null) {
                                i.o("viewModel");
                                throw null;
                            }
                            String strP0 = aVar2.P0(aVar.c(), aVar.b(), aVar.d(), aVar.a());
                            a aVar3 = whiteScreenMonitorModule.d;
                            if (aVar3 == null) {
                                i.o("viewModel");
                                throw null;
                            }
                            if (aVar3.Z0()) {
                                whiteScreenRecorderT.g(12, strP0);
                            }
                        } catch (Exception e) {
                            qx.a.a.a("ProductList", "80001", "white screen recorder: " + e.getMessage(), null);
                        }
                    }
                }
            });
        }
    }

    @Override // j00.c
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-232573548")) {
            iSurgeon.surgeon$dispatch("-232573548", new Object[]{this});
            return;
        }
        a aVar = this.d;
        if (aVar == null) {
            i.o("viewModel");
            throw null;
        }
        aVar.W0();
        this.e = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.WhiteScreenMonitorModule$buildContextMap$1] */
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
    public final Map<String, String> s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1909229609")) {
            return (Map) iSurgeon.surgeon$dispatch("1909229609", new Object[]{this});
        }
        final SearchPageViewModel searchPageViewModel = this.e;
        if (searchPageViewModel == null) {
            return i0.e();
        }
        a aVar = this.d;
        if (aVar != 0) {
            return aVar.S0(new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.WhiteScreenMonitorModule$buildContextMap$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @NotNull
                public final Map<String, String> invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "118321780") ? (Map) iSurgeon2.surgeon$dispatch("118321780", new Object[]{this}) : WhiteScreenMonitorModule.p(this.this$0, searchPageViewModel);
                }
            }, searchPageViewModel.i1());
        }
        i.o("viewModel");
        throw null;
    }

    public final WhiteScreenRecorder t() {
        AEBasicFragment aEBasicFragmentC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1181046373")) {
            return (WhiteScreenRecorder) iSurgeon.surgeon$dispatch("1181046373", new Object[]{this});
        }
        d dVarC = c();
        if (dVarC == null || (aEBasicFragmentC = dVarC.c()) == null) {
            return null;
        }
        return aEBasicFragmentC.getWhiteScreenRecorder();
    }
}
