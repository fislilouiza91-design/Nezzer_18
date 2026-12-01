package com.aliexpress.android.aesearch.srp.page;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.waterfall.LoadMoreAction;
import com.aliexpress.android.aesearch.srp.module.waterfall.k;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final vx.a a = new vx.a();

    public final Pair<List<wx.a>, LoadMoreAction> a(List<? extends wx.a> list, LoadMoreAction loadMoreAction, fy.a aVar, int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1363638828")) {
            return (Pair) iSurgeon.surgeon$dispatch("1363638828", new Object[]{this, list, loadMoreAction, aVar, Integer.valueOf(i), Boolean.valueOf(z)});
        }
        vx.a.C0224a c0224aA = this.a.a(list, aVar != null ? ux.b.a(aVar) : null, i, z);
        if (c0224aA.b()) {
            loadMoreAction = LoadMoreAction.DISABLED;
        }
        return new Pair<>(c0224aA.a(), loadMoreAction);
    }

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
    @NotNull
    public final k b(@NotNull a20.c cVar, boolean z, int i) {
        k bVar;
        LoadMoreAction loadMoreAction;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1436345428")) {
            return (k) iSurgeon.surgeon$dispatch("-1436345428", new Object[]{this, cVar, Boolean.valueOf(z), Integer.valueOf(i)});
        }
        kotlin.jvm.internal.i.f(cVar, "result");
        if (!z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "565240265")) {
                return (k) iSurgeon2.surgeon$dispatch("565240265", new Object[]{this, cVar, Integer.valueOf(i)});
            }
            if (cVar.b() != null) {
                return new k.c((List) EmptyList.INSTANCE, (List) null, new LinkedHashMap(), LoadMoreAction.ERROR, false, cVar.g(), (LinkedHashMap) null, 162);
            }
            List<wx.a> listA = cVar.a();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listA) {
                if (!(((wx.a) obj) instanceof p10.b)) {
                    arrayList.add(obj);
                }
            }
            fy.a aVarG = cVar.g();
            boolean zC = aVarG != null ? aVarG.c() : false;
            LoadMoreAction loadMoreAction2 = (arrayList.isEmpty() && zC) ? LoadMoreAction.ERROR : (!arrayList.isEmpty() && zC) ? LoadMoreAction.HAS_MORE : LoadMoreAction.NO_MORE;
            Pair<List<wx.a>, LoadMoreAction> pairA = a(arrayList, loadMoreAction2, aVarG, i, zC);
            return new k.c((List) pairA.component1(), (List) null, (LinkedHashMap) cVar.d(), (LoadMoreAction) pairA.component2(), false, aVarG, (LinkedHashMap) cVar.c(), 34);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2081569373")) {
            return (k) iSurgeon3.surgeon$dispatch("-2081569373", new Object[]{this, cVar, Integer.valueOf(i)});
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        k dVar = null;
        if (InstrumentAPI.support(iSurgeon4, "1801311392")) {
            bVar = (k) iSurgeon4.surgeon$dispatch("1801311392", new Object[]{this, cVar});
        } else {
            wx.b bVar2 = cVar.c().get("direct");
            t00.a aVar = bVar2 instanceof t00.a ? (t00.a) bVar2 : null;
            bVar = (aVar == null || !aVar.T0()) ? null : new k.b(aVar, InitSecurityBridge.BLANK_STRING);
        }
        if (bVar != null) {
            return bVar;
        }
        a20.b bVarB = cVar.b();
        if (bVarB != null) {
            return new k.d(bVarB);
        }
        List<wx.a> listA2 = cVar.a();
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1981989907")) {
            dVar = (k) iSurgeon5.surgeon$dispatch("-1981989907", new Object[]{this, listA2});
        } else if (listA2.isEmpty()) {
            dVar = new k.d(new a20.b(-3, "empty cells without noResultModel", 12));
        }
        if (dVar != null) {
            return dVar;
        }
        fy.a aVarG2 = cVar.g();
        boolean zC2 = aVarG2 != null ? aVarG2.c() : false;
        List<wx.a> list = listA2;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    loadMoreAction = LoadMoreAction.DISABLED;
                    break;
                }
                if (!(((wx.a) it.next()) instanceof p10.b)) {
                    if (!zC2) {
                        loadMoreAction = LoadMoreAction.NO_MORE;
                        break;
                    }
                    loadMoreAction = LoadMoreAction.HAS_MORE;
                    break;
                }
            }
        } else {
            loadMoreAction = LoadMoreAction.DISABLED;
            break;
        }
        Pair<List<wx.a>, LoadMoreAction> pairA2 = a(listA2, loadMoreAction, aVarG2, i, zC2);
        return new k.c((List) pairA2.component1(), (List) cVar.e(), (LinkedHashMap) cVar.d(), (LoadMoreAction) pairA2.component2(), true, aVarG2, (LinkedHashMap) cVar.c(), 32);
    }
}
