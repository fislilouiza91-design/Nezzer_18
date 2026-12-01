package com.aliexpress.anc.core.container;

import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.anc.adapter.base.AbstractVH;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.render.ANCFallbackDelegate;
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
public final class ANCAppbarHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kotlin.e a = kotlin.f.b(new kv1.a<ct.b>() { // from class: com.aliexpress.anc.core.container.ANCAppbarHelper$adapter$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ct.b m68invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-436575649") ? (ct.b) iSurgeon.surgeon$dispatch("-436575649", new Object[]{this}) : new ct.b();
        }
    });

    @NotNull
    public final LinkedHashMap b;
    public boolean c;

    public ANCAppbarHelper() {
        c().E().k(IAncItemModel.class, new ANCFallbackDelegate());
        this.b = new LinkedHashMap();
    }

    public static void d(ANCAppbarHelper aNCAppbarHelper, AbstractANCViewHolder abstractANCViewHolder) {
        aNCAppbarHelper.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593348662")) {
            iSurgeon.surgeon$dispatch("593348662", new Object[]{aNCAppbarHelper, abstractANCViewHolder, null});
        } else {
            abstractANCViewHolder.onAttachedStateChange(true);
            AbstractVH.exposure$default(abstractANCViewHolder, true, null, false, true, 4, null);
        }
    }

    public final void a(AbstractANCViewHolder abstractANCViewHolder, dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1308489943")) {
            iSurgeon.surgeon$dispatch("1308489943", new Object[]{this, aVar, abstractANCViewHolder});
        } else {
            c().I(abstractANCViewHolder, aVar);
        }
    }

    public final AbstractANCViewHolder b(dt.a aVar, ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "292945970")) {
            return (AbstractANCViewHolder) iSurgeon.surgeon$dispatch("292945970", new Object[]{this, aVar, viewGroup, Integer.valueOf(i)});
        }
        AbstractANCViewHolder abstractANCViewHolderOnCreateViewHolder = c().onCreateViewHolder(viewGroup, c().E().g(i, aVar));
        viewGroup.addView(((RecyclerView.ViewHolder) abstractANCViewHolderOnCreateViewHolder).itemView, i);
        return abstractANCViewHolderOnCreateViewHolder;
    }

    @NotNull
    public final ct.b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1122867721") ? (ct.b) iSurgeon.surgeon$dispatch("-1122867721", new Object[]{this}) : (ct.b) this.a.getValue();
    }

    public final void e(AbstractANCViewHolder abstractANCViewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2083964753")) {
            iSurgeon.surgeon$dispatch("2083964753", new Object[]{this, abstractANCViewHolder});
        } else {
            abstractANCViewHolder.onAttachedStateChange(false);
            AbstractVH.exposure$default(abstractANCViewHolder, false, null, false, false, 14, null);
        }
    }

    public final void f(@NotNull dt.a aVar) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "118626995")) {
            iSurgeon.surgeon$dispatch("118626995", new Object[]{this, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, AHEWrapperView.DATA);
        AbstractANCViewHolder abstractANCViewHolder = (AbstractANCViewHolder) this.b.get(aVar);
        if (abstractANCViewHolder == null) {
            lVar = null;
        } else {
            a(abstractANCViewHolder, aVar);
            lVar = kotlin.l.a;
        }
        if (lVar == null) {
            System.out.println((Object) "AncAppBarLayout-> refreshModel: No corresponding Holder found");
        }
    }

    public final <T> void g(@NotNull Class<T> cls, @NotNull com.aliexpress.anc.adapter.multitype.c<T, ?> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1032456611")) {
            iSurgeon.surgeon$dispatch("1032456611", new Object[]{this, cls, cVar});
        } else {
            kotlin.jvm.internal.i.f(cVar, "delegate");
            c().K(cls, cVar);
        }
    }

    public final void h(@NotNull String str, @NotNull st.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "131236982")) {
            iSurgeon.surgeon$dispatch("131236982", new Object[]{this, str, aVar});
        } else {
            kotlin.jvm.internal.i.f(aVar, "delegate");
            c().F(aVar, str);
        }
    }

    @Nullable
    public final List i(@Nullable List list, @Nullable ArrayList arrayList, @NotNull ViewGroup viewGroup) {
        char c;
        char c2;
        char c3;
        AbstractANCViewHolder abstractANCViewHolderB;
        AbstractANCViewHolder abstractANCViewHolder;
        AbstractANCViewHolder abstractANCViewHolder2;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1421667996")) {
            return (List) iSurgeon.surgeon$dispatch("-1421667996", new Object[]{this, list, arrayList, viewGroup});
        }
        kotlin.jvm.internal.i.f(viewGroup, "container");
        int size = list == null ? 0 : list.size();
        int size2 = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList2 = size > 0 ? new ArrayList() : null;
        if (this.c) {
            int iMax = Math.max(size, size2);
            if (iMax > 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i + 1;
                    AbstractANCViewHolder abstractANCViewHolderJ = j(list == null ? null : (dt.a) y.J(i, list), arrayList == null ? null : (dt.a) y.J(i, arrayList), viewGroup, i2);
                    if (abstractANCViewHolderJ == null) {
                        abstractANCViewHolderJ = null;
                    } else {
                        i2++;
                    }
                    if (i < size && arrayList2 != null) {
                        arrayList2.add(abstractANCViewHolderJ);
                    }
                    if (i3 >= iMax) {
                        break;
                    }
                    i = i3;
                }
            }
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = this.b;
            if (size2 > 0) {
                int i4 = 0;
                c = 4;
                while (true) {
                    int i5 = i4 + 1;
                    dt.a aVar = arrayList == null ? null : (dt.a) y.J(i4, arrayList);
                    c2 = 1;
                    c3 = 2;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1370676913")) {
                        abstractANCViewHolder2 = (AbstractANCViewHolder) iSurgeon2.surgeon$dispatch("-1370676913", new Object[]{this, aVar, viewGroup});
                    } else {
                        if (linkedHashMap2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
                        }
                        abstractANCViewHolder2 = (AbstractANCViewHolder) p.c(linkedHashMap2).remove(aVar);
                        if (abstractANCViewHolder2 == null) {
                            abstractANCViewHolder2 = null;
                        } else {
                            viewGroup.removeViewAt(0);
                            e(abstractANCViewHolder2);
                        }
                    }
                    if (abstractANCViewHolder2 != null) {
                        dt.a aVar2 = arrayList == null ? null : (dt.a) arrayList.get(i4);
                        kotlin.jvm.internal.i.c(aVar2);
                        linkedHashMap.put(aVar2, abstractANCViewHolder2);
                    }
                    if (i5 >= size2) {
                        break;
                    }
                    i4 = i5;
                }
            } else {
                c = 4;
                c2 = 1;
                c3 = 2;
            }
            if (size > 0) {
                int i6 = 0;
                while (true) {
                    int i7 = i6 + 1;
                    dt.a aVar3 = list == null ? null : (dt.a) y.J(i6, list);
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1209133411")) {
                        Integer numValueOf = Integer.valueOf(i6);
                        Object[] objArr = new Object[5];
                        objArr[0] = this;
                        objArr[c2] = aVar3;
                        objArr[c3] = viewGroup;
                        objArr[3] = numValueOf;
                        objArr[c] = linkedHashMap;
                        abstractANCViewHolder = (AbstractANCViewHolder) iSurgeon3.surgeon$dispatch("1209133411", objArr);
                    } else if (aVar3 == null) {
                        abstractANCViewHolder = null;
                    } else {
                        Iterator it = linkedHashMap.keySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                abstractANCViewHolderB = b(aVar3, viewGroup, i6);
                                linkedHashMap2.put(aVar3, abstractANCViewHolderB);
                                a(abstractANCViewHolderB, aVar3);
                                d(this, abstractANCViewHolderB);
                                break;
                            }
                            dt.a aVar4 = (dt.a) it.next();
                            if (aVar4.sameItem(aVar3)) {
                                Object obj = linkedHashMap.get(aVar4);
                                kotlin.jvm.internal.i.c(obj);
                                abstractANCViewHolderB = (AbstractANCViewHolder) obj;
                                linkedHashMap.remove(aVar4);
                                linkedHashMap2.put(aVar3, abstractANCViewHolderB);
                                if (((RecyclerView.ViewHolder) abstractANCViewHolderB).itemView.getParent() != null) {
                                    ViewParent parent = ((RecyclerView.ViewHolder) abstractANCViewHolderB).itemView.getParent();
                                    if (parent == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                                    }
                                    ((ViewGroup) parent).removeView(((RecyclerView.ViewHolder) abstractANCViewHolderB).itemView);
                                }
                                viewGroup.addView(((RecyclerView.ViewHolder) abstractANCViewHolderB).itemView, i6);
                                if (!aVar3.sameContent(aVar4)) {
                                    a(abstractANCViewHolderB, aVar3);
                                    break;
                                }
                                break;
                            }
                        }
                        abstractANCViewHolder = abstractANCViewHolderB;
                    }
                    if (arrayList2 != null) {
                        arrayList2.add(abstractANCViewHolder);
                    }
                    if (i7 < size) {
                        i6 = i7;
                    }
                }
            }
        }
        return arrayList2;
    }

    @Nullable
    public final AbstractANCViewHolder j(@Nullable dt.a aVar, @Nullable dt.a aVar2, @NotNull ViewGroup viewGroup, int i) {
        AbstractANCViewHolder abstractANCViewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2839405")) {
            return (AbstractANCViewHolder) iSurgeon.surgeon$dispatch("2839405", new Object[]{this, aVar, aVar2, viewGroup, Integer.valueOf(i)});
        }
        kotlin.jvm.internal.i.f(viewGroup, "container");
        LinkedHashMap linkedHashMap = this.b;
        if (aVar == null) {
            if (aVar2 != null && (abstractANCViewHolder = (AbstractANCViewHolder) linkedHashMap.get(aVar2)) != null) {
                linkedHashMap.remove(aVar2);
                viewGroup.removeViewAt(i);
                e(abstractANCViewHolder);
            }
            return null;
        }
        if (linkedHashMap == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
        }
        AbstractANCViewHolder abstractANCViewHolder2 = (AbstractANCViewHolder) p.c(linkedHashMap).remove(aVar2);
        if (abstractANCViewHolder2 != null) {
            if (aVar2 != null && aVar2.sameItem(aVar)) {
                if (!aVar2.sameContent(aVar)) {
                    a(abstractANCViewHolder2, aVar);
                }
                linkedHashMap.put(aVar, abstractANCViewHolder2);
                return abstractANCViewHolder2;
            }
            viewGroup.removeViewAt(i);
            e(abstractANCViewHolder2);
        }
        AbstractANCViewHolder abstractANCViewHolderB = b(aVar, viewGroup, i);
        linkedHashMap.put(aVar, abstractANCViewHolderB);
        a(abstractANCViewHolderB, aVar);
        d(this, abstractANCViewHolderB);
        return abstractANCViewHolderB;
    }

    public final void k(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-205844361")) {
            iSurgeon.surgeon$dispatch("-205844361", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.c = z;
        }
    }
}
