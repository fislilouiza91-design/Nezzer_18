package hy;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.repo.j;
import com.aliexpress.android.aesearch.common.searchbar.repo.m;
import com.aliexpress.android.aesearch.common.searchbar.repo.q;
import com.aliexpress.android.aesearch.common.searchbar.viewmodel.CommonSearchBarViewModel$requestShadingIfNeeded$1;
import gy.l;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final m a;

    @NotNull
    public final a b;

    @NotNull
    public final com.aliexpress.android.aesearch.common.searchbar.repo.h c;

    @NotNull
    public final q d;

    public d() {
        m mVar = new m(0);
        a aVar = new a();
        com.aliexpress.android.aesearch.common.searchbar.repo.h hVar = com.aliexpress.android.aesearch.common.searchbar.repo.h.a;
        com.aliexpress.android.aesearch.common.searchbar.repo.d dVar = new com.aliexpress.android.aesearch.common.searchbar.repo.d(0);
        this.a = mVar;
        this.b = aVar;
        this.c = hVar;
        this.d = dVar;
    }

    public static void a(d dVar, CommonSearchBarViewModel$requestShadingIfNeeded$1 commonSearchBarViewModel$requestShadingIfNeeded$1, j jVar) {
        String strD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1195494978")) {
            iSurgeon.surgeon$dispatch("-1195494978", new Object[]{dVar, commonSearchBarViewModel$requestShadingIfNeeded$1, jVar});
            return;
        }
        i.f(dVar, "this$0");
        i.f(jVar, "result");
        if (jVar instanceof j.b) {
            j.b bVar = (j.b) jVar;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "838130491")) {
                iSurgeon2.surgeon$dispatch("838130491", new Object[]{dVar, bVar, commonSearchBarViewModel$requestShadingIfNeeded$1});
                return;
            }
            JSONObject jSONObjectA = bVar.a();
            a aVar = dVar.b;
            JSONObject jSONObjectA2 = aVar.a(jSONObjectA);
            if (jSONObjectA2 == null) {
                return;
            }
            gy.g gVarB = aVar.b(jSONObjectA2);
            List<l> listB = gVarB.b();
            if ((listB instanceof Collection) && listB.isEmpty()) {
                return;
            }
            for (l lVar : listB) {
                String strE = lVar.e();
                if ((strE != null && !w.E(strE)) || ((strD = lVar.d()) != null && !w.E(strD))) {
                    dVar.c.b(gVarB);
                    dVar.d.a(jSONObjectA2);
                    commonSearchBarViewModel$requestShadingIfNeeded$1.invoke(gVarB);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [hy.c] */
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
    public final void b(@NotNull String str, @NotNull Map map, @NotNull final CommonSearchBarViewModel$requestShadingIfNeeded$1 commonSearchBarViewModel$requestShadingIfNeeded$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1231345228")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1231345228", new Object[]{this, str, map, commonSearchBarViewModel$requestShadingIfNeeded$1})).getClass();
            return;
        }
        i.f(str, "osf");
        i.f(map, "extraParams");
        this.a.a(str, map, new com.aliexpress.android.aesearch.common.searchbar.repo.i() { // from class: hy.c
            @Override // com.aliexpress.android.aesearch.common.searchbar.repo.i
            public final void a(j jVar) {
                d.a(this.a, commonSearchBarViewModel$requestShadingIfNeeded$1, jVar);
            }
        });
    }
}
