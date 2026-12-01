package com.aliexpress.android.aesearch.category.module.categorynav;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.f0;
import androidx.lifecycle.z0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.usecase.a0;
import hx.m;
import hx.n;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xw.f;
import xw.g;
import xw.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CategoryNavModule extends ey.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final a0 c = new a0();

    @Nullable
    public RecyclerView d;

    public static void m(a aVar, e eVar, CategoryNavModule categoryNavModule, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-272949012")) {
            iSurgeon.surgeon$dispatch("-272949012", new Object[]{aVar, eVar, categoryNavModule, list});
            return;
        }
        i.f(categoryNavModule, "this$0");
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = d.a("CategoryNav", ": ", "[nav/render] submitList size=", sb);
            sbA.append(list.size());
            sbA.append(" selected=");
            Integer num = (Integer) eVar.N0().d();
            if (num == null) {
                num = 0;
            }
            sbA.append(num.intValue());
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        i.e(list, "tabs");
        Integer num2 = (Integer) eVar.N0().d();
        if (num2 == null) {
            num2 = 0;
        }
        aVar.p(num2.intValue(), list);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "514950872")) {
            iSurgeon2.surgeon$dispatch("514950872", new Object[]{categoryNavModule, list});
        } else {
            if (list.isEmpty()) {
                return;
            }
            for (a0.a aVar2 : categoryNavModule.c.c(list)) {
                ke.i.f("Page_Category_MainPage", aVar2.b(), aVar2.a());
            }
        }
    }

    public static void n(a aVar, CategoryNavModule categoryNavModule, Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "865088443")) {
            iSurgeon.surgeon$dispatch("865088443", new Object[]{aVar, categoryNavModule, num});
            return;
        }
        i.f(categoryNavModule, "this$0");
        i.e(num, "position");
        aVar.q(num.intValue());
        RecyclerView recyclerView = categoryNavModule.d;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(num.intValue());
        }
    }

    public static final void o(CategoryNavModule categoryNavModule, e eVar, m mVar, int i) {
        categoryNavModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1213970266")) {
            iSurgeon.surgeon$dispatch("1213970266", new Object[]{categoryNavModule, eVar, mVar, Integer.valueOf(i)});
            return;
        }
        eVar.S0(i);
        categoryNavModule.i(new g(i, mVar.c()), "category_tab_selected");
        JSONObject jSONObjectA = mVar.a();
        categoryNavModule.i(new f(i, jSONObjectA != null ? jSONObjectA.toJSONString() : null), "category_tab_click");
        a0.a aVarB = categoryNavModule.c.b(mVar, i);
        ke.i.F("Page_Category_MainPage", aVarB.b(), aVarB.a());
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [com.aliexpress.android.aesearch.category.module.categorynav.CategoryNavModule$onCreate$adapter$1] */
    @Override // ey.b
    public final void d(@NotNull ey.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1097548802")) {
            iSurgeon.surgeon$dispatch("-1097548802", new Object[]{this, cVar});
            return;
        }
        ky.b bVar = ky.b.a;
        if (bVar.b()) {
            System.out.println((Object) c.a(new StringBuilder(), "CategoryNav", ": [nav/onCreate] module attach"));
        }
        final e eVar = (e) new z0(cVar.c()).a(e.class);
        ViewGroup viewGroup = (ViewGroup) new iy.a(cVar.d()).b(2131362668);
        if (viewGroup == null) {
            if (bVar.b()) {
                ky.b.a("CategoryNav");
                return;
            }
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1215431978")) {
            iSurgeon2.surgeon$dispatch("-1215431978", new Object[]{this, viewGroup});
        } else {
            int i = viewGroup.getContext().getResources().getDisplayMetrics().widthPixels;
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.width = (i * 186) / 750;
            viewGroup.setLayoutParams(layoutParams);
        }
        View viewInflate = LayoutInflater.from(cVar.d().getContext()).inflate(2131560099, viewGroup, false);
        viewGroup.removeAllViews();
        viewGroup.addView(viewInflate);
        final a aVar = new a(new p<m, Integer, l>() { // from class: com.aliexpress.android.aesearch.category.module.categorynav.CategoryNavModule$onCreate$adapter$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((m) obj, ((Number) obj2).intValue());
                return l.a;
            }

            public final void invoke(@NotNull m mVar, int i2) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1369317844")) {
                    iSurgeon3.surgeon$dispatch("1369317844", new Object[]{this, mVar, Integer.valueOf(i2)});
                } else {
                    i.f(mVar, "item");
                    CategoryNavModule.o(this.this$0, eVar, mVar, i2);
                }
            }
        });
        i.e(viewInflate, "view");
        RecyclerView recyclerViewB = new iy.a(viewInflate).b(2131362673);
        if (recyclerViewB != null) {
            recyclerViewB.setLayoutManager(new LinearLayoutManager(cVar.d().getContext()));
            recyclerViewB.setAdapter(aVar);
        } else {
            recyclerViewB = null;
        }
        this.d = recyclerViewB;
        if (recyclerViewB == null && bVar.b()) {
            ky.b.a("CategoryNav");
        }
        eVar.O0().f(cVar.c(), new f0() { // from class: com.aliexpress.android.aesearch.category.module.categorynav.b
            public final void onChanged(Object obj) {
                CategoryNavModule.m(aVar, eVar, this, (List) obj);
            }
        });
        eVar.N0().f(cVar.c(), new com.alibaba.global.payment.ui.fragments.f(aVar, this, 1));
        l("category_tabs_ready", new kv1.l<h, l>() { // from class: com.aliexpress.android.aesearch.category.module.categorynav.CategoryNavModule$onCreate$7
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((h) obj);
                return l.a;
            }

            public final void invoke(@Nullable h hVar) {
                n nVarA;
                n nVarA2;
                hx.b bVarB;
                JSONArray jSONArrayE;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1639127810")) {
                    iSurgeon3.surgeon$dispatch("-1639127810", new Object[]{this, hVar});
                    return;
                }
                if (ky.b.a.b()) {
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sbA = d.a("CategoryNav", ": ", "[nav/event] TABS_READY received, hasData=", sb);
                    sbA.append((hVar != null ? hVar.a() : null) != null);
                    sbA.append(", items=");
                    sbA.append((hVar == null || (nVarA2 = hVar.a()) == null || (bVarB = nVarA2.b()) == null || (jSONArrayE = bVarB.e()) == null) ? -1 : jSONArrayE.size());
                    sb.append(sbA.toString());
                    System.out.println((Object) sb.toString());
                }
                if (hVar == null || (nVarA = hVar.a()) == null) {
                    return;
                }
                eVar.P0(nVarA);
            }
        });
        l("category_page_selected", new kv1.l<xw.c, l>() { // from class: com.aliexpress.android.aesearch.category.module.categorynav.CategoryNavModule$onCreate$8
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((xw.c) obj);
                return l.a;
            }

            public final void invoke(@Nullable xw.c cVar2) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-188205844")) {
                    iSurgeon3.surgeon$dispatch("-188205844", new Object[]{this, cVar2});
                } else if (cVar2 != null) {
                    eVar.T0(cVar2.a());
                }
            }
        });
    }

    @Override // ey.b
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "118388653")) {
            iSurgeon.surgeon$dispatch("118388653", new Object[]{this});
            return;
        }
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.setAdapter((RecyclerView.Adapter) null);
        }
        this.d = null;
    }
}
