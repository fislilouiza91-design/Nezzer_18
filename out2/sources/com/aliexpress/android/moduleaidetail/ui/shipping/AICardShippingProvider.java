package com.aliexpress.android.moduleaidetail.ui.shipping;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.ui.dialog.e0;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.android.moduleaidetail.ui.g0;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.moduleaidetail.viewmodel.sku.SkuStateManager;
import com.aliexpress.component.ship.service.IShippingService;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.aliexpress.service.nav.Nav;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AICardShippingProvider extends st.a<e> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final j50.a a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/shipping/AICardShippingProvider$AICardShippingHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/shipping/e;", "a", "b", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AICardShippingHolder extends AIDetailBaseHolder<e> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final kotlin.e e;

        @Nullable
        public e f;
        public boolean g;
        public boolean h;
        public int i;

        @NotNull
        public Object j;

        @Nullable
        public RecyclerView k;

        @Nullable
        public ImageView l;

        @Nullable
        public ImageView m;

        @Nullable
        public a n;

        @Nullable
        public PagerSnapHelper o;

        @Nullable
        public LinearLayoutManager p;

        @NotNull
        public final LinkedHashMap q;

        @NotNull
        public final LinkedHashSet r;

        @Nullable
        public final c s;

        public final class a extends RecyclerView.Adapter<b> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public Object a = EmptyList.INSTANCE;

            public a() {
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
            public final int getItemCount() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-447219386") ? ((Integer) iSurgeon.surgeon$dispatch("-447219386", new Object[]{this})).intValue() : this.a.size();
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                b bVar = (b) viewHolder;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1357057597")) {
                    iSurgeon.surgeon$dispatch("1357057597", new Object[]{this, bVar, Integer.valueOf(i)});
                } else {
                    i.f(bVar, "holder");
                    bVar.S(i, (SelectedShippingInfo) this.a.get(i));
                }
            }

            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-735024807")) {
                    return (b) iSurgeon.surgeon$dispatch("-735024807", new Object[]{this, viewGroup, Integer.valueOf(i)});
                }
                View viewB = c8.a.b(2131558669, viewGroup, viewGroup, "parent", false);
                i.e(viewB, "view");
                return AICardShippingHolder.this.new b(viewB);
            }

            public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
                b bVar = (b) viewHolder;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "395489950")) {
                    iSurgeon.surgeon$dispatch("395489950", new Object[]{this, bVar});
                    return;
                }
                i.f(bVar, "holder");
                super.onViewRecycled(bVar);
                bVar.T();
            }

            public final void submitList(@NotNull List<SelectedShippingInfo> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-746022540")) {
                    iSurgeon.surgeon$dispatch("-746022540", new Object[]{this, list});
                } else {
                    this.a = list;
                    notifyDataSetChanged();
                }
            }
        }

        public final class b extends RecyclerView.ViewHolder {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final FrameLayout a;

            public static final class a implements he0.a {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public final /* synthetic */ AICardShippingHolder a;
                public final /* synthetic */ int b;

                public a(AICardShippingHolder aICardShippingHolder, int i) {
                    this.a = aICardShippingHolder;
                    this.b = i;
                }

                @Override // he0.a
                public final void a(@NotNull SelectedShippingInfo selectedShippingInfo) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1601440020")) {
                        iSurgeon.surgeon$dispatch("-1601440020", new Object[]{this, selectedShippingInfo});
                    } else {
                        i.f(selectedShippingInfo, "selectedShippingInfo");
                        AICardShippingHolder.b0(this.a, this.b);
                    }
                }
            }

            public b(View view) {
                super(view);
                View viewFindViewById = view.findViewById(2131363478);
                i.e(viewFindViewById, "view.findViewById(R.id.fl_card_shipping_item)");
                this.a = (FrameLayout) viewFindViewById;
            }

            public final void S(int i, @NotNull SelectedShippingInfo selectedShippingInfo) {
                he0.b shippingViewEngine;
                Object obj;
                IGalaxyComponent data;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-257431830")) {
                    iSurgeon.surgeon$dispatch("-257431830", new Object[]{this, selectedShippingInfo, Integer.valueOf(i)});
                    return;
                }
                i.f(selectedShippingInfo, "shippingInfo");
                Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                RecyclerView.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
                String string = null;
                RecyclerView.LayoutParams layoutParams2 = layoutParams instanceof RecyclerView.LayoutParams ? layoutParams : null;
                if (layoutParams2 == null) {
                    layoutParams2 = new RecyclerView.LayoutParams(-2, -2);
                }
                if (selectedShippingInfo.getUnreachable()) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).width = com.aliexpress.service.utils.a.i(context) - com.aliexpress.service.utils.a.a(context, 32.0f);
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).width = com.aliexpress.service.utils.a.a(context, 248.0f);
                }
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = -1;
                ((RecyclerView.ViewHolder) this).itemView.setLayoutParams(layoutParams2);
                FrameLayout frameLayout = this.a;
                frameLayout.removeAllViews();
                AICardShippingHolder aICardShippingHolder = AICardShippingHolder.this;
                IShippingService iShippingServiceA0 = AICardShippingHolder.a0(aICardShippingHolder);
                if (iShippingServiceA0 != null) {
                    i.e(context, "context");
                    shippingViewEngine = iShippingServiceA0.getShippingViewEngine(context, 6, new a(aICardShippingHolder, i));
                } else {
                    shippingViewEngine = null;
                }
                if (shippingViewEngine != null) {
                    aICardShippingHolder.q.put(Integer.valueOf(i), shippingViewEngine);
                    View viewE = shippingViewEngine.e();
                    if (viewE != null) {
                        frameLayout.addView(viewE);
                    }
                    e eVar = aICardShippingHolder.f;
                    shippingViewEngine.c(selectedShippingInfo, (eVar == null || (data = eVar.getData()) == null) ? null : data.getFields());
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2063060667")) {
                        iSurgeon2.surgeon$dispatch("-2063060667", new Object[]{this, selectedShippingInfo});
                        return;
                    }
                    if (x50.a.a.b()) {
                        Map<String, Object> bizDataMap = selectedShippingInfo.getBizDataMap();
                        if (bizDataMap != null && (obj = bizDataMap.get("deliveryOptionCode")) != null) {
                            string = obj.toString();
                        }
                        if (aICardShippingHolder.r.add(string)) {
                            AICardShippingHolder.c0(aICardShippingHolder, selectedShippingInfo, "DetailShipping_options", 1);
                        }
                    }
                }
            }

            public final void T() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "396455048")) {
                    iSurgeon.surgeon$dispatch("396455048", new Object[]{this});
                } else {
                    this.a.removeAllViews();
                }
            }
        }

        public static final class c {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public c() {
            }

            public final void a(int i, @NotNull SelectedShippingInfo selectedShippingInfo) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "67343194")) {
                    iSurgeon.surgeon$dispatch("67343194", new Object[]{this, Integer.valueOf(i), selectedShippingInfo});
                    return;
                }
                he0.b bVar = (he0.b) AICardShippingHolder.this.q.get(Integer.valueOf(i));
                if (bVar != null) {
                    bVar.a(false);
                }
            }

            public final void b(int i, @NotNull SelectedShippingInfo selectedShippingInfo) {
                AIProductDetailViewModel aIProductDetailViewModelN0;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-301256581")) {
                    iSurgeon.surgeon$dispatch("-301256581", new Object[]{this, Integer.valueOf(i), selectedShippingInfo});
                    return;
                }
                AICardShippingHolder aICardShippingHolder = AICardShippingHolder.this;
                he0.b bVar = (he0.b) aICardShippingHolder.q.get(Integer.valueOf(i));
                if (bVar != null) {
                    bVar.a(true);
                }
                AICardShippingHolder.c0(aICardShippingHolder, selectedShippingInfo, "DetailShipping_option_click", 0);
                e eVar = aICardShippingHolder.f;
                if (eVar == null || (aIProductDetailViewModelN0 = eVar.N0()) == null) {
                    return;
                }
                aIProductDetailViewModelN0.d4(selectedShippingInfo);
                aIProductDetailViewModelN0.D3(selectedShippingInfo.getSelectedShippingCode());
            }
        }

        public AICardShippingHolder(@NotNull View view, @Nullable j50.a aVar) {
            super(view, aVar);
            this.e = kotlin.f.b(new kv1.a<IShippingService>() { // from class: com.aliexpress.android.moduleaidetail.ui.shipping.AICardShippingProvider$AICardShippingHolder$shippingService$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final IShippingService m745invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "-244394978") ? (IShippingService) iSurgeon.surgeon$dispatch("-244394978", new Object[]{this}) : (IShippingService) com.alibaba.droid.ripper.c.getServiceInstance(IShippingService.class);
                }
            });
            this.j = EmptyList.INSTANCE;
            this.q = new LinkedHashMap();
            this.r = new LinkedHashSet();
            this.s = new c();
        }

        /* JADX WARN: Code duplicated, block: B:59:0x00e9  */
        public static void X(AICardShippingHolder aICardShippingHolder, List list) {
            final int iIntValue;
            Object obj;
            IGalaxyComponent data;
            JSONObject fields;
            final LinearLayoutManager linearLayoutManager;
            final PagerSnapHelper pagerSnapHelper;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-35186630")) {
                iSurgeon.surgeon$dispatch("-35186630", new Object[]{aICardShippingHolder, list});
                return;
            }
            i.f(aICardShippingHolder, "this$0");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "407671188")) {
                iSurgeon2.surgeon$dispatch("407671188", new Object[]{aICardShippingHolder, list});
                return;
            }
            aICardShippingHolder.h = false;
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            ArrayList arrayListE = y.E(list);
            aICardShippingHolder.j = arrayListE;
            aICardShippingHolder.q.clear();
            Iterator it = arrayListE.iterator();
            while (it.hasNext()) {
                if (((SelectedShippingInfo) it.next()).getUnreachable()) {
                    aICardShippingHolder.h = true;
                }
            }
            a aVar = aICardShippingHolder.n;
            if (aVar != null) {
                aVar.submitList(arrayListE);
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1489199803")) {
                iIntValue = ((Integer) iSurgeon3.surgeon$dispatch("1489199803", new Object[]{aICardShippingHolder, arrayListE})).intValue();
            } else {
                e eVar = aICardShippingHolder.f;
                String string = (eVar == null || (data = eVar.getData()) == null || (fields = data.getFields()) == null) ? null : fields.getString("selectedDeliveryOptionCode");
                if (string == null || w.E(string)) {
                    iIntValue = 0;
                } else {
                    Iterator it2 = arrayListE.iterator();
                    int i = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            iIntValue = -1;
                            break;
                        }
                        Map<String, Object> bizDataMap = ((SelectedShippingInfo) it2.next()).getBizDataMap();
                        String string2 = (bizDataMap == null || (obj = bizDataMap.get("deliveryOptionCode")) == null) ? null : obj.toString();
                        if (string2 != null && !w.E(string2) && string2.equals(string)) {
                            iIntValue = i;
                            break;
                        }
                        i++;
                    }
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                }
            }
            aICardShippingHolder.i = iIntValue;
            aICardShippingHolder.f0(iIntValue, arrayListE.size());
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-320285662")) {
                iSurgeon4.surgeon$dispatch("-320285662", new Object[]{aICardShippingHolder, Integer.valueOf(iIntValue)});
            } else {
                final RecyclerView recyclerView = aICardShippingHolder.k;
                if (recyclerView != null && (linearLayoutManager = aICardShippingHolder.p) != null && (pagerSnapHelper = aICardShippingHolder.o) != null) {
                    linearLayoutManager.scrollToPositionWithOffset(iIntValue, 0);
                    recyclerView.post(new Runnable() { // from class: com.aliexpress.android.moduleaidetail.ui.shipping.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            AICardShippingProvider.AICardShippingHolder.Z(linearLayoutManager, iIntValue, pagerSnapHelper, recyclerView);
                        }
                    });
                }
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "992496610")) {
                iSurgeon5.surgeon$dispatch("992496610", new Object[]{aICardShippingHolder});
            } else if (x50.a.a.b() && !aICardShippingHolder.g) {
                aICardShippingHolder.g = true;
                p50.b.a.b(null, aICardShippingHolder.h ? "logistics_empty_exp_v2" : "DetailShipping_v2", 1, aICardShippingHolder.d0(), aICardShippingHolder.h);
            }
        }

        public static void Y(e eVar, AICardShippingHolder aICardShippingHolder, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1233943362")) {
                iSurgeon.surgeon$dispatch("1233943362", new Object[]{eVar, aICardShippingHolder, view});
                return;
            }
            i.f(aICardShippingHolder, "this$0");
            Nav.d(((RecyclerView.ViewHolder) aICardShippingHolder).itemView.getContext()).C(eVar.N0().B1(eVar.T0())).z("https://m.aliexpress.com/app/shipping.htm");
            p50.b.a.b(null, "DetailShipping_clk_v2", 0, null, aICardShippingHolder.h);
        }

        public static void Z(LinearLayoutManager linearLayoutManager, int i, PagerSnapHelper pagerSnapHelper, RecyclerView recyclerView) {
            int[] iArrCalculateDistanceToFinalSnap;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2146553414")) {
                iSurgeon.surgeon$dispatch("2146553414", new Object[]{linearLayoutManager, Integer.valueOf(i), pagerSnapHelper, recyclerView});
                return;
            }
            i.f(linearLayoutManager, "$lm");
            i.f(pagerSnapHelper, "$sh");
            i.f(recyclerView, "$rv");
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(i);
            if (viewFindViewByPosition == null || (iArrCalculateDistanceToFinalSnap = pagerSnapHelper.calculateDistanceToFinalSnap(linearLayoutManager, viewFindViewByPosition)) == null) {
                return;
            }
            int i2 = iArrCalculateDistanceToFinalSnap[0];
            if (i2 == 0 && iArrCalculateDistanceToFinalSnap[1] == 0) {
                return;
            }
            recyclerView.scrollBy(i2, iArrCalculateDistanceToFinalSnap[1]);
        }

        public static final IShippingService a0(AICardShippingHolder aICardShippingHolder) {
            aICardShippingHolder.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2024671814") ? (IShippingService) iSurgeon.surgeon$dispatch("2024671814", new Object[]{aICardShippingHolder}) : (IShippingService) aICardShippingHolder.e.getValue();
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
        public static final void b0(AICardShippingHolder aICardShippingHolder, int i) {
            PagerSnapHelper pagerSnapHelper;
            RecyclerView recyclerView;
            SelectedShippingInfo selectedShippingInfo;
            c cVar;
            int i2;
            aICardShippingHolder.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1670075223")) {
                iSurgeon.surgeon$dispatch("1670075223", new Object[]{aICardShippingHolder, Integer.valueOf(i)});
                return;
            }
            LinearLayoutManager linearLayoutManager = aICardShippingHolder.p;
            if (linearLayoutManager == null || (pagerSnapHelper = aICardShippingHolder.o) == null || (recyclerView = aICardShippingHolder.k) == null) {
                return;
            }
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(i);
            if (viewFindViewByPosition != null) {
                int[] iArrCalculateDistanceToFinalSnap = pagerSnapHelper.calculateDistanceToFinalSnap(linearLayoutManager, viewFindViewByPosition);
                if (iArrCalculateDistanceToFinalSnap == null || ((i2 = iArrCalculateDistanceToFinalSnap[0]) == 0 && iArrCalculateDistanceToFinalSnap[1] == 0)) {
                    aICardShippingHolder.e0(i);
                } else {
                    recyclerView.smoothScrollBy(i2, iArrCalculateDistanceToFinalSnap[1]);
                }
            } else {
                recyclerView.smoothScrollToPosition(i);
            }
            if (i != aICardShippingHolder.i || (selectedShippingInfo = (SelectedShippingInfo) y.J(i, (List) aICardShippingHolder.j)) == null || (cVar = aICardShippingHolder.s) == null) {
                return;
            }
            cVar.b(i, selectedShippingInfo);
        }

        public static final void c0(AICardShippingHolder aICardShippingHolder, SelectedShippingInfo selectedShippingInfo, String str, int i) {
            aICardShippingHolder.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1655846180")) {
                iSurgeon.surgeon$dispatch("1655846180", new Object[]{aICardShippingHolder, selectedShippingInfo, str, Integer.valueOf(i)});
            } else {
                p50.b.a.b(selectedShippingInfo, str, i, aICardShippingHolder.d0(), selectedShippingInfo.getUnreachable());
            }
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            e eVar = (e) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1065295224")) {
                iSurgeon.surgeon$dispatch("1065295224", new Object[]{this, eVar});
                return;
            }
            if (eVar == null) {
                return;
            }
            this.f = eVar;
            RemoteImageView remoteImageViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364151);
            ImageView imageView = (ImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364150);
            this.k = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131366146);
            this.l = (ImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364247);
            this.m = (ImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364248);
            String strV0 = eVar.V0();
            if (strV0 != null) {
                remoteImageViewFindViewById.load(strV0);
            }
            if (com.aliexpress.service.utils.a.p(((RecyclerView.ViewHolder) this).itemView.getContext())) {
                imageView.setRotation(180.0f);
            }
            e0 e0Var = new e0(eVar, this, 1);
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(e0Var);
            remoteImageViewFindViewById.setOnClickListener(e0Var);
            imageView.setOnClickListener(e0Var);
            if (this.n == null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-997831165")) {
                    iSurgeon2.surgeon$dispatch("-997831165", new Object[]{this});
                } else {
                    RecyclerView recyclerView = this.k;
                    if (recyclerView != null) {
                        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(((RecyclerView.ViewHolder) this).itemView.getContext(), 0, false);
                        this.p = linearLayoutManager;
                        recyclerView.setLayoutManager(linearLayoutManager);
                        a aVar2 = new a();
                        this.n = aVar2;
                        recyclerView.setAdapter(aVar2);
                        PagerSnapHelper pagerSnapHelper = new PagerSnapHelper();
                        this.o = pagerSnapHelper;
                        pagerSnapHelper.attachToRecyclerView(recyclerView);
                        recyclerView.addOnScrollListener(new com.aliexpress.android.moduleaidetail.ui.shipping.b(this));
                    }
                }
            }
            x context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            x xVar = context instanceof x ? context : null;
            if (xVar == null) {
                return;
            }
            eVar.W0().l(xVar);
            eVar.W0().f(xVar, new g0(this, 1));
            if (eVar.U0() != null) {
                eVar.X0();
            }
        }

        public final String d0() {
            AIProductDetailViewModel aIProductDetailViewModelN0;
            SkuStateManager skuStateManagerX2;
            androidx.lifecycle.e0<c60.c> e0VarV;
            c60.c cVar;
            String string;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1547567825")) {
                return (String) iSurgeon.surgeon$dispatch("-1547567825", new Object[]{this});
            }
            e eVar = this.f;
            return (eVar == null || (aIProductDetailViewModelN0 = eVar.N0()) == null || (skuStateManagerX2 = aIProductDetailViewModelN0.X2()) == null || (e0VarV = skuStateManagerX2.v()) == null || (cVar = (c60.c) e0VarV.d()) == null || (string = Integer.valueOf(cVar.h()).toString()) == null) ? "null" : string;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
        public final void e0(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1846525395")) {
                iSurgeon.surgeon$dispatch("1846525395", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            int i2 = this.i;
            if (i == i2) {
                return;
            }
            this.i = i;
            SelectedShippingInfo selectedShippingInfo = (SelectedShippingInfo) y.J(i2, (List) this.j);
            SelectedShippingInfo selectedShippingInfo2 = (SelectedShippingInfo) y.J(i, (List) this.j);
            c cVar = this.s;
            if (selectedShippingInfo != null && cVar != null) {
                cVar.a(i2, selectedShippingInfo);
            }
            if (selectedShippingInfo2 != null && cVar != null) {
                cVar.b(i, selectedShippingInfo2);
            }
            f0(i, this.j.size());
        }

        public final void f0(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-491252101")) {
                iSurgeon.surgeon$dispatch("-491252101", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            ImageView imageView = this.l;
            if (imageView != null) {
                imageView.setVisibility(i == 0 ? 8 : 0);
            }
            ImageView imageView2 = this.m;
            if (imageView2 == null) {
                return;
            }
            imageView2.setVisibility(i >= i2 - 1 ? 8 : 0);
        }
    }

    public AICardShippingProvider(@Nullable j50.a aVar) {
        this.a = aVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "106357474")) {
            return (AICardShippingHolder) iSurgeon.surgeon$dispatch("106357474", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558668, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new AICardShippingHolder(viewB, this.a);
    }
}
