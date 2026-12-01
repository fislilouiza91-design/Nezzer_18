package com.aliexpress.android.aeaicart.ui.recommend;

import aa0.w;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import ba0.h;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.ahe.jscore.sdk.util.RemUtil;
import com.alibaba.aliexpresshd.home.ui.u;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.recommend.repo.AddOnPageSource;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AddOnRecommendListPage {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View a;

    @NotNull
    public final AddOnPageSource b;

    @Nullable
    public final JSONObject c;

    @NotNull
    public final RecyclerView d;

    @NotNull
    public final b e;

    @NotNull
    public final Rect f;

    @NotNull
    public final h g;
    public int h;
    public final int i;
    public final int j;

    @NotNull
    public final AddOnGridAdapter k;

    @NotNull
    public final Handler l;

    @Nullable
    public com.aliexpress.android.aeaicart.viewmodel.floor.a m;
    public boolean n;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ boolean b;

        public a(boolean z) {
            this.b = z;
        }

        public final void a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-655324601")) {
                iSurgeon.surgeon$dispatch("-655324601", new Object[]{this, str});
            } else {
                AddOnRecommendListPage.g(AddOnRecommendListPage.this);
            }
        }

        public final void b(@NotNull List<pu.a> list, @Nullable AHETemplateItem aHETemplateItem, @NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1223882200")) {
                iSurgeon.surgeon$dispatch("1223882200", new Object[]{this, list, aHETemplateItem, jSONObject});
            } else {
                i.f(list, "itemList");
                AddOnRecommendListPage.h(AddOnRecommendListPage.this, jSONObject, aHETemplateItem, list, this.b);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.aeaicart.ui.recommend.AddOnRecommendListPage$addOnGridAdapter$1] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.aliexpress.android.aeaicart.ui.recommend.AddOnRecommendListPage$addOnGridAdapter$2] */
    public AddOnRecommendListPage(@NotNull View view, @NotNull x0 x0Var, @NotNull AddOnPageSource addOnPageSource, @Nullable JSONObject jSONObject) {
        i.f(view, "itemView");
        this.a = view;
        this.b = addOnPageSource;
        this.c = jSONObject;
        RecyclerView recyclerViewFindViewById = view.findViewById(2131365750);
        RecyclerView recyclerView = recyclerViewFindViewById;
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        String strC = com.aliexpress.service.utils.a.c(view.getContext());
        i.e(strC, "getDeviceWidth(itemView.context)");
        layoutParams.width = Integer.parseInt(strC);
        layoutParams.height = -1;
        recyclerView.setLayoutParams(layoutParams);
        i.e(recyclerViewFindViewById, "itemView.findViewById<Re…Params = params\n        }");
        RecyclerView recyclerView2 = recyclerViewFindViewById;
        this.d = recyclerView2;
        this.e = new b(recyclerView2);
        this.f = new Rect();
        this.g = new h(this, 1);
        this.i = 5;
        int iA = com.aliexpress.service.utils.a.a(view.getContext(), 12.0f);
        this.j = iA;
        int iA2 = com.aliexpress.service.utils.a.a(view.getContext(), 6.0f);
        AddOnGridAdapter addOnGridAdapter = new AddOnGridAdapter(x0Var, new kv1.a<String>() { // from class: com.aliexpress.android.aeaicart.ui.recommend.AddOnRecommendListPage$addOnGridAdapter$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            public final String invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-865394995")) {
                    return (String) iSurgeon.surgeon$dispatch("-865394995", new Object[]{this});
                }
                com.aliexpress.android.aeaicart.viewmodel.floor.a aVar = this.this$0.m;
                if (aVar != null) {
                    return aVar.getTitle();
                }
                return null;
            }
        }, new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.recommend.AddOnRecommendListPage$addOnGridAdapter$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m119invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m119invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1417201554")) {
                    iSurgeon.surgeon$dispatch("1417201554", new Object[]{this});
                    return;
                }
                AddOnRecommendListPage addOnRecommendListPage = this.this$0;
                if (addOnRecommendListPage.m != null) {
                    addOnRecommendListPage.j(true);
                }
            }
        });
        this.k = addOnGridAdapter;
        this.l = new Handler(Looper.getMainLooper());
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2053369478")) {
            iSurgeon.surgeon$dispatch("2053369478", new Object[]{this});
            return;
        }
        recyclerView2.addItemDecoration(new com.aliexpress.android.aeaicart.ui.recommend.a(iA, iA2));
        recyclerView2.setItemViewCacheSize(40);
        recyclerView2.setAdapter(addOnGridAdapter);
        recyclerView2.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        recyclerView2.addOnScrollListener(new e(this));
        recyclerView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.aliexpress.android.aeaicart.ui.recommend.d
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                AddOnRecommendListPage.e(this.a, view2, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    public static void a(AddOnRecommendListPage addOnRecommendListPage, AddOnGridAdapter.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1223372438")) {
            iSurgeon.surgeon$dispatch("-1223372438", new Object[]{addOnRecommendListPage, aVar});
        } else {
            i.f(addOnRecommendListPage, "this$0");
            addOnRecommendListPage.k.x(aVar);
        }
    }

    public static void b(AddOnRecommendListPage addOnRecommendListPage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1867602467")) {
            iSurgeon.surgeon$dispatch("1867602467", new Object[]{addOnRecommendListPage});
            return;
        }
        i.f(addOnRecommendListPage, "this$0");
        try {
            gd0.a.C0119a.a(gd0.e.a.a(), "CartFilterRecommend", null, 6);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static void c(AddOnRecommendListPage addOnRecommendListPage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1122053507")) {
            iSurgeon.surgeon$dispatch("-1122053507", new Object[]{addOnRecommendListPage});
            return;
        }
        i.f(addOnRecommendListPage, "this$0");
        b bVar = addOnRecommendListPage.e;
        RecyclerView recyclerView = addOnRecommendListPage.d;
        Rect rect = addOnRecommendListPage.f;
        try {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            AddOnGridAdapter addOnGridAdapter = adapter instanceof AddOnGridAdapter ? (AddOnGridAdapter) adapter : null;
            if (addOnGridAdapter != null) {
                if (!recyclerView.getLocalVisibleRect(rect)) {
                    rect.setEmpty();
                }
                bVar.b(rect.top, rect.bottom);
                Iterator<T> it = bVar.a().iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    if (iIntValue < addOnRecommendListPage.k.getItemCount()) {
                        addOnGridAdapter.q(iIntValue);
                    }
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static void d(AddOnRecommendListPage addOnRecommendListPage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-304977594")) {
            iSurgeon.surgeon$dispatch("-304977594", new Object[]{addOnRecommendListPage});
            return;
        }
        i.f(addOnRecommendListPage, "this$0");
        try {
            gd0.e.a.a().q("CartFilterRecommend");
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static void e(AddOnRecommendListPage addOnRecommendListPage, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2001204730")) {
            iSurgeon.surgeon$dispatch("-2001204730", new Object[]{addOnRecommendListPage, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
        } else {
            i.f(addOnRecommendListPage, "this$0");
            addOnRecommendListPage.i();
        }
    }

    public static final int f(AddOnRecommendListPage addOnRecommendListPage, int[] iArr) {
        addOnRecommendListPage.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1793753675")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1793753675", new Object[]{addOnRecommendListPage, iArr})).intValue();
        }
        int length = iArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (i2 == 0) {
                i = iArr[i2];
            } else {
                int i3 = iArr[i2];
                if (i3 > i) {
                    i = i3;
                }
            }
        }
        return i;
    }

    public static final void g(AddOnRecommendListPage addOnRecommendListPage) {
        addOnRecommendListPage.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055603416")) {
            iSurgeon.surgeon$dispatch("1055603416", new Object[]{addOnRecommendListPage});
        } else {
            addOnRecommendListPage.n = false;
            addOnRecommendListPage.m(AddOnGridAdapter.a.C0032a.a);
        }
    }

    public static final void h(AddOnRecommendListPage addOnRecommendListPage, JSONObject jSONObject, AHETemplateItem aHETemplateItem, List list, boolean z) {
        Object obj;
        addOnRecommendListPage.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-454571160")) {
            iSurgeon.surgeon$dispatch("-454571160", new Object[]{addOnRecommendListPage, jSONObject, aHETemplateItem, list, Boolean.valueOf(z)});
            return;
        }
        AddOnGridAdapter.a.b bVar = AddOnGridAdapter.a.b.a;
        addOnRecommendListPage.m(bVar);
        AddOnGridAdapter addOnGridAdapter = addOnRecommendListPage.k;
        View view = addOnRecommendListPage.a;
        RecyclerView recyclerView = addOnRecommendListPage.d;
        if (!z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "753624513")) {
                iSurgeon2.surgeon$dispatch("753624513", new Object[]{addOnRecommendListPage, jSONObject, aHETemplateItem});
            } else {
                JSONObject jSONObject2 = jSONObject.getJSONObject("recommendGlobalData");
                Integer numValueOf = jSONObject2 != null ? Integer.valueOf(jSONObject2.getIntValue("spanCount")) : null;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1884301844")) {
                    iSurgeon3.surgeon$dispatch("-1884301844", new Object[]{addOnRecommendListPage, numValueOf});
                } else if (numValueOf != null && numValueOf.intValue() > 0) {
                    StaggeredGridLayoutManager layoutManager = recyclerView.getLayoutManager();
                    StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager instanceof StaggeredGridLayoutManager ? layoutManager : null;
                    if (staggeredGridLayoutManager != null) {
                        staggeredGridLayoutManager.setSpanCount(numValueOf.intValue());
                    }
                    String strC = com.aliexpress.service.utils.a.c(view.getContext());
                    i.e(strC, "getDeviceWidth(itemView.context)");
                    addOnGridAdapter.s(RemUtil.px2rem((Integer.parseInt(strC) - (addOnRecommendListPage.j * (numValueOf.intValue() + 1))) / numValueOf.intValue()));
                }
                if (aHETemplateItem != null) {
                    addOnGridAdapter.w(aHETemplateItem);
                }
                addOnGridAdapter.u(jSONObject.getJSONObject("trace"));
                if (jSONObject2 != null && !jSONObject2.isEmpty()) {
                    addOnGridAdapter.setRecommendGlobalData(jSONObject2);
                }
            }
            recyclerView.scrollToPosition(0);
        }
        recyclerView.postDelayed(new w(addOnRecommendListPage, 1), 1L);
        com.aliexpress.android.aeaicart.viewmodel.floor.a aVar = addOnRecommendListPage.m;
        if (aVar != null) {
            try {
                obj = Result.constructor-impl(jSONObject.getJSONObject("emptyResult"));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            JSONObject jSONObject3 = (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
            if (jSONObject3 != null && !jSONObject3.isEmpty()) {
                view.setVisibility(8);
                return;
            }
            view.setVisibility(0);
            if (!z) {
                aVar.b1();
            }
            JSONArray jSONArray = jSONObject.getJSONArray("fusionItems");
            if (jSONArray == null || jSONArray.isEmpty()) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1726018753")) {
                    iSurgeon4.surgeon$dispatch("-1726018753", new Object[]{addOnRecommendListPage});
                } else {
                    addOnRecommendListPage.n = true;
                    addOnRecommendListPage.m(bVar);
                }
            } else {
                addOnRecommendListPage.n = false;
            }
        }
        addOnGridAdapter.t(list, z);
        recyclerView.postDelayed(new u(addOnRecommendListPage, 1), 1L);
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1220057630")) {
            iSurgeon.surgeon$dispatch("-1220057630", new Object[]{this});
            return;
        }
        Handler handler = this.l;
        h hVar = this.g;
        handler.removeCallbacks(hVar);
        handler.post(hVar);
    }

    public final void j(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1501537535")) {
            iSurgeon.surgeon$dispatch("-1501537535", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z && this.n) {
            return;
        }
        this.n = true;
        m(AddOnGridAdapter.a.c.a);
        JSONObject jSONObject = this.c;
        Map mapQ = jSONObject != null ? i0.q(jSONObject) : null;
        this.b.c(z, mapQ instanceof Map ? mapQ : null, new a(z));
    }

    public final void k(@Nullable com.aliexpress.android.aeaicart.viewmodel.floor.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-878720224")) {
            iSurgeon.surgeon$dispatch("-878720224", new Object[]{this, aVar});
            return;
        }
        if (aVar == null) {
            return;
        }
        this.m = aVar;
        AddOnPageSource addOnPageSource = this.b;
        if (addOnPageSource.b().isEmpty()) {
            j(false);
        } else {
            this.k.t(addOnPageSource.b(), false);
        }
    }

    public final void l(@Nullable com.aliexpress.android.aeaicart.viewmodel.floor.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-273884219")) {
            iSurgeon.surgeon$dispatch("-273884219", new Object[]{this, aVar});
            return;
        }
        this.b.d();
        this.k.t(EmptyList.INSTANCE, false);
        k(aVar);
    }

    public final void m(AddOnGridAdapter.a aVar) {
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1783389277")) {
            iSurgeon.surgeon$dispatch("-1783389277", new Object[]{this, aVar});
        } else {
            this.d.post(new com.aliexpress.adc.prefetch.html.d(this, aVar, i));
        }
    }
}
