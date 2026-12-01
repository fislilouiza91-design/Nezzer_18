package com.aliexpress.android.aesearch.srp.module.experiencetrack;

import androidx.lifecycle.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.page.SearchPageViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import j00.c;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v00.d;
import v00.e;
import v00.f;
import v00.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c = "experienceTrack";
    public b d;

    @Nullable
    public SearchPageViewModel e;

    public static final Map p(a aVar, SearchPageViewModel searchPageViewModel) {
        JSONObject jSONObjectE;
        String string;
        String string2;
        String string3;
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "620489257")) {
            return (Map) iSurgeon.surgeon$dispatch("620489257", new Object[]{aVar, searchPageViewModel});
        }
        fy.a aVarH1 = searchPageViewModel.h1();
        if (aVarH1 == null || (jSONObjectE = aVarH1.e()) == null) {
            return i0.e();
        }
        JSONObject jSONObject = jSONObjectE.getJSONObject("trace");
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("utLogMap") : null;
        MapBuilder mapBuilder = new MapBuilder();
        if (jSONObject2 != null && (string3 = jSONObject2.getString("query")) != null) {
        }
        if (jSONObject2 != null && (string2 = jSONObject2.getString("filter_by")) != null) {
        }
        String string4 = jSONObjectE.getString("searchResultType");
        if (string4 != null) {
        }
        String string5 = jSONObjectE.getString("researched");
        if (string5 != null) {
        }
        if (jSONObject2 != null && (string = jSONObject2.getString("query_from")) != null) {
        }
        String string6 = jSONObjectE.getString("finished");
        if (string6 != null) {
            mapBuilder.put("finished", string6);
        }
        return mapBuilder.build();
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [com.aliexpress.android.aesearch.srp.module.experiencetrack.ExperienceTrackModule$commitFailure$params$1] */
    public static final void q(final a aVar, d dVar) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "576881005")) {
            iSurgeon.surgeon$dispatch("576881005", new Object[]{aVar, dVar});
            return;
        }
        final SearchPageViewModel searchPageViewModel = aVar.e;
        if (searchPageViewModel == null) {
            return;
        }
        b bVar = aVar.d;
        if (bVar == null) {
            i.o("viewModel");
            throw null;
        }
        v00.a aVarP0 = bVar.P0(new v00.b(dVar.d(), dVar.c(), dVar.b(), new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.aesearch.srp.module.experiencetrack.ExperienceTrackModule$commitFailure$params$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final Map<String, String> invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-866085432") ? (Map) iSurgeon2.surgeon$dispatch("-866085432", new Object[]{this}) : a.p(this.this$0, searchPageViewModel);
            }
        }, dVar.b()));
        if (aVarP0 == null) {
            return;
        }
        try {
            f fVar = f.a;
            String strE = aVarP0.e();
            String strA = aVarP0.a();
            String strB = aVarP0.b();
            String strC = aVarP0.c();
            String strF = aVarP0.f();
            org.json.JSONObject jSONObject = new org.json.JSONObject(aVarP0.d());
            fVar.getClass();
            f.a(strE, strA, strB, strC, strF, jSONObject);
        } catch (Exception e) {
            qx.a.a.a("ProductList", "80001", "action track : " + e.getMessage(), null);
        }
        b bVar2 = aVar.d;
        if (bVar2 != null) {
            bVar2.V0();
        } else {
            i.o("viewModel");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.aliexpress.android.aesearch.srp.module.experiencetrack.ExperienceTrackModule$commitSuccess$params$1] */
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
    public static final void r(final a aVar) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2114819543")) {
            iSurgeon.surgeon$dispatch("-2114819543", new Object[]{aVar});
            return;
        }
        final SearchPageViewModel searchPageViewModel = aVar.e;
        if (searchPageViewModel == null) {
            return;
        }
        int iM1 = searchPageViewModel.m1();
        b bVar = aVar.d;
        if (bVar == 0) {
            i.o("viewModel");
            throw null;
        }
        f fVarS0 = bVar.S0(new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.aesearch.srp.module.experiencetrack.ExperienceTrackModule$commitSuccess$params$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final Map<String, String> invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "1988675073") ? (Map) iSurgeon2.surgeon$dispatch("1988675073", new Object[]{this}) : a.p(this.this$0, searchPageViewModel);
            }
        }, iM1);
        if (fVarS0 == null) {
            return;
        }
        try {
            f fVar = f.a;
            String strC = fVarS0.c();
            String strA = fVarS0.a();
            long jD = fVarS0.d();
            String strE = fVarS0.e();
            org.json.JSONObject jSONObject = new org.json.JSONObject(fVarS0.b());
            fVar.getClass();
            f.c(strC, strA, InitSecurityBridge.BLANK_STRING, strE, jSONObject, jD);
        } catch (Exception e) {
            qx.a.a.a("ProductList", "80001", "action track : " + e.getMessage(), null);
        }
        b bVar2 = aVar.d;
        if (bVar2 != null) {
            bVar2.V0();
        } else {
            i.o("viewModel");
            throw null;
        }
    }

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1001155141") ? (String) iSurgeon.surgeon$dispatch("-1001155141", new Object[]{this}) : this.c;
    }

    @Override // j00.c
    public final void f(@NotNull j00.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1545632081")) {
            iSurgeon.surgeon$dispatch("1545632081", new Object[]{this, dVar});
            return;
        }
        this.d = (b) new z0(dVar.c(), new b.a()).a(b.class);
        this.e = (SearchPageViewModel) new z0(dVar.c()).a(SearchPageViewModel.class);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1407359589")) {
            iSurgeon2.surgeon$dispatch("-1407359589", new Object[]{this});
            return;
        }
        o("event_search_request_start", new l<e, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.experiencetrack.ExperienceTrackModule$subscribeTrackEvents$1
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
                if (InstrumentAPI.support(iSurgeon3, "-345808107")) {
                    iSurgeon3.surgeon$dispatch("-345808107", new Object[]{this, eVar});
                    return;
                }
                if (eVar == null) {
                    return;
                }
                b bVar = this.this$0.d;
                if (bVar == null) {
                    i.o("viewModel");
                    throw null;
                }
                if (bVar.Y0()) {
                    b bVar2 = this.this$0.d;
                    if (bVar2 != null) {
                        bVar2.X0(new g(4080, eVar.c(), eVar.a(), eVar.b()));
                    } else {
                        i.o("viewModel");
                        throw null;
                    }
                }
            }
        });
        o("event_search_data_received", new l<v00.c, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.experiencetrack.ExperienceTrackModule$subscribeTrackEvents$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((v00.c) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable v00.c cVar) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "645283916")) {
                    iSurgeon3.surgeon$dispatch("645283916", new Object[]{this, cVar});
                    return;
                }
                if (cVar == null) {
                    return;
                }
                b bVar = this.this$0.d;
                if (bVar != null) {
                    bVar.X0(g.a(bVar.T0(), cVar.a(), cVar.b(), 0L, 0L, 0L, 3983));
                } else {
                    i.o("viewModel");
                    throw null;
                }
            }
        });
        o("event_waterfall_render_complete", new l<Long, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.experiencetrack.ExperienceTrackModule$subscribeTrackEvents$3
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
                if (InstrumentAPI.support(iSurgeon3, "546880781")) {
                    iSurgeon3.surgeon$dispatch("546880781", new Object[]{this, l});
                    return;
                }
                if (l != null) {
                    b bVar = this.this$0.d;
                    if (bVar == null) {
                        i.o("viewModel");
                        throw null;
                    }
                    g gVarT0 = bVar.T0();
                    b bVar2 = this.this$0.d;
                    if (bVar2 == null) {
                        i.o("viewModel");
                        throw null;
                    }
                    bVar.X0(g.a(gVarT0, 0L, null, Math.max(bVar2.T0().e(), l.longValue()), System.currentTimeMillis(), l.longValue(), 3199));
                    b bVar3 = this.this$0.d;
                    if (bVar3 == null) {
                        i.o("viewModel");
                        throw null;
                    }
                    if (bVar3.U0()) {
                        a.r(this.this$0);
                    }
                }
            }
        });
        o("event_search_request_error", new l<d, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.experiencetrack.ExperienceTrackModule$subscribeTrackEvents$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((d) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable d dVar2) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "129685656")) {
                    iSurgeon3.surgeon$dispatch("129685656", new Object[]{this, dVar2});
                } else {
                    if (dVar2 == null) {
                        return;
                    }
                    a.q(this.this$0, dVar2);
                }
            }
        });
    }

    @Override // j00.c
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "910665082")) {
            iSurgeon.surgeon$dispatch("910665082", new Object[]{this});
            return;
        }
        b bVar = this.d;
        if (bVar != null) {
            bVar.W0();
        } else {
            i.o("viewModel");
            throw null;
        }
    }
}
