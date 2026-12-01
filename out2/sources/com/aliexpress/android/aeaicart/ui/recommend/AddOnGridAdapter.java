package com.aliexpress.android.aeaicart.ui.recommend;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.x0;
import com.ahe.jscore.sdk.util.RemUtil;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import d5.f;
import d5.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Result;
import kotlin.collections.q;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AddOnGridAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final x0 a;

    @NotNull
    public final AddOnRecommendListPage$addOnGridAdapter$1 b;

    @NotNull
    public final AddOnRecommendListPage$addOnGridAdapter$2 c;
    public float d;

    @Nullable
    public RecyclerView e;

    @NotNull
    public a f;

    @NotNull
    public final ArrayList g;

    @Nullable
    public JSONObject h;

    @Nullable
    public AHETemplateItem i;

    @Nullable
    public JSONObject j;

    public interface a {

        /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.ui.recommend.AddOnGridAdapter$a$a, reason: collision with other inner class name */
        public static final class C0032a implements a {

            @NotNull
            public static final C0032a a = new C0032a();
        }

        public static final class b implements a {

            @NotNull
            public static final b a = new b();
        }

        public static final class c implements a {

            @NotNull
            public static final c a = new c();
        }
    }

    public AddOnGridAdapter(@NotNull x0 x0Var, @NotNull AddOnRecommendListPage$addOnGridAdapter$1 addOnRecommendListPage$addOnGridAdapter$1, @NotNull AddOnRecommendListPage$addOnGridAdapter$2 addOnRecommendListPage$addOnGridAdapter$2) {
        this.a = x0Var;
        this.b = addOnRecommendListPage$addOnGridAdapter$1;
        this.c = addOnRecommendListPage$addOnGridAdapter$2;
        x0Var.o(new g() { // from class: com.aliexpress.android.aeaicart.ui.recommend.c
            public final void onNotificationListener(d5.c cVar) {
                AddOnGridAdapter.p(this.a, cVar);
            }
        });
        this.f = a.b.a;
        this.g = new ArrayList();
    }

    public static void p(AddOnGridAdapter addOnGridAdapter, d5.c cVar) {
        AHETemplateItem aHETemplateItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1300310058")) {
            iSurgeon.surgeon$dispatch("-1300310058", new Object[]{addOnGridAdapter, cVar});
            return;
        }
        i.f(addOnGridAdapter, "this$0");
        ArrayList arrayList = cVar.a;
        if (arrayList != null) {
            Iterator it = y.E(arrayList).iterator();
            while (it.hasNext()) {
                addOnGridAdapter.v((AHETemplateItem) it.next());
            }
        }
        ArrayList arrayList2 = cVar.c;
        if (arrayList2 != null) {
            for (f fVar : y.E(arrayList2)) {
                if (fVar.c == 1000 && (aHETemplateItem = fVar.a) != null) {
                    addOnGridAdapter.v(addOnGridAdapter.a.f(aHETemplateItem));
                }
            }
        }
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2091832304") ? ((Integer) iSurgeon.surgeon$dispatch("-2091832304", new Object[]{this})).intValue() : this.g.size() + 1;
    }

    public final int getItemViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "567910071")) {
            return ((Integer) iSurgeon.surgeon$dispatch("567910071", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        if (i == 0) {
            return 2147483646;
        }
        if (i == getItemCount() - 1) {
            return Integer.MAX_VALUE;
        }
        pu.a.C0184a c0184aC = ((pu.a) this.g.get(i)).c();
        if (c0184aC != null) {
            return c0184aC.a();
        }
        return -1;
    }

    public final void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "566767190")) {
            iSurgeon.surgeon$dispatch("566767190", new Object[]{this, recyclerView});
            return;
        }
        i.f(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.e = recyclerView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.aliexpress.android.aeaicart.ui.recommend.AddOnGridAdapter$onBindViewHolder$1] */
    public final void onBindViewHolder(@NotNull RecyclerView.ViewHolder viewHolder, int i) {
        Map<String, Object> mapA;
        Object obj;
        String string;
        Integer numH;
        JSONObject jSONObject;
        int iIntValue = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-450056471")) {
            iSurgeon.surgeon$dispatch("-450056471", new Object[]{this, viewHolder, Integer.valueOf(i)});
            return;
        }
        i.f(viewHolder, "holder");
        if (viewHolder instanceof ru.c) {
            StaggeredGridLayoutManager.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            i.d(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            layoutParams.setFullSpan(true);
            ((ru.c) viewHolder).S((String) invoke());
            return;
        }
        if (viewHolder instanceof ru.a) {
            StaggeredGridLayoutManager.LayoutParams layoutParams2 = viewHolder.itemView.getLayoutParams();
            i.d(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            layoutParams2.setFullSpan(true);
            ((ru.a) viewHolder).T(this.f, new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.recommend.AddOnGridAdapter.onBindViewHolder.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m117invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m117invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-404467505")) {
                        iSurgeon2.surgeon$dispatch("-404467505", new Object[]{this});
                    } else {
                        invoke();
                    }
                }
            });
            return;
        }
        if (viewHolder instanceof ru.b) {
            ru.b bVar = (ru.b) viewHolder;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1469806371")) {
                iSurgeon2.surgeon$dispatch("1469806371", new Object[]{this, bVar, Integer.valueOf(i)});
                return;
            }
            AHERootView aHERootViewS = bVar.S();
            if (aHERootViewS == null) {
                return;
            }
            int iC = AHEWidgetNode.AHEMeasureSpec.c((int) RemUtil.rem2px(this.d), 1073741824);
            Object objA = ((pu.a) this.g.get(i)).a();
            JSONObject jSONObject2 = objA instanceof JSONObject ? (JSONObject) objA : null;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1059717247")) {
                iIntValue = ((Integer) iSurgeon3.surgeon$dispatch("-1059717247", new Object[]{this, jSONObject2})).intValue();
            } else {
                String string2 = (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("productBaseView")) == null) ? null : jSONObject.getString("itemId");
                if (string2 != null && (mapA = com.aliexpress.android.aeaicart.repo.repository.a.a.a(CartScene.Default.INSTANCE)) != null) {
                    Object obj2 = mapA.get("selectedItem");
                    Map map = obj2 instanceof Map ? (Map) obj2 : null;
                    if (map != null && (obj = map.get(string2)) != null && (string = obj.toString()) != null && (numH = s.h(string)) != null) {
                        iIntValue = numH.intValue();
                    }
                }
            }
            JSONObject jSONObject3 = new JSONObject(jSONObject2);
            jSONObject3.put("selectedCount", String.valueOf(iIntValue));
            jSONObject3.put("recommendGlobalData", this.h);
            jSONObject3.put("pageTrace", this.j);
            f0 f0VarR = this.a.r(aHERootViewS.getContext(), jSONObject3, aHERootViewS, iC, o6.d.e(), (Object) null);
            if (f0VarR == null || !f0VarR.c()) {
                return;
            }
            Objects.toString(f0VarR);
        }
    }

    @NotNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85609171")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-85609171", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        i.f(viewGroup, "parent");
        switch (i) {
            case 2147483646:
                View viewA = ag0.i.a(viewGroup, 2131559436, viewGroup, false);
                i.e(viewA, "titleView");
                return new ru.c(viewA);
            case Integer.MAX_VALUE:
                View viewA2 = ag0.i.a(viewGroup, 2131559435, viewGroup, false);
                i.e(viewA2, "footerView");
                return new ru.a(viewA2);
            default:
                ru.b bVar = new ru.b(new FrameLayout(viewGroup.getContext()), this.a);
                AHETemplateItem aHETemplateItem = this.i;
                if (aHETemplateItem != null) {
                    bVar.T(aHETemplateItem);
                }
                return bVar;
        }
    }

    public final void q(int i) {
        l lVar;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-574497094")) {
            iSurgeon.surgeon$dispatch("-574497094", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (i >= 0) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                return;
            }
            try {
                if (((pu.a) arrayList.get(i)).b()) {
                    return;
                }
                RecyclerView recyclerView = this.e;
                if (recyclerView == null || (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i)) == null) {
                    lVar = null;
                } else {
                    if (viewHolderFindViewHolderForAdapterPosition instanceof ru.b) {
                        ru.b.U((ru.b) viewHolderFindViewHolderForAdapterPosition);
                    }
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-587106649")) {
                        iSurgeon2.surgeon$dispatch("-587106649", new Object[]{this, Integer.valueOf(i)});
                    } else if (i >= 0 && i < arrayList.size()) {
                        ((pu.a) arrayList.get(i)).d();
                    }
                    lVar = l.a;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public final void s(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2137655874")) {
            iSurgeon.surgeon$dispatch("-2137655874", new Object[]{this, Float.valueOf(f)});
        } else {
            this.d = f;
        }
    }

    public final void setRecommendGlobalData(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1563509644")) {
            iSurgeon.surgeon$dispatch("-1563509644", new Object[]{this, jSONObject});
        } else {
            this.h = jSONObject;
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void t(@NotNull List<pu.a> list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "758185672")) {
            iSurgeon.surgeon$dispatch("758185672", new Object[]{this, list, Boolean.valueOf(z)});
            return;
        }
        i.f(list, AHEWrapperView.DATA);
        ArrayList arrayList = this.g;
        if (z) {
            int itemCount = getItemCount() - 1;
            arrayList.addAll(list);
            notifyItemRangeInserted(itemCount, list.size());
        } else {
            arrayList.clear();
            arrayList.add(new pu.a(null, null));
            arrayList.addAll(list);
            notifyDataSetChanged();
        }
    }

    public final void u(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "369446433")) {
            iSurgeon.surgeon$dispatch("369446433", new Object[]{this, jSONObject});
        } else {
            this.j = jSONObject;
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void v(AHETemplateItem aHETemplateItem) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1533440344")) {
            iSurgeon.surgeon$dispatch("-1533440344", new Object[]{this, aHETemplateItem});
        } else {
            if (aHETemplateItem == null || this.a.f(aHETemplateItem) == null || (str = aHETemplateItem.name) == null || str.length() <= 0) {
                return;
            }
            notifyDataSetChanged();
        }
    }

    public final void w(@NotNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-140426419")) {
            iSurgeon.surgeon$dispatch("-140426419", new Object[]{this, aHETemplateItem});
            return;
        }
        i.f(aHETemplateItem, IGlobalHouyiService.Constant.TYPE_AHE);
        this.i = aHETemplateItem;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-154818502")) {
            iSurgeon2.surgeon$dispatch("-154818502", new Object[]{this, aHETemplateItem});
            return;
        }
        x0 x0Var = this.a;
        AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
        if (aHETemplateItemF == null || aHETemplateItemF.version != aHETemplateItem.version) {
            x0Var.e(q.b(aHETemplateItem));
        }
    }

    public final void x(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1786844472")) {
            iSurgeon.surgeon$dispatch("-1786844472", new Object[]{this, aVar});
        } else {
            this.f = aVar;
            notifyItemChanged(getItemCount() - 1);
        }
    }
}
