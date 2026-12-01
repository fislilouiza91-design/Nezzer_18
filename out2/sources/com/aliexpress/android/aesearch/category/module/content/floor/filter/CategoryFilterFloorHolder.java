package com.aliexpress.android.aesearch.category.module.content.floor.filter;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.category.usecase.r;
import com.aliexpress.android.aesearch.category.usecase.s;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aesearch/category/module/content/floor/filter/CategoryFilterFloorHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/aliexpress/android/aesearch/category/module/content/floor/filter/e;", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CategoryFilterFloorHolder extends ANCHolder<e> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final c a;

    @NotNull
    public final kv1.a<String> b;

    @NotNull
    public final q<String, String, JSONObject, l> c;

    @NotNull
    public final iy.a d;

    @NotNull
    public final r e;

    @NotNull
    public final f f;

    @NotNull
    public final s g;

    @Nullable
    public ScrollControllableLinearLayoutManager h;

    @Nullable
    public b i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CategoryFilterFloorHolder(@NotNull View view, @NotNull c cVar, @NotNull kv1.a<String> aVar, @NotNull q<? super String, ? super String, ? super JSONObject, l> qVar) {
        super(view);
        i.f(cVar, "sink");
        i.f(aVar, "categoryIdProvider");
        i.f(qVar, "onRefresh");
        this.a = cVar;
        this.b = aVar;
        this.c = qVar;
        this.d = new iy.a(view);
        this.e = new r();
        this.f = new f(0);
        this.g = new s();
    }

    public final void S() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "727924119")) {
            iSurgeon.surgeon$dispatch("727924119", new Object[]{this});
            return;
        }
        b bVar = this.i;
        if (bVar != null) {
            bVar.w();
        }
    }

    public final void T() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-880652454")) {
            iSurgeon.surgeon$dispatch("-880652454", new Object[]{this});
            return;
        }
        b bVar = this.i;
        if (bVar != null) {
            bVar.x();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.aliexpress.android.aesearch.category.module.content.floor.filter.CategoryFilterFloorHolder$onBind$filterAdapter$1] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) {
        e eVar = (e) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1808898372")) {
            iSurgeon.surgeon$dispatch("-1808898372", new Object[]{this, eVar});
            return;
        }
        StaggeredGridLayoutManager.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = layoutParams instanceof StaggeredGridLayoutManager.LayoutParams ? layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setFullSpan(true);
        }
        if (eVar == null) {
            return;
        }
        iy.a aVar2 = this.d;
        RecyclerView recyclerView = (RecyclerView) aVar2.b(2131362663);
        if (recyclerView == 0) {
            return;
        }
        ?? r4 = ((RecyclerView.ViewHolder) this).itemView.getLayoutDirection() == 1 ? 1 : 0;
        ScrollControllableLinearLayoutManager scrollControllableLinearLayoutManager = this.h;
        if (scrollControllableLinearLayoutManager == null) {
            Context context = recyclerView.getContext();
            i.e(context, "recycler.context");
            scrollControllableLinearLayoutManager = new ScrollControllableLinearLayoutManager(context, 0, false);
            scrollControllableLinearLayoutManager.a = true;
            this.h = scrollControllableLinearLayoutManager;
        }
        scrollControllableLinearLayoutManager.setReverseLayout((boolean) r4);
        scrollControllableLinearLayoutManager.k(true);
        recyclerView.setLayoutManager(scrollControllableLinearLayoutManager);
        recyclerView.setLayoutDirection(r4);
        recyclerView.setNestedScrollingEnabled(false);
        b bVar = new b(eVar, (String) this.b.invoke(), this.e, this.f, this.g, this.a, (CategoryFilterLineView) aVar2.b(2131362661), new kv1.l<Boolean, l>() { // from class: com.aliexpress.android.aesearch.category.module.content.floor.filter.CategoryFilterFloorHolder$onBind$filterAdapter$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return l.a;
            }

            public final void invoke(boolean z) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1888653793")) {
                    iSurgeon2.surgeon$dispatch("-1888653793", new Object[]{this, Boolean.valueOf(z)});
                    return;
                }
                ScrollControllableLinearLayoutManager scrollControllableLinearLayoutManager2 = this.this$0.h;
                if (scrollControllableLinearLayoutManager2 != null) {
                    scrollControllableLinearLayoutManager2.k(!z);
                }
            }
        }, this.c);
        this.i = bVar;
        recyclerView.setAdapter(bVar);
    }
}
