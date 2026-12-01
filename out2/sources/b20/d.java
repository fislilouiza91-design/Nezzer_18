package b20;

import a20.e;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.share.viewmodel.SearchListViewModel$dispatchRequest$1$started$1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.g;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z10.l;
import z10.n;
import z10.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final l a;

    @NotNull
    public final a20.d b;

    public static final /* synthetic */ class a implements o, f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ SearchListViewModel$dispatchRequest$1$started$1 a;

        public a(SearchListViewModel$dispatchRequest$1$started$1 searchListViewModel$dispatchRequest$1$started$1) {
            this.a = searchListViewModel$dispatchRequest$1$started$1;
        }

        @Override // z10.o
        public final /* synthetic */ void a(n nVar) {
            this.a.invoke(nVar);
        }

        @NotNull
        public final kotlin.c<?> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "278267092") ? (kotlin.c) iSurgeon.surgeon$dispatch("278267092", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "594613391")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("594613391", new Object[]{this, obj})).booleanValue();
            }
            if ((obj instanceof o) && (obj instanceof f)) {
                return i.a(b(), ((f) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-746715578") ? ((Integer) iSurgeon.surgeon$dispatch("-746715578", new Object[]{this})).intValue() : b().hashCode();
        }
    }

    public d(l lVar) {
        a20.d dVar = new a20.d();
        this.a = lVar;
        this.b = dVar;
    }

    @NotNull
    public final c a(@NotNull JSONObject jSONObject, @NotNull String str, int i, @Nullable kx.b bVar) {
        Object cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1932472408")) {
            return (c) iSurgeon.surgeon$dispatch("-1932472408", new Object[]{this, jSONObject, str, Integer.valueOf(i), bVar});
        }
        i.f(jSONObject, "response");
        i.f(str, "traceId");
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("body");
            JSONObject jSONObject3 = jSONObject2 == null ? jSONObject : jSONObject2;
            fy.a aVarB = e.b(jSONObject3);
            a20.a.a(aVarB, bVar);
            List<wx.a> listC = this.b.c(jSONObject3, aVarB, i);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listC) {
                if (!i.a(((wx.a) obj).getViewTypeId(), "searchTips")) {
                    arrayList.add(obj);
                }
            }
            cVar = Result.constructor-impl(new c(arrayList, aVarB, aVarB.a().isEmpty() ? 0 : arrayList.size(), str, aVarB.c(), arrayList.isEmpty()));
        } catch (Throwable th) {
            cVar = Result.constructor-impl(g.a(th));
        }
        if (Result.exceptionOrNull-impl(cVar) != null) {
            cVar = new c(EmptyList.INSTANCE, null, 0, str, false, true);
        }
        return (c) cVar;
    }

    public final boolean b(@NotNull Map map, @NotNull SearchListViewModel$dispatchRequest$1$started$1 searchListViewModel$dispatchRequest$1$started$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272745779")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1272745779", new Object[]{this, map, searchListViewModel$dispatchRequest$1$started$1})).booleanValue();
        }
        i.f(map, "params");
        z10.i iVar = new z10.i();
        for (Map.Entry entry : map.entrySet()) {
            iVar.h((String) entry.getKey(), (String) entry.getValue());
        }
        return this.a.a(iVar, false, new a(searchListViewModel$dispatchRequest$1$started$1));
    }
}
