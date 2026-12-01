package z10;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.page.search.repo.SearchPreFetchManager;
import com.aliexpress.android.aesearch.srp.page.search.repo.SearchRepository$1;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final z10.a a;

    @NotNull
    public final kv1.l<String, Map<String, String>> b;

    @Nullable
    public com.aliexpress.android.aesearch.srp.page.f c;

    @NotNull
    public final AtomicBoolean d;

    public interface a {
        void a(@NotNull m mVar, @NotNull n nVar);
    }

    public static final class b implements o {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ m b;
        public final /* synthetic */ o c;

        public b(m mVar, o oVar) {
            this.b = mVar;
            this.c = oVar;
        }

        @Override // z10.o
        public final void a(@NotNull n nVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1878992284")) {
                iSurgeon.surgeon$dispatch("-1878992284", new Object[]{this, nVar});
                return;
            }
            kotlin.jvm.internal.i.f(nVar, "result");
            l lVar = l.this;
            lVar.d.set(false);
            a aVarC = lVar.c();
            if (aVarC != null) {
                aVarC.a(this.b, nVar);
            }
            this.c.a(nVar);
        }
    }

    public static final class c implements p {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ m b;
        public final /* synthetic */ p c;

        public c(m mVar, p pVar) {
            this.b = mVar;
            this.c = pVar;
        }

        @Override // z10.p
        public final void a(@Nullable String str, @NotNull JSONObject jSONObject, @NotNull String str2, @Nullable Object obj) {
            a aVarC;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "683358394")) {
                iSurgeon.surgeon$dispatch("683358394", new Object[]{this, jSONObject, str, str2, obj});
                return;
            }
            kotlin.jvm.internal.i.f(jSONObject, AHEWrapperView.DATA);
            kotlin.jvm.internal.i.f(str2, "traceId");
            if (kotlin.jvm.internal.i.a(str, "1") && (aVarC = l.this.c()) != null) {
                aVarC.a(this.b, new n.b(jSONObject, obj, str2));
            }
            this.c.a(str, jSONObject, str2, obj);
        }

        @Override // z10.p
        public final void b(@NotNull z10.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "790241444")) {
                iSurgeon.surgeon$dispatch("790241444", new Object[]{this, bVar});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "errorInfo");
            l lVar = l.this;
            lVar.d.set(false);
            a aVarC = lVar.c();
            if (aVarC != null) {
                aVarC.a(this.b, new n.a(bVar));
            }
            this.c.b(bVar);
        }

        @Override // z10.p
        public final void onCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-516858034")) {
                iSurgeon.surgeon$dispatch("-516858034", new Object[]{this});
            } else {
                l.this.d.set(false);
                this.c.onCompleted();
            }
        }
    }

    public l(int i) {
        e eVar = new e();
        SearchRepository$1 searchRepository$1 = new SearchRepository$1(j.a);
        this.a = eVar;
        this.b = searchRepository$1;
        this.d = new AtomicBoolean(false);
    }

    public final boolean a(@NotNull i iVar, boolean z, @NotNull o oVar) {
        m mVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1631812800")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1631812800", new Object[]{this, iVar, Boolean.valueOf(z), oVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(iVar, "dynamicParams");
        if (z && SearchPreFetchManager.a.b(oVar)) {
            return true;
        }
        if (!this.d.compareAndSet(false, true)) {
            return false;
        }
        m mVarE = e(m.j.b(iVar));
        com.aliexpress.android.aesearch.srp.page.f fVar = this.c;
        if (fVar != null && (mVarB = fVar.b(mVarE)) != null) {
            mVarE = mVarB;
        }
        this.a.b(f(mVarE), new b(mVarE, oVar));
        return true;
    }

    public final boolean b(@NotNull i iVar, boolean z, @NotNull p pVar) {
        m mVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2140199843")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2140199843", new Object[]{this, iVar, Boolean.valueOf(z), pVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(iVar, "dynamicParams");
        if (z && SearchPreFetchManager.a.c(pVar)) {
            return true;
        }
        if (!this.d.compareAndSet(false, true)) {
            return false;
        }
        m mVarE = e(m.j.a(iVar));
        com.aliexpress.android.aesearch.srp.page.f fVar = this.c;
        if (fVar != null && (mVarB = fVar.b(mVarE)) != null) {
            mVarE = mVarB;
        }
        this.a.a(f(mVarE), new c(mVarE, pVar));
        return true;
    }

    @Nullable
    public final a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-216129455") ? (a) iSurgeon.surgeon$dispatch("-216129455", new Object[]{this}) : this.c;
    }

    public final void d(@Nullable com.aliexpress.android.aesearch.srp.page.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "841694991")) {
            iSurgeon.surgeon$dispatch("841694991", new Object[]{this, fVar});
        } else {
            this.c = fVar;
        }
    }

    public final m e(m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-597175169")) {
            return (m) iSurgeon.surgeon$dispatch("-597175169", new Object[]{this, mVar});
        }
        j jVar = j.a;
        return m.a(mVar, jVar.b(mVar.d()), i0.m(mVar.d(), (Map) this.b.invoke(jVar.c(mVar.d()))), 471);
    }

    public final m f(m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-945140150")) {
            return (m) iSurgeon.surgeon$dispatch("-945140150", new Object[]{this, mVar});
        }
        HashMap map = new HashMap(mVar.d());
        String str = (String) map.remove("n");
        if (str != null) {
            map.put("pageSize", str);
        }
        return m.a(mVar, null, i0.i(new Pair[]{new Pair("appId", mVar.c()), new Pair("params", JSON.toJSONString(map))}), 479);
    }
}
