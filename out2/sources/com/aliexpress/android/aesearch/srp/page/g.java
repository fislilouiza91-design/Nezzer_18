package com.aliexpress.android.aesearch.srp.page;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z10.l;
import z10.n;
import z10.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final l a;

    @Nullable
    public final kx.b b;

    @Nullable
    public final SearchResultFragment.AnonymousClass1 d;

    @Nullable
    public final SearchResultFragment.AnonymousClass2 e;

    @Nullable
    public final SearchResultFragment.AnonymousClass3 f;

    @Nullable
    public final SearchResultFragment.AnonymousClass4 g;

    @Nullable
    public final SearchResultFragment.AnonymousClass5 h;

    @NotNull
    public final String c = "ProductList";

    @NotNull
    public final a20.d i = new a20.d();

    public interface a {
        void a(@NotNull a20.c cVar);
    }

    public g(l lVar, kx.b bVar, SearchResultFragment.AnonymousClass1 anonymousClass1, SearchResultFragment.AnonymousClass2 anonymousClass2, SearchResultFragment.AnonymousClass3 anonymousClass3, SearchResultFragment.AnonymousClass4 anonymousClass4, SearchResultFragment.AnonymousClass5 anonymousClass5) {
        this.a = lVar;
        this.b = bVar;
        this.d = anonymousClass1;
        this.e = anonymousClass2;
        this.f = anonymousClass3;
        this.g = anonymousClass4;
        this.h = anonymousClass5;
        lVar.d(new f(this));
    }

    public static void a(g gVar, a aVar, n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-225114534")) {
            iSurgeon.surgeon$dispatch("-225114534", new Object[]{gVar, aVar, nVar});
            return;
        }
        kotlin.jvm.internal.i.f(gVar, "this$0");
        kotlin.jvm.internal.i.f(nVar, "result");
        if (!(nVar instanceof n.b)) {
            if (nVar instanceof n.a) {
                aVar.a(new a20.c(new LinkedHashMap(), EmptyList.INSTANCE, new LinkedHashMap(), null, null, a20.b.e.a(((n.a) nVar).a())));
                return;
            }
            return;
        }
        SearchResultFragment.AnonymousClass3 anonymousClass3 = gVar.f;
        if (anonymousClass3 != null) {
            n.b bVar = (n.b) nVar;
            anonymousClass3.invoke(bVar.b(), bVar.c());
        }
        n.b bVar2 = (n.b) nVar;
        a20.c cVarE = gVar.e(bVar2.a());
        if (cVarE == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            aVar.a(InstrumentAPI.support(iSurgeon2, "-540103729") ? (a20.c) iSurgeon2.surgeon$dispatch("-540103729", new Object[]{gVar}) : new a20.c(new LinkedHashMap(), EmptyList.INSTANCE, new LinkedHashMap(), null, null, new a20.b(-1, "Parse error", 12)));
            return;
        }
        fy.a aVarG = cVarE.g();
        if (aVarG != null) {
            aVarG.l(bVar2.c());
        }
        gVar.b(cVarE);
        aVar.a(cVarE);
    }

    public final void b(a20.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2128321478")) {
            iSurgeon.surgeon$dispatch("-2128321478", new Object[]{this, cVar});
            return;
        }
        fy.a aVarG = cVar.g();
        if (aVarG == null) {
            return;
        }
        a20.a.a(aVarG, this.b);
    }

    public final void c(@NotNull z10.i iVar, @NotNull final a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1362795021")) {
            iSurgeon.surgeon$dispatch("1362795021", new Object[]{this, iVar, aVar});
        } else {
            kotlin.jvm.internal.i.f(iVar, "dynamicParams");
            this.a.a(iVar, true, new o() { // from class: com.aliexpress.android.aesearch.srp.page.e
                @Override // z10.o
                public final void a(n nVar) {
                    g.a(this.a, aVar, nVar);
                }
            });
        }
    }

    public final void d(@NotNull z10.i iVar, @NotNull SearchPageViewModel$requestStream$1.AnonymousClass1 anonymousClass1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "574240909")) {
            iSurgeon.surgeon$dispatch("574240909", new Object[]{this, iVar, anonymousClass1});
        } else {
            kotlin.jvm.internal.i.f(iVar, "dynamicParams");
            this.a.b(iVar, true, new h(this, anonymousClass1, new Ref.ObjectRef(), new Ref.IntRef()));
        }
    }

    public final a20.c e(JSONObject jSONObject) {
        SearchResultFragment.AnonymousClass2 anonymousClass2 = this.e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1211996561")) {
            return (a20.c) iSurgeon.surgeon$dispatch("1211996561", new Object[]{this, jSONObject});
        }
        try {
            SearchResultFragment.AnonymousClass1 anonymousClass1 = this.d;
            if (anonymousClass1 != null) {
                anonymousClass1.invoke();
            }
            a20.c cVarA = this.i.a(jSONObject);
            if (anonymousClass2 != null) {
                anonymousClass2.invoke();
            }
            return cVarA;
        } catch (Exception e) {
            if (anonymousClass2 != null) {
                anonymousClass2.invoke();
            }
            qx.a aVar = qx.a.a;
            String message = e.getMessage();
            if (message == null) {
                message = "unknown parse error";
            }
            aVar.a(this.c, "30001", message, com.alibaba.global.payment.cards.d.a("scenario", "productList"));
            return null;
        }
    }
}
