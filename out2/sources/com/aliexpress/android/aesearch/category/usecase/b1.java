package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final c0 a;

    @NotNull
    public final h b;

    public b1() {
        c0 c0Var = new c0(0);
        h hVar = new h();
        this.a = c0Var;
        this.b = hVar;
    }

    public static void a(final CategoryPreRequestManager$startPreloadRequest$1 categoryPreRequestManager$startPreloadRequest$1, b1 b1Var, gx.g gVar) {
        Set<Map.Entry> setEntrySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1505208158")) {
            iSurgeon.surgeon$dispatch("1505208158", new Object[]{categoryPreRequestManager$startPreloadRequest$1, b1Var, gVar});
            return;
        }
        kotlin.jvm.internal.i.f(b1Var, "this$0");
        Map mapE = null;
        if (!(gVar instanceof gx.g.b)) {
            categoryPreRequestManager$startPreloadRequest$1.invoke((Object) null, (Object) null);
            return;
        }
        hx.b bVarA = b1Var.b.a(((gx.g.b) gVar).a());
        final JSONObject jSONObjectG = bVarA.g();
        JSONObject jSONObjectB = bVarA.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1325117547")) {
            iSurgeon2.surgeon$dispatch("1325117547", new Object[]{b1Var, jSONObjectG, jSONObjectB, categoryPreRequestManager$startPreloadRequest$1});
            return;
        }
        String string = jSONObjectB != null ? jSONObjectB.getString("osf") : null;
        List<String> list = c0.b;
        d0 d0VarC = b1Var.a.c(string, null);
        if (!(d0VarC instanceof d0.b)) {
            categoryPreRequestManager$startPreloadRequest$1.invoke(jSONObjectG, (Object) null);
            return;
        }
        if (jSONObjectB != null && (setEntrySet = jSONObjectB.entrySet()) != null) {
            int iA = kotlin.collections.h0.a(kotlin.collections.s.m(setEntrySet));
            if (iA < 16) {
                iA = 16;
            }
            mapE = new LinkedHashMap(iA);
            for (Map.Entry entry : setEntrySet) {
                Pair pair = new Pair(entry.getKey(), entry.getValue().toString());
                mapE.put(pair.getFirst(), pair.getSecond());
            }
        }
        if (mapE == null) {
            mapE = kotlin.collections.i0.e();
        }
        new gx.e().c(new gx.f(7, kotlin.collections.i0.m(((d0.b) d0VarC).a(), mapE)), new gx.h() { // from class: com.aliexpress.android.aesearch.category.usecase.a1
            @Override // gx.h
            public final void c(gx.g gVar2) {
                b1.b(categoryPreRequestManager$startPreloadRequest$1, jSONObjectG, gVar2);
            }
        });
    }

    public static void b(CategoryPreRequestManager$startPreloadRequest$1 categoryPreRequestManager$startPreloadRequest$1, JSONObject jSONObject, gx.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1462808236")) {
            iSurgeon.surgeon$dispatch("1462808236", new Object[]{categoryPreRequestManager$startPreloadRequest$1, jSONObject, gVar});
        } else {
            gx.g.b bVar = gVar instanceof gx.g.b ? (gx.g.b) gVar : null;
            categoryPreRequestManager$startPreloadRequest$1.invoke(jSONObject, bVar != null ? bVar.a() : null);
        }
    }

    public final void c(@NotNull CategoryPreRequestManager$startPreloadRequest$1 categoryPreRequestManager$startPreloadRequest$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1139836747")) {
            iSurgeon.surgeon$dispatch("-1139836747", new Object[]{this, "Page_Category", InitSecurityBridge.BLANK_STRING, categoryPreRequestManager$startPreloadRequest$1});
            return;
        }
        d0 d0VarB = c0.b(this.a, "categoryPageMain", null, f.a.b(), null, 48);
        if (d0VarB instanceof d0.b) {
            new gx.e().c(new gx.f(7, ((d0.b) d0VarB).a()), new com.alibaba.global.payment.ui.viewholder2.l0(categoryPreRequestManager$startPreloadRequest$1, this));
        } else {
            categoryPreRequestManager$startPreloadRequest$1.invoke((Object) null, (Object) null);
        }
    }
}
