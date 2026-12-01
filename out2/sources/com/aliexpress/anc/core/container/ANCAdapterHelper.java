package com.aliexpress.anc.core.container;

import android.graphics.Rect;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.anc.adapter.base.AbstractVH;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.render.ANCFallbackDelegate;
import com.aliexpress.anc.core.container.uitoken.DivideDelegate;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.y;
import kotlin.jvm.internal.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ANCAdapterHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ANCLifeDelegate a;

    @Nullable
    public com.aliexpress.anc.core.container.vm.o b;

    @NotNull
    public final kotlin.e c = kotlin.f.b(new kv1.a<ct.b>() { // from class: com.aliexpress.anc.core.container.ANCAdapterHelper$adapter$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ct.b m67invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-782007388") ? (ct.b) iSurgeon.surgeon$dispatch("-782007388", new Object[]{this}) : new ct.b();
        }
    });
    public final ANCFallbackDelegate d;

    @Nullable
    public List<? extends IAncItemModel> e;

    @NotNull
    public final LinkedHashMap f;

    public ANCAdapterHelper(@NotNull ANCLifeDelegate aNCLifeDelegate) {
        this.a = aNCLifeDelegate;
        ANCFallbackDelegate aNCFallbackDelegate = new ANCFallbackDelegate();
        this.d = aNCFallbackDelegate;
        g().E().k(IAncItemModel.class, aNCFallbackDelegate);
        DivideDelegate divideDelegate = new DivideDelegate();
        divideDelegate.setLifecycleOwner(h());
        g().E().i(qt.a.class, divideDelegate);
        this.f = new LinkedHashMap();
    }

    public static void c(ANCAdapterHelper aNCAdapterHelper, AbstractANCViewHolder abstractANCViewHolder, Rect rect, int i) {
        if ((i & 2) != 0) {
            rect = null;
        }
        Rect rect2 = rect;
        boolean z = (i & 4) != 0;
        aNCAdapterHelper.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1621957919")) {
            iSurgeon.surgeon$dispatch("-1621957919", new Object[]{aNCAdapterHelper, abstractANCViewHolder, rect2, Boolean.valueOf(z)});
        } else {
            kotlin.jvm.internal.i.f(abstractANCViewHolder, "holder");
            AbstractVH.exposure$default(abstractANCViewHolder, true, rect2, false, !z, 4, null);
        }
    }

    public final void a(@NotNull ex0.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1654392630")) {
            iSurgeon.surgeon$dispatch("-1654392630", new Object[]{this, bVar});
        } else {
            kotlin.jvm.internal.i.f(bVar, "interceptor");
            g().B(bVar);
        }
    }

    public final void b(IAncItemModel iAncItemModel, AbstractANCViewHolder abstractANCViewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1492179257")) {
            iSurgeon.surgeon$dispatch("1492179257", new Object[]{this, iAncItemModel, abstractANCViewHolder});
        } else {
            g().I(abstractANCViewHolder, iAncItemModel);
        }
    }

    public final void d(@NotNull AbstractANCViewHolder abstractANCViewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-759165448")) {
            iSurgeon.surgeon$dispatch("-759165448", new Object[]{this, abstractANCViewHolder});
        } else {
            AbstractVH.exposure$default(abstractANCViewHolder, false, null, false, false, 14, null);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1847849676")) {
            iSurgeon.surgeon$dispatch("1847849676", new Object[]{this, Boolean.TRUE});
            return;
        }
        ANCFallbackDelegate aNCFallbackDelegate = this.d;
        if (aNCFallbackDelegate != null) {
            aNCFallbackDelegate.s();
        } else {
            kotlin.jvm.internal.i.o("fallbackDelegate");
            throw null;
        }
    }

    @Nullable
    public final RecyclerView.ViewHolder f(@NotNull IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1475962392") ? (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("1475962392", new Object[]{this, iAncItemModel}) : (RecyclerView.ViewHolder) this.f.get(iAncItemModel);
    }

    @NotNull
    public final ct.b g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1322574084") ? (ct.b) iSurgeon.surgeon$dispatch("-1322574084", new Object[]{this}) : (ct.b) this.c.getValue();
    }

    @NotNull
    public final ANCLifeDelegate h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1781343680") ? (ANCLifeDelegate) iSurgeon.surgeon$dispatch("-1781343680", new Object[]{this}) : this.a;
    }

    @Nullable
    public final List<IAncItemModel> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1360297749") ? (List) iSurgeon.surgeon$dispatch("-1360297749", new Object[]{this}) : this.e;
    }

    @Nullable
    public final List<List<IAncItemModel>> j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1558859532")) {
            return (List) iSurgeon.surgeon$dispatch("1558859532", new Object[]{this});
        }
        List listX = g().x();
        if (listX instanceof List) {
            return listX;
        }
        return null;
    }

    public final void k(@NotNull AbstractANCViewHolder abstractANCViewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-360753264")) {
            iSurgeon.surgeon$dispatch("-360753264", new Object[]{this, abstractANCViewHolder});
        } else {
            kotlin.jvm.internal.i.f(abstractANCViewHolder, "holder");
            abstractANCViewHolder.onAttachedStateChange(true);
        }
    }

    public final void l(@NotNull AbstractANCViewHolder abstractANCViewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "613264642")) {
            iSurgeon.surgeon$dispatch("613264642", new Object[]{this, abstractANCViewHolder});
        } else {
            abstractANCViewHolder.onAttachedStateChange(false);
        }
    }

    public final void m(@NotNull IAncItemModel iAncItemModel) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1307724331")) {
            iSurgeon.surgeon$dispatch("-1307724331", new Object[]{this, iAncItemModel});
            return;
        }
        AbstractANCViewHolder abstractANCViewHolder = (AbstractANCViewHolder) this.f.get(iAncItemModel);
        if (abstractANCViewHolder == null) {
            lVar = null;
        } else {
            b(iAncItemModel, abstractANCViewHolder);
            lVar = kotlin.l.a;
        }
        if (lVar == null) {
            System.out.println((Object) "AncAdapterHelper-> refreshModel: No corresponding Holder found");
        }
    }

    public final void n(@NotNull com.aliexpress.anc.adapter.multitype.c cVar, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "119754833")) {
            iSurgeon.surgeon$dispatch("119754833", new Object[]{this, str, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(str, "viewTypeId");
        kotlin.jvm.internal.i.f(cVar, "delegate");
        cVar.setLifecycleOwner(this.a);
        g().F(cVar, str);
    }

    public final <T> void o(@NotNull Class<T> cls, @NotNull com.aliexpress.anc.adapter.multitype.c<T, ?> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2001917544")) {
            iSurgeon.surgeon$dispatch("2001917544", new Object[]{this, cls, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cls, "clazz");
        kotlin.jvm.internal.i.f(cVar, "delegate");
        cVar.setLifecycleOwner(this.a);
        g().K(cls, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b6 A[LOOP:1: B:47:0x00ca->B:84:0x01b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x01bd A[SYNTHETIC] */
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
    @Nullable
    public final List p(@Nullable List list, @Nullable ArrayList arrayList, @NotNull ViewGroup viewGroup) {
        char c;
        char c2;
        char c3;
        AbstractANCViewHolder abstractANCViewHolder;
        AbstractANCViewHolder abstractANCViewHolder2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2099725185")) {
            return (List) iSurgeon.surgeon$dispatch("-2099725185", new Object[]{this, list, arrayList, viewGroup});
        }
        kotlin.jvm.internal.i.f(viewGroup, "container");
        int size = list == null ? 0 : list.size();
        int size2 = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList2 = size > 0 ? new ArrayList() : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = this.f;
        if (size2 > 0) {
            int i = 0;
            c = 1;
            while (true) {
                int i2 = i + 1;
                IAncItemModel iAncItemModel = arrayList == null ? null : (IAncItemModel) y.J(i, arrayList);
                c2 = 2;
                ISurgeon iSurgeon2 = $surgeonFlag;
                c3 = 4;
                if (InstrumentAPI.support(iSurgeon2, "26494378")) {
                    abstractANCViewHolder2 = (AbstractANCViewHolder) iSurgeon2.surgeon$dispatch("26494378", new Object[]{this, iAncItemModel, viewGroup});
                } else {
                    if (linkedHashMap2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
                    }
                    abstractANCViewHolder2 = (AbstractANCViewHolder) p.c(linkedHashMap2).remove(iAncItemModel);
                    if (abstractANCViewHolder2 == null) {
                        abstractANCViewHolder2 = null;
                    } else {
                        viewGroup.removeViewAt(0);
                        l(abstractANCViewHolder2);
                        d(abstractANCViewHolder2);
                    }
                }
                if (abstractANCViewHolder2 != null) {
                    IAncItemModel iAncItemModel2 = arrayList == null ? null : (IAncItemModel) arrayList.get(i);
                    kotlin.jvm.internal.i.c(iAncItemModel2);
                    linkedHashMap.put(iAncItemModel2, abstractANCViewHolder2);
                }
                if (i2 >= size2) {
                    break;
                }
                i = i2;
            }
        } else {
            c = 1;
            c2 = 2;
            c3 = 4;
        }
        if (size > 0) {
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                IAncItemModel iAncItemModel3 = list == null ? null : (IAncItemModel) y.J(i3, list);
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1100721893")) {
                    Object objValueOf = Integer.valueOf(i3);
                    Object[] objArr = new Object[5];
                    objArr[0] = this;
                    objArr[c] = iAncItemModel3;
                    objArr[c2] = viewGroup;
                    objArr[3] = objValueOf;
                    objArr[c3] = linkedHashMap;
                    abstractANCViewHolder = (AbstractANCViewHolder) iSurgeon3.surgeon$dispatch("-1100721893", objArr);
                } else {
                    if (iAncItemModel3 == null) {
                        abstractANCViewHolder = null;
                    } else {
                        Iterator it = linkedHashMap.keySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                IAncItemModel iAncItemModel4 = (IAncItemModel) it.next();
                                if (iAncItemModel4.sameItem(iAncItemModel3)) {
                                    Object obj = linkedHashMap.get(iAncItemModel4);
                                    kotlin.jvm.internal.i.c(obj);
                                    AbstractANCViewHolder abstractANCViewHolder3 = (AbstractANCViewHolder) obj;
                                    linkedHashMap.remove(iAncItemModel4);
                                    linkedHashMap2.put(iAncItemModel3, abstractANCViewHolder3);
                                    if (((RecyclerView.ViewHolder) abstractANCViewHolder3).itemView.getParent() != null) {
                                        ViewParent parent = ((RecyclerView.ViewHolder) abstractANCViewHolder3).itemView.getParent();
                                        if (parent == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                                        }
                                        ((ViewGroup) parent).removeView(((RecyclerView.ViewHolder) abstractANCViewHolder3).itemView);
                                    }
                                    viewGroup.addView(((RecyclerView.ViewHolder) abstractANCViewHolder3).itemView, i3);
                                    if (!iAncItemModel3.sameContent(iAncItemModel4)) {
                                        b(iAncItemModel3, abstractANCViewHolder3);
                                    }
                                    abstractANCViewHolder = abstractANCViewHolder3;
                                }
                            } else {
                                ISurgeon iSurgeon4 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon4, "1710216336")) {
                                    Object objValueOf2 = Integer.valueOf(i3);
                                    Object[] objArr2 = new Object[4];
                                    objArr2[0] = this;
                                    objArr2[c] = iAncItemModel3;
                                    objArr2[c2] = viewGroup;
                                    objArr2[3] = objValueOf2;
                                    abstractANCViewHolder = (AbstractANCViewHolder) iSurgeon4.surgeon$dispatch("1710216336", objArr2);
                                } else {
                                    AbstractANCViewHolder abstractANCViewHolderJ = g().onCreateViewHolder(viewGroup, g().E().g(i3, iAncItemModel3));
                                    viewGroup.addView(((RecyclerView.ViewHolder) abstractANCViewHolderJ).itemView, i3);
                                    abstractANCViewHolder = abstractANCViewHolderJ;
                                }
                                linkedHashMap2.put(iAncItemModel3, abstractANCViewHolder);
                                b(iAncItemModel3, abstractANCViewHolder);
                                k(abstractANCViewHolder);
                                c(this, abstractANCViewHolder, null, 2);
                            }
                        }
                    }
                    if (arrayList2 != null) {
                        arrayList2.add(abstractANCViewHolder);
                    }
                    if (i4 >= size) {
                        i3 = i4;
                        c2 = 2;
                        c3 = 4;
                    }
                }
                if (arrayList2 != null) {
                    arrayList2.add(abstractANCViewHolder);
                }
                if (i4 >= size) {
                    i3 = i4;
                    c2 = 2;
                    c3 = 4;
                }
            }
        }
        return arrayList2;
    }

    @NotNull
    public final void q(@NotNull ViewGroup viewGroup, @NotNull hk.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2046650569")) {
            return;
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        kotlin.jvm.internal.i.f(aVar, AHEWrapperView.DATA);
        g().I(g().onCreateViewHolder(viewGroup, g().E().g(-1, aVar)), aVar);
    }

    public final void r(@Nullable et.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1061349774")) {
            iSurgeon.surgeon$dispatch("-1061349774", new Object[]{this, bVar});
        } else {
            g().L(bVar);
        }
    }

    public final void s(@Nullable ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1863152192")) {
            iSurgeon.surgeon$dispatch("1863152192", new Object[]{this, arrayList});
        } else {
            g().y(arrayList);
        }
    }

    public final void t(@Nullable com.aliexpress.anc.core.container.vm.o oVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1989396320")) {
            iSurgeon.surgeon$dispatch("-1989396320", new Object[]{this, oVar});
        } else {
            this.b = oVar;
        }
    }

    public final void u(@Nullable ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "849362869")) {
            iSurgeon.surgeon$dispatch("849362869", new Object[]{this, arrayList});
            return;
        }
        ct.b bVarG = g();
        com.aliexpress.anc.core.container.vm.o oVar = this.b;
        com.aliexpress.anc.core.container.vm.j jVar = oVar instanceof com.aliexpress.anc.core.container.vm.j ? (com.aliexpress.anc.core.container.vm.j) oVar : null;
        bVarG.z(jVar != null ? jVar.n1() : null, arrayList);
    }

    @Nullable
    public final List<IAncItemModel> v(@Nullable List<? extends List<? extends IAncItemModel>> list, @NotNull List<? extends IAncItemModel> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "110862374")) {
            return (List) iSurgeon.surgeon$dispatch("110862374", new Object[]{this, list, list2});
        }
        kotlin.jvm.internal.i.f(list2, "compList");
        ct.b bVarG = g();
        com.aliexpress.anc.core.container.vm.o oVar = this.b;
        com.aliexpress.anc.core.container.vm.j jVar = oVar instanceof com.aliexpress.anc.core.container.vm.j ? (com.aliexpress.anc.core.container.vm.j) oVar : null;
        List<IAncItemModel> listA = bVarG.A(list, list2, jVar == null ? null : jVar.n1());
        if (listA instanceof List) {
            return listA;
        }
        return null;
    }

    public final <T> void w(@NotNull com.aliexpress.anc.adapter.multitype.c<T, ?> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2022034230")) {
            iSurgeon.surgeon$dispatch("2022034230", new Object[]{this, cVar});
        } else {
            kotlin.jvm.internal.i.f(cVar, "delegate");
            g().M(cVar);
        }
    }

    public final void x(@NotNull List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-192731392")) {
            iSurgeon.surgeon$dispatch("-192731392", new Object[]{this, list});
        } else {
            kotlin.jvm.internal.i.f(list, "compList");
            this.e = list;
        }
    }
}
