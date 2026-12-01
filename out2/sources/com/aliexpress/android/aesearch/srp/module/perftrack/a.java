package com.aliexpress.android.aesearch.srp.module.perftrack;

import androidx.lifecycle.z0;
import com.ahe.android.hybridengine.AHEngine;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.page.SearchPageViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import f10.e;
import j00.c;
import j00.d;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c = "__perf_track__";
    public b d;

    @Nullable
    public SearchPageViewModel e;

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2074527559") ? (String) iSurgeon.surgeon$dispatch("-2074527559", new Object[]{this}) : this.c;
    }

    @Override // j00.c
    public final void f(@NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "130272275")) {
            iSurgeon.surgeon$dispatch("130272275", new Object[]{this, dVar});
            return;
        }
        this.d = (b) new z0(dVar.c(), new b.a()).a(b.class);
        this.e = (SearchPageViewModel) new z0(dVar.c()).a(SearchPageViewModel.class);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1386141077")) {
            iSurgeon2.surgeon$dispatch("-1386141077", new Object[]{this});
            return;
        }
        o("event_search_page_create", new l<Long, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.perftrack.PerfTrackModule$subscribePerfEvents$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Long) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable Long l) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-258290267")) {
                    iSurgeon3.surgeon$dispatch("-258290267", new Object[]{this, l});
                    return;
                }
                if (l != null) {
                    if (ky.b.a.b()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(ky.b.a("PerfTrack"));
                        sb.append(": ");
                        sb.append("pageCreate: " + l);
                        System.out.println((Object) sb.toString());
                    }
                    b bVar = this.this$0.d;
                    if (bVar != null) {
                        bVar.i1(l.longValue());
                    } else {
                        i.o("viewModel");
                        throw null;
                    }
                }
            }
        });
        n("event_search_request_start", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.perftrack.PerfTrackModule$subscribePerfEvents$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m541invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m541invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-2009086267")) {
                    iSurgeon3.surgeon$dispatch("-2009086267", new Object[]{this});
                    return;
                }
                if (ky.b.a.b()) {
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("PerfTrack", ": ", "requestStart: ", sb);
                    sbA.append(System.currentTimeMillis());
                    sb.append(sbA.toString());
                    System.out.println((Object) sb.toString());
                }
                b bVar = this.this$0.d;
                if (bVar == null) {
                    i.o("viewModel");
                    throw null;
                }
                bVar.j1();
                SearchPageViewModel searchPageViewModel = this.this$0.e;
                if (searchPageViewModel != null) {
                    int iZ0 = searchPageViewModel.Z0();
                    b bVar2 = this.this$0.d;
                    if (bVar2 == null) {
                        i.o("viewModel");
                        throw null;
                    }
                    bVar2.n1(iZ0);
                }
                b bVar3 = this.this$0.d;
                if (bVar3 == null) {
                    i.o("viewModel");
                    throw null;
                }
                if (bVar3.U0()) {
                    b bVar4 = this.this$0.d;
                    if (bVar4 != null) {
                        bVar4.e1();
                    } else {
                        i.o("viewModel");
                        throw null;
                    }
                }
            }
        });
        o("event_search_request_received", new l<f10.d, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.perftrack.PerfTrackModule$subscribePerfEvents$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((f10.d) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable f10.d dVar2) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "41069695")) {
                    iSurgeon3.surgeon$dispatch("41069695", new Object[]{this, dVar2});
                    return;
                }
                if (dVar2 == null) {
                    return;
                }
                if (ky.b.a.b()) {
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("PerfTrack", ": ", "requestReceived: traceId=", sb);
                    sbA.append(dVar2.b());
                    sb.append(sbA.toString());
                    System.out.println((Object) sb.toString());
                }
                b bVar = this.this$0.d;
                if (bVar == null) {
                    i.o("viewModel");
                    throw null;
                }
                if (bVar.U0()) {
                    b bVar2 = this.this$0.d;
                    if (bVar2 != null) {
                        bVar2.c1(dVar2.a(), dVar2.b());
                        return;
                    } else {
                        i.o("viewModel");
                        throw null;
                    }
                }
                b bVar3 = this.this$0.d;
                if (bVar3 != null) {
                    bVar3.P0(dVar2.b());
                } else {
                    i.o("viewModel");
                    throw null;
                }
            }
        });
        o("event_search_stream_chunk", new l<e, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.perftrack.PerfTrackModule$subscribePerfEvents$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((e) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable e eVar) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1842622915")) {
                    iSurgeon3.surgeon$dispatch("-1842622915", new Object[]{this, eVar});
                    return;
                }
                if (eVar == null) {
                    return;
                }
                if (ky.b.a.b()) {
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("PerfTrack", ": ", "streamChunk: traceId=", sb);
                    sbA.append(eVar.b());
                    sb.append(sbA.toString());
                    System.out.println((Object) sb.toString());
                }
                b bVar = this.this$0.d;
                if (bVar == null) {
                    i.o("viewModel");
                    throw null;
                }
                if (bVar.U0()) {
                    b bVar2 = this.this$0.d;
                    if (bVar2 != null) {
                        bVar2.f1(eVar.a(), eVar.b());
                        return;
                    } else {
                        i.o("viewModel");
                        throw null;
                    }
                }
                b bVar3 = this.this$0.d;
                if (bVar3 != null) {
                    bVar3.g1(eVar.b());
                } else {
                    i.o("viewModel");
                    throw null;
                }
            }
        });
        n("event_search_stream_finish", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.perftrack.PerfTrackModule$subscribePerfEvents$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m542invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m542invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1621838110")) {
                    iSurgeon3.surgeon$dispatch("-1621838110", new Object[]{this});
                    return;
                }
                if (ky.b.a.b()) {
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("PerfTrack", ": ", "streamFinish: ", sb);
                    sbA.append(System.currentTimeMillis());
                    sb.append(sbA.toString());
                    System.out.println((Object) sb.toString());
                }
                b bVar = this.this$0.d;
                if (bVar == null) {
                    i.o("viewModel");
                    throw null;
                }
                if (bVar.U0()) {
                    return;
                }
                b bVar2 = this.this$0.d;
                if (bVar2 != null) {
                    bVar2.S0();
                } else {
                    i.o("viewModel");
                    throw null;
                }
            }
        });
        o("event_search_data_received", new l<v00.c, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.perftrack.PerfTrackModule$subscribePerfEvents$6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((v00.c) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable v00.c cVar) {
                JSONObject jSONObject;
                fy.a aVarH1;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1874686306")) {
                    iSurgeon3.surgeon$dispatch("-1874686306", new Object[]{this, cVar});
                    return;
                }
                if (cVar == null) {
                    return;
                }
                if (ky.b.a.b()) {
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("PerfTrack", ": ", "dataReceived: ", sb);
                    sbA.append(System.currentTimeMillis());
                    sb.append(sbA.toString());
                    System.out.println((Object) sb.toString());
                }
                SearchPageViewModel searchPageViewModel = this.this$0.e;
                JSONObject jSONObjectF = (searchPageViewModel == null || (aVarH1 = searchPageViewModel.h1()) == null) ? null : aVarH1.f();
                String string = jSONObjectF != null ? jSONObjectF.getString("_cost") : null;
                String str = InitSecurityBridge.BLANK_STRING;
                if (string == null) {
                    string = InitSecurityBridge.BLANK_STRING;
                }
                String jSONString = (jSONObjectF == null || (jSONObject = jSONObjectF.getJSONObject("_cost_track")) == null) ? null : jSONObject.toJSONString();
                if (jSONString != null) {
                    str = jSONString;
                }
                b bVar = this.this$0.d;
                if (bVar != null) {
                    bVar.Y0(string, str);
                } else {
                    i.o("viewModel");
                    throw null;
                }
            }
        });
        o("event_waterfall_render_complete", new l<Long, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.perftrack.PerfTrackModule$subscribePerfEvents$7
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Long) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable Long l) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1786709537")) {
                    iSurgeon3.surgeon$dispatch("-1786709537", new Object[]{this, l});
                    return;
                }
                if (l != null) {
                    if (ky.b.a.b()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(ky.b.a("PerfTrack"));
                        sb.append(": ");
                        sb.append("waterfallRenderComplete: " + l);
                        System.out.println((Object) sb.toString());
                    }
                    b bVar = this.this$0.d;
                    if (bVar != null) {
                        bVar.d1(l.longValue());
                    } else {
                        i.o("viewModel");
                        throw null;
                    }
                }
            }
        });
        n("event_list_scroll_state_changed", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.perftrack.PerfTrackModule$subscribePerfEvents$8
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m543invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m543invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1234589953")) {
                    iSurgeon3.surgeon$dispatch("-1234589953", new Object[]{this});
                    return;
                }
                if (ky.b.a.b()) {
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("PerfTrack", ": ", "listScrollChanged: ", sb);
                    sbA.append(System.currentTimeMillis());
                    sb.append(sbA.toString());
                    System.out.println((Object) sb.toString());
                }
                b bVar = this.this$0.d;
                if (bVar != null) {
                    bVar.m1();
                } else {
                    i.o("viewModel");
                    throw null;
                }
            }
        });
        n("event_apm_interactive", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.perftrack.PerfTrackModule$subscribePerfEvents$9
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m544invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m544invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1105507234")) {
                    iSurgeon3.surgeon$dispatch("-1105507234", new Object[]{this});
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (ky.b.a.b()) {
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("PerfTrack", ": ", "apmInteractive: ", sb);
                    sbA.append(jCurrentTimeMillis);
                    sb.append(sbA.toString());
                    System.out.println((Object) sb.toString());
                }
                b bVar = this.this$0.d;
                if (bVar == null) {
                    i.o("viewModel");
                    throw null;
                }
                bVar.h1(jCurrentTimeMillis);
                AHEngine.e("detail", (j4.a) null);
            }
        });
        n("event_search_parse_start", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.perftrack.PerfTrackModule$subscribePerfEvents$10
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m537invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m537invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "301255298")) {
                    iSurgeon3.surgeon$dispatch("301255298", new Object[]{this});
                    return;
                }
                if (ky.b.a.b()) {
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("PerfTrack", ": ", "parseStart: ", sb);
                    sbA.append(System.currentTimeMillis());
                    sb.append(sbA.toString());
                    System.out.println((Object) sb.toString());
                }
                b bVar = this.this$0.d;
                if (bVar != null) {
                    bVar.b1();
                } else {
                    i.o("viewModel");
                    throw null;
                }
            }
        });
        n("event_search_parse_end", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.perftrack.PerfTrackModule$subscribePerfEvents$11
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m538invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m538invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "430338017")) {
                    iSurgeon3.surgeon$dispatch("430338017", new Object[]{this});
                    return;
                }
                if (ky.b.a.b()) {
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("PerfTrack", ": ", "parseEnd: ", sb);
                    sbA.append(System.currentTimeMillis());
                    sb.append(sbA.toString());
                    System.out.println((Object) sb.toString());
                }
                b bVar = this.this$0.d;
                if (bVar == null) {
                    i.o("viewModel");
                    throw null;
                }
                bVar.a1();
                b bVar2 = this.this$0.d;
                if (bVar2 == null) {
                    i.o("viewModel");
                    throw null;
                }
                if (bVar2.U0()) {
                    b bVar3 = this.this$0.d;
                    if (bVar3 != null) {
                        bVar3.X0();
                    } else {
                        i.o("viewModel");
                        throw null;
                    }
                }
            }
        });
        n("event_appbar_render_start", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.perftrack.PerfTrackModule$subscribePerfEvents$12
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m539invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m539invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "559420736")) {
                    iSurgeon3.surgeon$dispatch("559420736", new Object[]{this});
                    return;
                }
                if (ky.b.a.b()) {
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("PerfTrack", ": ", "appbarRenderStart: ", sb);
                    sbA.append(System.currentTimeMillis());
                    sb.append(sbA.toString());
                    System.out.println((Object) sb.toString());
                }
                b bVar = this.this$0.d;
                if (bVar != null) {
                    bVar.W0();
                } else {
                    i.o("viewModel");
                    throw null;
                }
            }
        });
        n("event_appbar_render_end", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.perftrack.PerfTrackModule$subscribePerfEvents$13
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m540invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m540invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "688503455")) {
                    iSurgeon3.surgeon$dispatch("688503455", new Object[]{this});
                    return;
                }
                if (ky.b.a.b()) {
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("PerfTrack", ": ", "appbarRenderEnd: ", sb);
                    sbA.append(System.currentTimeMillis());
                    sb.append(sbA.toString());
                    System.out.println((Object) sb.toString());
                }
                b bVar = this.this$0.d;
                if (bVar != null) {
                    bVar.V0();
                } else {
                    i.o("viewModel");
                    throw null;
                }
            }
        });
        o("event_ahe_image_load_complete", new l<f10.b, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.perftrack.PerfTrackModule$subscribePerfEvents$14
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((f10.b) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable f10.b bVar) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "132236305")) {
                    iSurgeon3.surgeon$dispatch("132236305", new Object[]{this, bVar});
                    return;
                }
                if (bVar == null) {
                    return;
                }
                b bVar2 = this.this$0.d;
                if (bVar2 != null) {
                    bVar2.Z0(bVar.c(), bVar.e(), bVar.a(), bVar.g(), bVar.b(), bVar.f(), bVar.d());
                } else {
                    i.o("viewModel");
                    throw null;
                }
            }
        });
    }

    @Override // j00.c
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110155332")) {
            iSurgeon.surgeon$dispatch("-1110155332", new Object[]{this});
        }
    }

    @Override // j00.c
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1593838464")) {
            iSurgeon.surgeon$dispatch("-1593838464", new Object[]{this});
            return;
        }
        b bVar = this.d;
        if (bVar != null) {
            bVar.m1();
        } else {
            i.o("viewModel");
            throw null;
        }
    }
}
