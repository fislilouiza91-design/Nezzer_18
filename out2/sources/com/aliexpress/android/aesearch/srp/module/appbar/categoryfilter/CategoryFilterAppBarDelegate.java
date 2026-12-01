package com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.anc.adapter.multitype.h;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.android.aesearch.srp.page.SearchPageViewModel;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CategoryFilterAppBarDelegate extends h<d, CategoryFilterHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SearchEventBus a;

    @NotNull
    public final SearchPageViewModel b;

    @NotNull
    public final g c;

    @NotNull
    public final f d;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/categoryfilter/CategoryFilterAppBarDelegate$CategoryFilterHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class CategoryFilterHolder extends BaseViewHolder {
    }

    public CategoryFilterAppBarDelegate(@NotNull SearchEventBus searchEventBus, @NotNull SearchPageViewModel searchPageViewModel) {
        i.f(searchEventBus, "eventBus");
        i.f(searchPageViewModel, "pageViewModel");
        this.a = searchEventBus;
        this.b = searchPageViewModel;
        this.c = new g(new e00.c(new oz.a(0)));
        this.d = new f();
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
    public static final void s(CategoryFilterAppBarDelegate categoryFilterAppBarDelegate, zz.a aVar, int i, d dVar) {
        int i2 = 0;
        categoryFilterAppBarDelegate.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2124951331")) {
            iSurgeon.surgeon$dispatch("-2124951331", new Object[]{categoryFilterAppBarDelegate, aVar, Integer.valueOf(i), dVar});
            return;
        }
        boolean zA = i.a(aVar.f(), "true");
        categoryFilterAppBarDelegate.d.d(aVar, i, zA, dVar.V0());
        ArrayList arrayListJ0 = y.j0(dVar.U0());
        Iterator it = arrayListJ0.iterator();
        while (true) {
            if (!it.hasNext()) {
                if (!zA) {
                    arrayListJ0.set(i, zz.a.a((zz.a) arrayListJ0.get(i), "true"));
                }
                dVar.Y0(arrayListJ0);
                Map<String, String> mapP1 = categoryFilterAppBarDelegate.b.p1();
                Map<String, String> mapV0 = dVar.V0();
                g.a aVarA = categoryFilterAppBarDelegate.c.a(aVar, zA, mapP1, mapV0 != null ? mapV0.get("mod_name") : null);
                if (aVarA != null) {
                    z10.i iVar = new z10.i();
                    for (Map.Entry<String, String> entry : aVarA.a().entrySet()) {
                        iVar.h(entry.getKey(), entry.getValue());
                    }
                    Iterator<T> it2 = aVarA.b().iterator();
                    while (it2.hasNext()) {
                        iVar.d((String) it2.next());
                    }
                    iVar.h(AHEWrapperView.MODULE_NAME, "ChangeFromCategory");
                    categoryFilterAppBarDelegate.a.c(iVar, "event_page_refresh");
                    return;
                }
                return;
            }
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                r.l();
                throw null;
            }
            arrayListJ0.set(i2, zz.a.a((zz.a) next, "false"));
            i2 = i3;
        }
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i) {
        CategoryFilterHolder categoryFilterHolder = (CategoryFilterHolder) viewHolder;
        final d dVar = (d) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "778156189")) {
            iSurgeon.surgeon$dispatch("778156189", new Object[]{this, categoryFilterHolder, dVar, Integer.valueOf(i)});
            return;
        }
        i.f(categoryFilterHolder, "holder");
        i.f(dVar, "item");
        if (!dVar.isShow()) {
            ((RecyclerView.ViewHolder) categoryFilterHolder).itemView.setVisibility(8);
            return;
        }
        ((RecyclerView.ViewHolder) categoryFilterHolder).itemView.setVisibility(dVar.U0().isEmpty() ? 8 : 0);
        View view = ((RecyclerView.ViewHolder) categoryFilterHolder).itemView;
        i.d(view, "null cannot be cast to non-null type com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter.CategoryFilterBarView");
        final CategoryFilterBarView categoryFilterBarView = (CategoryFilterBarView) view;
        categoryFilterBarView.bindData(dVar.U0(), new p<zz.a, Integer, l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter.CategoryFilterAppBarDelegate.onBindViewHolder.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                invoke((zz.a) obj2, ((Number) obj3).intValue());
                return l.a;
            }

            public final void invoke(@NotNull zz.a aVar, int i2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-554752322")) {
                    iSurgeon2.surgeon$dispatch("-554752322", new Object[]{this, aVar, Integer.valueOf(i2)});
                } else {
                    i.f(aVar, "clickedItem");
                    CategoryFilterAppBarDelegate.s(CategoryFilterAppBarDelegate.this, aVar, i2, dVar);
                }
            }
        });
        dVar.X0(new kv1.l<List<? extends zz.a>, l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter.CategoryFilterAppBarDelegate.onBindViewHolder.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((List<zz.a>) obj2);
                return l.a;
            }

            public final void invoke(@NotNull List<zz.a> list) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "548566648")) {
                    iSurgeon2.surgeon$dispatch("548566648", new Object[]{this, list});
                } else {
                    i.f(list, "updatedItems");
                    categoryFilterBarView.updateOptimistic(list);
                }
            }
        });
        this.d.e(dVar.U0(), dVar.V0());
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1502962093")) {
            return (CategoryFilterHolder) iSurgeon.surgeon$dispatch("1502962093", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        CategoryFilterBarView categoryFilterBarView = new CategoryFilterBarView(context, null, 0, 6, null);
        categoryFilterBarView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new CategoryFilterHolder(categoryFilterBarView);
    }
}
