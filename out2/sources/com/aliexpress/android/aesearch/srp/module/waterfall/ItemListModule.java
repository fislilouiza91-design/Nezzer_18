package com.aliexpress.android.aesearch.srp.module.waterfall;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.z0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder;
import com.aliexpress.android.aesearch.srp.module.addcartoverlay.SRPAddCartOverlayModule;
import com.aliexpress.android.aesearch.srp.module.waterfall.types.LoadMoreState;
import com.aliexpress.android.aesearch.srp.page.SearchPageViewModel;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.myae.anc.ANCAHEAdapterDelegate;
import com.aliexpress.module.settings.service.ISettingService;
import com.aliexpress.service.nav.Nav;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.l;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$;
import kv1.p;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ItemListModule extends j00.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ItemListModuleViewModel d;

    @Nullable
    public SearchPageViewModel e;

    @Nullable
    public SRPAddCartOverlayModule f;

    @Nullable
    public ANCContainerView g;

    @Nullable
    public o10.a h;

    @Nullable
    public x0 i;

    @Nullable
    public tx.a j;

    @Nullable
    public com.aliexpress.android.aesearch.common.ahe.widget.player.b k;

    @Nullable
    public vm.b l;

    @Nullable
    public d m;

    @Nullable
    public tt.a n;

    @Nullable
    public d10.a o;
    public int p;

    @NotNull
    public final String c = "itemList";

    @NotNull
    public final j q = new j(new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$source$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m558invoke();
            return l.a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m558invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2129088598")) {
                iSurgeon.surgeon$dispatch("-2129088598", new Object[]{this});
            } else {
                this.this$0.k(null, "event_load_more");
            }
        }
    });

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoadMoreState.values().length];
            iArr[LoadMoreState.IDLE.ordinal()] = 1;
            iArr[LoadMoreState.LOADING.ordinal()] = 2;
            iArr[LoadMoreState.NO_MORE.ordinal()] = 3;
            iArr[LoadMoreState.ERROR.ordinal()] = 4;
            iArr[LoadMoreState.DISABLED.ordinal()] = 5;
            a = iArr;
        }
    }

    public static final class b implements dt.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final class a implements dt.b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ ItemListModule a;

            public a(ItemListModule itemListModule) {
                this.a = itemListModule;
            }

            @Override // dt.b
            public final void a() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1175385465")) {
                    iSurgeon.surgeon$dispatch("1175385465", new Object[]{this});
                    return;
                }
                ItemListModule itemListModule = this.a;
                ItemListModuleViewModel itemListModuleViewModel = itemListModule.d;
                if (itemListModuleViewModel == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                if (itemListModuleViewModel.a1() == LoadMoreState.IDLE) {
                    itemListModule.q.A(true);
                }
            }
        }

        public b() {
        }

        @Override // dt.c
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-683832991")) {
                iSurgeon.surgeon$dispatch("-683832991", new Object[]{this});
            } else {
                ItemListModule itemListModule = ItemListModule.this;
                itemListModule.q.u().f(new a(itemListModule));
            }
        }
    }

    public static final void A(ItemListModule itemListModule) {
        itemListModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-973339236")) {
            iSurgeon.surgeon$dispatch("-973339236", new Object[]{itemListModule});
        } else {
            itemListModule.q.u().e(new e(itemListModule));
        }
    }

    public static final void B(ItemListModule itemListModule, JSONObject jSONObject, kv1.l lVar) {
        itemListModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "140421146")) {
            iSurgeon.surgeon$dispatch("140421146", new Object[]{itemListModule, jSONObject, lVar});
            return;
        }
        try {
            ISettingService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(ISettingService.class);
            if (serviceInstance == null) {
                return;
            }
            serviceInstance.showUniversalSafetyFilter(jSONObject, new h(lVar));
        } catch (Exception unused) {
        }
    }

    public static EventStatus p(ItemListModule itemListModule, xm.a aVar) {
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1277425995")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("1277425995", new Object[]{itemListModule, aVar});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-922754588")) {
            iSurgeon2.surgeon$dispatch("-922754588", new Object[]{itemListModule});
        } else {
            ANCContainerView aNCContainerView = itemListModule.g;
            if (aNCContainerView != null && (recyclerView = aNCContainerView.getRecyclerView()) != null) {
                int childCount = recyclerView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1071435480")) {
                        iSurgeon3.surgeon$dispatch("-1071435480", new Object[]{itemListModule, recyclerView, Integer.valueOf(i)});
                    } else {
                        RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i));
                        ItemAHEFloorHolder itemAHEFloorHolder = childViewHolder instanceof ItemAHEFloorHolder ? (ItemAHEFloorHolder) childViewHolder : null;
                        if (itemAHEFloorHolder == null) {
                            continue;
                        } else {
                            int bindingAdapterPosition = itemAHEFloorHolder.getBindingAdapterPosition();
                            Integer numValueOf = Integer.valueOf(bindingAdapterPosition);
                            if (bindingAdapterPosition < 0) {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                int iIntValue = numValueOf.intValue();
                                ItemListModuleViewModel itemListModuleViewModel = itemListModule.d;
                                if (itemListModuleViewModel == null) {
                                    kotlin.jvm.internal.i.o("viewModel");
                                    throw null;
                                }
                                Object objJ = y.J(iIntValue, itemListModuleViewModel.b1());
                                com.aliexpress.android.aesearch.common.floor.product.d dVar = objJ instanceof com.aliexpress.android.aesearch.common.floor.product.d ? (com.aliexpress.android.aesearch.common.floor.product.d) objJ : null;
                                if (dVar != null) {
                                    com.aliexpress.android.aesearch.common.floor.product.d dVar2 = dVar.X0() ? dVar : null;
                                    if (dVar2 != null) {
                                        itemAHEFloorHolder.onBind(dVar2);
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
        }
        return EventStatus.SUCCESS;
    }

    public static void q(ItemListModule itemListModule, RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "950305400")) {
            iSurgeon.surgeon$dispatch("950305400", new Object[]{itemListModule, recyclerView});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "18157326")) {
            iSurgeon2.surgeon$dispatch("18157326", new Object[]{itemListModule, recyclerView});
            return;
        }
        StaggeredGridLayoutManager layoutManager = recyclerView.getLayoutManager();
        StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager instanceof StaggeredGridLayoutManager ? layoutManager : null;
        if (staggeredGridLayoutManager == null || recyclerView.getChildCount() == 0 || recyclerView.isComputingLayout()) {
            return;
        }
        int spanCount = staggeredGridLayoutManager.getSpanCount();
        int[] iArr = new int[spanCount];
        int[] iArr2 = new int[spanCount];
        try {
            staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr);
            staggeredGridLayoutManager.findLastVisibleItemPositions(iArr2);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < spanCount; i++) {
                int i2 = iArr[i];
                if (i2 >= 0) {
                    arrayList.add(Integer.valueOf(i2));
                }
            }
            Integer num = (Integer) y.S(arrayList);
            if (num != null) {
                int iIntValue = num.intValue();
                ArrayList arrayList2 = new ArrayList();
                for (int i3 = 0; i3 < spanCount; i3++) {
                    int i4 = iArr2[i3];
                    if (i4 >= 0) {
                        arrayList2.add(Integer.valueOf(i4));
                    }
                }
                Integer num2 = (Integer) y.R(arrayList2);
                if (num2 != null) {
                    int iIntValue2 = num2.intValue();
                    ItemListModuleViewModel itemListModuleViewModel = itemListModule.d;
                    if (itemListModuleViewModel == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    itemListModuleViewModel.Y0(iIntValue, iIntValue2);
                }
            }
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    public static void r(ItemListModule itemListModule, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2007104401")) {
            iSurgeon.surgeon$dispatch("2007104401", new Object[]{itemListModule, view});
            return;
        }
        ItemListModuleViewModel itemListModuleViewModel = itemListModule.d;
        if (itemListModuleViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        itemListModuleViewModel.y1();
        itemListModule.k(null, "event_load_more");
    }

    public static final void s(ItemListModule itemListModule, LoadMoreState loadMoreState) {
        com.aliexpress.anc.recyclerview.loadmore.LoadMoreState loadMoreState2;
        itemListModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "847529679")) {
            iSurgeon.surgeon$dispatch("847529679", new Object[]{itemListModule, loadMoreState});
            return;
        }
        int i = a.a[loadMoreState.ordinal()];
        if (i == 1) {
            loadMoreState2 = com.aliexpress.anc.recyclerview.loadmore.LoadMoreState.STATE_COMPLETE;
        } else if (i == 2) {
            loadMoreState2 = com.aliexpress.anc.recyclerview.loadmore.LoadMoreState.STATE_LOADING;
        } else if (i == 3) {
            itemListModule.q.A(true);
            loadMoreState2 = com.aliexpress.anc.recyclerview.loadmore.LoadMoreState.STATE_NO_MORE;
        } else if (i == 4) {
            loadMoreState2 = com.aliexpress.anc.recyclerview.loadmore.LoadMoreState.STATE_FAILURE;
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            loadMoreState2 = com.aliexpress.anc.recyclerview.loadmore.LoadMoreState.STATE_DISABLE;
        }
        o10.a aVar = itemListModule.h;
        if (aVar != null) {
            aVar.b(loadMoreState2, null);
        }
    }

    public static final List t(ItemListModule itemListModule) {
        itemListModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1529958898")) {
            return (List) iSurgeon.surgeon$dispatch("-1529958898", new Object[]{itemListModule});
        }
        ItemListModuleViewModel itemListModuleViewModel = itemListModule.d;
        if (itemListModuleViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        List<List<wx.a>> listE1 = itemListModuleViewModel.e1();
        kotlin.jvm.internal.i.d(listE1, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.List<com.aliexpress.anc.core.container.pojo.IAncItemModel>>");
        return listE1;
    }

    public static final void u(final ItemListModule itemListModule) {
        final RecyclerView recyclerView;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "471513059")) {
            iSurgeon.surgeon$dispatch("471513059", new Object[]{itemListModule});
            return;
        }
        ANCContainerView aNCContainerView = itemListModule.g;
        if (aNCContainerView == null || (recyclerView = aNCContainerView.getRecyclerView()) == null) {
            return;
        }
        recyclerView.post(new Runnable() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.c
            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        ItemListModule.q((ItemListModule) itemListModule, (RecyclerView) recyclerView);
                        break;
                    case 1:
                        ANCAHEAdapterDelegate.AHEExtFloorHolder.r0((ANCAHEAdapterDelegate.AHEExtFloorHolder) itemListModule, (ANCAHEAdapterDelegate) recyclerView);
                        break;
                    default:
                        y41.c.a.f((Context) itemListModule, (AEApp) recyclerView);
                        break;
                }
            }
        });
    }

    public static final void v(ItemListModule itemListModule, j00.d dVar, JSONObject jSONObject, com.aliexpress.android.aesearch.common.floor.product.d dVar2) {
        itemListModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1137788531")) {
            iSurgeon.surgeon$dispatch("-1137788531", new Object[]{itemListModule, dVar, jSONObject, dVar2});
            return;
        }
        Context context = dVar.d().getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return;
        }
        String string = jSONObject.getString("productId");
        if (string == null) {
            string = dVar2.h1();
        }
        String str = string;
        ItemListModuleViewModel itemListModuleViewModel = itemListModule.d;
        if (itemListModuleViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        String strS1 = itemListModuleViewModel.s1(jSONObject.getString("redirectedId"), str);
        if (strS1.length() <= 0) {
            strS1 = null;
        }
        if (strS1 == null) {
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("p4p");
        if (jSONObject2 == null) {
            jSONObject2 = dVar2.c1();
        }
        String string2 = jSONObject.getString("isGem");
        JSONObject jSONObject3 = jSONObject.getJSONObject("union");
        ItemListModuleViewModel itemListModuleViewModel2 = itemListModule.d;
        if (itemListModuleViewModel2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        String strT1 = itemListModuleViewModel2.t1(jSONObject2, string2);
        JSONObject jSONObject4 = jSONObject.getJSONObject("trace");
        JSONObject jSONObject5 = jSONObject4 != null ? jSONObject4.getJSONObject("pdpParams") : null;
        String string3 = jSONObject.getString("skuId");
        ItemListModuleViewModel itemListModuleViewModel3 = itemListModule.d;
        if (itemListModuleViewModel3 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        String strW0 = itemListModuleViewModel3.W0(jSONObject5, strS1, string3, jSONObject3 != null);
        AEBasicFragment aEBasicFragmentC = dVar.c();
        String strE = (ke.g.a(aEBasicFragmentC) == null || ke.g.a(aEBasicFragmentC).getSpmTracker() == null) ? null : ke.g.a(aEBasicFragmentC).getSpmTracker().e("itemlist", String.valueOf(dVar2.g1()), false);
        JSONObject jSONObject6 = jSONObject.getJSONObject("descriptionUtLogMap");
        String string4 = jSONObject6 != null ? jSONObject6.getString("query") : null;
        ItemListModuleViewModel itemListModuleViewModel4 = itemListModule.d;
        if (itemListModuleViewModel4 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        Activity activity2 = activity;
        long jG1 = dVar2.g1();
        SearchPageViewModel searchPageViewModel = itemListModule.e;
        int iZ0 = searchPageViewModel != null ? searchPageViewModel.Z0() : 0;
        SearchPageViewModel searchPageViewModel2 = itemListModule.e;
        int iM1 = searchPageViewModel2 != null ? searchPageViewModel2.m1() : 0;
        String strValueOf = String.valueOf(dVar2.f1());
        String strZ0 = dVar2.Z0();
        String strG = tg0.e.q().g();
        String appLanguage = tg0.i.e().getAppLanguage();
        if (appLanguage == null) {
            appLanguage = "en_US";
        }
        String str2 = string4;
        JSONObject jSONObjectX0 = itemListModuleViewModel4.X0(jSONObject4, strE, jG1, iZ0, str, iM1, strValueOf, strZ0, strT1, strG, appLanguage, jSONObject.getJSONObject("descriptionUtLogMap"));
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        if (defaultTracker != null) {
            defaultTracker.updateNextPageUtparam(jSONObjectX0.toJSONString());
        }
        String string5 = jSONObject4 != null ? jSONObject4.getString("detailPage") : null;
        Bundle bundle = new Bundle();
        bundle.putString("source", OrderSearchActivity.CLICK_CONTROL_SPM);
        bundle.putBoolean("turnOnDetailCache", true);
        if (str2 != null) {
            bundle.putString("queryKeywords", str2);
        }
        bundle.putString("productId", strS1);
        JSONObject jSONObject7 = jSONObject.getJSONObject("image");
        bundle.putString("productDetail_image_url", jSONObject7 != null ? jSONObject7.getString("imgUrl") : null);
        String string6 = jSONObject.getString("spm");
        if (string6 != null) {
            bundle.putString("spm", string6);
        }
        ItemListModuleViewModel itemListModuleViewModel5 = itemListModule.d;
        if (itemListModuleViewModel5 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (itemListModuleViewModel5.C1(string5)) {
            bundle.putString("detail.trace.page", string5);
        }
        ItemListModuleViewModel itemListModuleViewModel6 = itemListModule.d;
        if (itemListModuleViewModel6 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        long jD1 = itemListModuleViewModel6.d1();
        if (jD1 > 0) {
            bundle.putLong("clickTimeGap", System.currentTimeMillis() - jD1);
        }
        try {
            Nav.d(activity2).C(bundle).z(strW0);
        } catch (Exception unused) {
        }
    }

    public static final void w(ItemListModule itemListModule, j00.d dVar, JSONObject jSONObject, com.aliexpress.android.aesearch.common.floor.product.d dVar2) {
        itemListModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634048326")) {
            iSurgeon.surgeon$dispatch("1634048326", new Object[]{itemListModule, dVar, jSONObject, dVar2});
            return;
        }
        Context context = dVar.d().getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return;
        }
        String string = jSONObject.getString("productId");
        if (string == null) {
            string = dVar2.h1();
        }
        ItemListModuleViewModel itemListModuleViewModel = itemListModule.d;
        if (itemListModuleViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        String strS1 = itemListModuleViewModel.s1(jSONObject.getString("redirectedId"), string);
        if (strS1.length() <= 0) {
            strS1 = null;
        }
        if (strS1 == null) {
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("trace");
        JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("pdpParams") : null;
        String string2 = jSONObject.getString("skuId");
        JSONObject jSONObject4 = jSONObject.getJSONObject("union");
        ItemListModuleViewModel itemListModuleViewModel2 = itemListModule.d;
        if (itemListModuleViewModel2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        String strW0 = itemListModuleViewModel2.W0(jSONObject3, strS1, string2, jSONObject4 != null);
        JSONObject jSONObject5 = jSONObject.getJSONObject("descriptionUtLogMap");
        String string3 = jSONObject5 != null ? jSONObject5.getString("query") : null;
        String string4 = jSONObject2 != null ? jSONObject2.getString("detailPage") : null;
        Bundle bundle = new Bundle();
        bundle.putString("source", OrderSearchActivity.CLICK_CONTROL_SPM);
        bundle.putBoolean("turnOnDetailCache", true);
        if (string3 != null) {
            bundle.putString("queryKeywords", string3);
        }
        bundle.putString("productId", strS1);
        JSONObject jSONObject6 = jSONObject.getJSONObject("image");
        bundle.putString("productDetail_image_url", jSONObject6 != null ? jSONObject6.getString("imgUrl") : null);
        String string5 = jSONObject.getString("spm");
        if (string5 != null) {
            bundle.putString("spm", string5);
        }
        ItemListModuleViewModel itemListModuleViewModel3 = itemListModule.d;
        if (itemListModuleViewModel3 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (itemListModuleViewModel3.C1(string4)) {
            bundle.putString("detail.trace.page", string4);
        }
        ItemListModuleViewModel itemListModuleViewModel4 = itemListModule.d;
        if (itemListModuleViewModel4 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        long jD1 = itemListModuleViewModel4.d1();
        if (jD1 > 0) {
            bundle.putLong("clickTimeGap", System.currentTimeMillis() - jD1);
        }
        try {
            Nav.d(activity).C(bundle).z(strW0);
        } catch (Exception unused) {
        }
    }

    public static final void x(ItemListModule itemListModule, j00.d dVar, JSONObject jSONObject, com.aliexpress.android.aesearch.common.floor.product.d dVar2) {
        itemListModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-328947984")) {
            iSurgeon.surgeon$dispatch("-328947984", new Object[]{itemListModule, dVar, jSONObject, dVar2});
        } else {
            dVar.b().c(new pz.a(jSONObject.getJSONObject("cardStatus"), dVar2), "event_trigger_add_cart_overlay");
        }
    }

    public static final void y(ItemListModule itemListModule) {
        itemListModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1728873367")) {
            iSurgeon.surgeon$dispatch("-1728873367", new Object[]{itemListModule});
            return;
        }
        ItemListModuleViewModel itemListModuleViewModel = itemListModule.d;
        if (itemListModuleViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (itemListModuleViewModel.n1()) {
            itemListModule.k(null, "event_first_render_complete");
        }
    }

    public static final void z(ItemListModule itemListModule) {
        RecyclerView recyclerView;
        itemListModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1365092993")) {
            iSurgeon.surgeon$dispatch("-1365092993", new Object[]{itemListModule});
            return;
        }
        ItemListModuleViewModel itemListModuleViewModel = itemListModule.d;
        if (itemListModuleViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        List<wx.a> listB1 = itemListModuleViewModel.b1();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB1) {
            if (obj instanceof com.aliexpress.android.aesearch.common.floor.product.d) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((com.aliexpress.android.aesearch.common.floor.product.d) it.next()).s1();
        }
        ANCContainerView aNCContainerView = itemListModule.g;
        if (aNCContainerView == null || (recyclerView = aNCContainerView.getRecyclerView()) == null) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i));
            if (childViewHolder instanceof ItemAHEFloorHolder) {
                ((ItemAHEFloorHolder) childViewHolder).u0();
            }
        }
    }

    public final void C(@NotNull List<? extends wx.a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "80371530")) {
            iSurgeon.surgeon$dispatch("80371530", new Object[]{this, list});
            return;
        }
        kotlin.jvm.internal.i.f(list, "cells");
        ItemListModuleViewModel itemListModuleViewModel = this.d;
        if (itemListModuleViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        itemListModuleViewModel.A1(System.currentTimeMillis());
        ItemListModuleViewModel itemListModuleViewModel2 = this.d;
        if (itemListModuleViewModel2 != null) {
            itemListModuleViewModel2.U0(list);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void D(@NotNull List<? extends wx.a> list, @NotNull List<? extends wx.a> list2, @NotNull LoadMoreAction loadMoreAction, boolean z, boolean z2) throws NoWhenBranchMatchedException {
        boolean z3;
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "670625641")) {
            iSurgeon.surgeon$dispatch("670625641", new Object[]{this, list, list2, loadMoreAction, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        kotlin.jvm.internal.i.f(list, "cells");
        kotlin.jvm.internal.i.f(list2, "listHeaderCells");
        kotlin.jvm.internal.i.f(loadMoreAction, "loadMoreAction");
        ItemListModuleViewModel itemListModuleViewModel = this.d;
        if (itemListModuleViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        itemListModuleViewModel.A1(System.currentTimeMillis());
        ItemListModuleViewModel itemListModuleViewModel2 = this.d;
        if (itemListModuleViewModel2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        itemListModuleViewModel2.B1(z2);
        if (z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "469646592")) {
                iSurgeon2.surgeon$dispatch("469646592", new Object[]{this, list});
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof com.aliexpress.android.aesearch.common.floor.product.d) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((com.aliexpress.android.aesearch.common.floor.product.d) it.next()).o1()) {
                                if (arrayList.isEmpty()) {
                                    break;
                                }
                                Iterator it2 = arrayList.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (!((com.aliexpress.android.aesearch.common.floor.product.d) it2.next()).o1()) {
                                            z3 = true;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        z3 = false;
                        break;
                    }
                }
                z3 = false;
                break;
                boolean z4 = !z3;
                ANCContainerView aNCContainerView = this.g;
                Context context = (aNCContainerView == null || (recyclerView = aNCContainerView.getRecyclerView()) == null) ? null : recyclerView.getContext();
                if (context != null) {
                    E(context, z4);
                }
            }
            ItemListModuleViewModel itemListModuleViewModel3 = this.d;
            if (itemListModuleViewModel3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (itemListModuleViewModel3.c1()) {
                i.a(list);
                ItemListModuleViewModel itemListModuleViewModel4 = this.d;
                if (itemListModuleViewModel4 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                itemListModuleViewModel4.z1(false);
            }
            ItemListModuleViewModel itemListModuleViewModel5 = this.d;
            if (itemListModuleViewModel5 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            itemListModuleViewModel5.v1(list, list2);
            if (!z2) {
                k(Integer.valueOf(list.size()), "event_first_page_cells_count");
            }
        } else {
            ItemListModuleViewModel itemListModuleViewModel6 = this.d;
            if (itemListModuleViewModel6 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            itemListModuleViewModel6.T0(list);
        }
        ItemListModuleViewModel itemListModuleViewModel7 = this.d;
        if (itemListModuleViewModel7 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        itemListModuleViewModel7.V0(loadMoreAction);
    }

    public final void E(Context context, boolean z) {
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "716602558")) {
            iSurgeon.surgeon$dispatch("716602558", new Object[]{this, context, Boolean.valueOf(z)});
            return;
        }
        ANCContainerView aNCContainerView = this.g;
        if (aNCContainerView == null || (recyclerView = aNCContainerView.getRecyclerView()) == null) {
            return;
        }
        tt.a aVar = this.n;
        if (aVar != null) {
            recyclerView.removeItemDecoration(aVar);
        }
        tt.a aVarB = new tt.i(context).i(6.0f).d().f().e(z).b();
        recyclerView.addItemDecoration(aVarB);
        this.n = aVarB;
    }

    public final void F() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-938184284")) {
            iSurgeon.surgeon$dispatch("-938184284", new Object[]{this});
            return;
        }
        ItemListModuleViewModel itemListModuleViewModel = this.d;
        if (itemListModuleViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        itemListModuleViewModel.B1(false);
        this.q.u().e(new b());
        ItemListModuleViewModel itemListModuleViewModel2 = this.d;
        if (itemListModuleViewModel2 != null) {
            k(Integer.valueOf(itemListModuleViewModel2.b1().size()), "event_first_page_cells_count");
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void G() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2109871875")) {
            iSurgeon.surgeon$dispatch("2109871875", new Object[]{this});
            return;
        }
        ANCContainerView aNCContainerView = this.g;
        if (aNCContainerView != null) {
            aNCContainerView.scrollToTop(false);
        }
    }

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1230308832") ? (String) iSurgeon.surgeon$dispatch("-1230308832", new Object[]{this}) : this.c;
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x021c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0225  */
    /* JADX WARN: Code duplicated, block: B:56:0x022c  */
    /* JADX WARN: Code duplicated, block: B:58:0x025f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0275  */
    /* JADX WARN: Code duplicated, block: B:62:0x028a  */
    /* JADX WARN: Code duplicated, block: B:65:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:69:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:70:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:73:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:74:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:77:0x030e  */
    /* JADX WARN: Code duplicated, block: B:79:0x031d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0329  */
    /* JADX WARN: Code duplicated, block: B:82:0x032d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0331  */
    /* JADX WARN: Code duplicated, block: B:87:0x0335  */
    /* JADX WARN: Code duplicated, block: B:90:0x0340  */
    /* JADX WARN: Code duplicated, block: B:92:0x0346  */
    /* JADX WARN: Code duplicated, block: B:94:0x034c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0352  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$2] */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$3] */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$4] */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$5] */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$6] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$8] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$11] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$13] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$9] */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$10] */
    /* JADX WARN: Type inference failed for: r8v14, types: [com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$7] */
    @Override // j00.c
    public final void f(@NotNull final j00.d dVar) {
        ANCAdapterHelper adapterHelper;
        char c;
        ISurgeon iSurgeon;
        e0 e0VarD;
        ItemListModuleViewModel itemListModuleViewModel;
        ItemListModuleViewModel itemListModuleViewModel2;
        ItemListModuleViewModel itemListModuleViewModel3;
        ISurgeon iSurgeon2;
        ISurgeon iSurgeon3;
        ISurgeon iSurgeon4;
        ISurgeon iSurgeon5;
        Context context;
        Activity activity;
        d dVar2;
        RecyclerView recyclerView;
        com.aliexpress.android.aesearch.common.ahe.widget.player.b bVar;
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "727157388")) {
            iSurgeon6.surgeon$dispatch("727157388", new Object[]{this, dVar});
            return;
        }
        this.i = dVar.a();
        this.j = new tx.a(new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$onCreate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m555invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m555invoke() {
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "1517179530")) {
                    iSurgeon7.surgeon$dispatch("1517179530", new Object[]{this});
                } else {
                    dVar.b().c(null, "event_view_more_clicked");
                }
            }
        });
        this.d = (ItemListModuleViewModel) new z0(dVar.c(), new ItemListModuleViewModel.a()).a(ItemListModuleViewModel.class);
        this.e = (SearchPageViewModel) new z0(dVar.c()).a(SearchPageViewModel.class);
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-2049987663")) {
            iSurgeon7.surgeon$dispatch("-2049987663", new Object[]{this, dVar});
        } else {
            SRPAddCartOverlayModule sRPAddCartOverlayModule = new SRPAddCartOverlayModule();
            this.f = sRPAddCartOverlayModule;
            sRPAddCartOverlayModule.a(dVar);
        }
        Object objFindViewById = dVar.d().findViewById(2131362220);
        ANCContainerView aNCContainerView = objFindViewById instanceof ANCContainerView ? (ANCContainerView) objFindViewById : null;
        if (aNCContainerView == null) {
            return;
        }
        this.g = aNCContainerView;
        this.k = new com.aliexpress.android.aesearch.common.ahe.widget.player.b();
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "686133973")) {
            iSurgeon8.surgeon$dispatch("686133973", new Object[]{this, dVar});
        } else {
            ANCContainerView aNCContainerView2 = this.g;
            if (aNCContainerView2 != null) {
                Lifecycle lifecycle = dVar.c().getLifecycle();
                kotlin.jvm.internal.i.e(lifecycle, "context.fragment.lifecycle");
                aNCContainerView2.bindObserver(lifecycle);
                androidx.lifecycle.e0 e0Var = new androidx.lifecycle.e0();
                e0Var.m(this.q);
                aNCContainerView2.setViewModel(new com.aliexpress.anc.core.container.vm.j(e0Var));
                aNCContainerView2.setLayoutType(ANCContainerView.LayoutType.LAYOUT_STAGGERED);
                RecyclerView recyclerView2 = aNCContainerView2.getRecyclerView();
                if (recyclerView2 != null) {
                    recyclerView2.setItemAnimator((RecyclerView.ItemAnimator) null);
                }
                Context context2 = dVar.d().getContext();
                kotlin.jvm.internal.i.e(context2, "context.rootView.context");
                E(context2, true);
                aNCContainerView2.setPreloadNumber(6);
                Context context3 = dVar.d().getContext();
                kotlin.jvm.internal.i.e(context3, "context.rootView.context");
                o10.a aVar = new o10.a(context3, new com.aliexpress.android.aesearch.srp.module.waterfall.a(this, 0));
                this.h = aVar;
                aNCContainerView2.setLoadMoreProvider(aVar);
                RecyclerView recyclerView3 = aNCContainerView2.getRecyclerView();
                if (recyclerView3 != null) {
                    recyclerView3.addOnScrollListener(new f(this));
                }
                aNCContainerView2.addStartDragListener(new g(this));
            }
        }
        ANCContainerView aNCContainerView3 = this.g;
        if (aNCContainerView3 != null && (recyclerView = aNCContainerView3.getRecyclerView()) != null && (bVar = this.k) != null) {
            bVar.g(recyclerView);
        }
        ISurgeon iSurgeon9 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon9, "1802365158")) {
            ANCContainerView aNCContainerView4 = this.g;
            if (aNCContainerView4 != null && (adapterHelper = aNCContainerView4.getAdapterHelper()) != null) {
                adapterHelper.n(new dy.a(null), "skeleton_card");
                adapterHelper.n(new dy.c(), "skeleton_spacer");
                adapterHelper.n(new p10.a(), "searchTips");
                adapterHelper.o(sz.b.class, new sz.a(this.i, null, null));
                com.aliexpress.android.aesearch.srp.module.waterfall.product.b bVar2 = new com.aliexpress.android.aesearch.srp.module.waterfall.product.b(this.i);
                c = 0;
                bVar2.v(new com.aliexpress.android.aesearch.srp.module.waterfall.product.a(new ItemListModule$registerDelegates$1(this), new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m556invoke();
                        return l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m556invoke() {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "-1466065683")) {
                            iSurgeon10.surgeon$dispatch("-1466065683", new Object[]{this});
                        } else {
                            ItemListModule.z(this.this$0);
                        }
                    }
                }, new q<String, JSONObject, wx.a, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(3);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((String) obj, (JSONObject) obj2, (wx.a) obj3);
                        return l.a;
                    }

                    public final void invoke(@Nullable String str, @NotNull JSONObject jSONObject, @NotNull wx.a aVar2) {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "1626124213")) {
                            iSurgeon10.surgeon$dispatch("1626124213", new Object[]{this, str, jSONObject, aVar2});
                            return;
                        }
                        kotlin.jvm.internal.i.f(jSONObject, "extInfo");
                        kotlin.jvm.internal.i.f(aVar2, "floor");
                        ItemListModuleViewModel itemListModuleViewModel4 = this.this$0.d;
                        if (itemListModuleViewModel4 != null) {
                            itemListModuleViewModel4.Z0(str, jSONObject, aVar2, new kv1.l<String, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$3.1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                public final void invoke(@Nullable String str2) {
                                    ISurgeon iSurgeon11 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon11, "26491817")) {
                                        iSurgeon11.surgeon$dispatch("26491817", new Object[]{this, str2});
                                    }
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((String) obj);
                                    return l.a;
                                }
                            }, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$3.2
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m557invoke() {
                                    ISurgeon iSurgeon11 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon11, "-761347842")) {
                                        iSurgeon11.surgeon$dispatch("-761347842", new Object[]{this});
                                    }
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m557invoke();
                                    return l.a;
                                }
                            });
                        } else {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                    }
                }, new p<String, JSONObject, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$4
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((String) obj, (JSONObject) obj2);
                        return l.a;
                    }

                    public final void invoke(@NotNull String str, @NotNull JSONObject jSONObject) {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "-990000933")) {
                            iSurgeon10.surgeon$dispatch("-990000933", new Object[]{this, str, jSONObject});
                            return;
                        }
                        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
                        kotlin.jvm.internal.i.f(jSONObject, "imageData");
                        Context context4 = dVar.d().getContext();
                        Activity activity2 = context4 instanceof Activity ? (Activity) context4 : null;
                        if (activity2 != null) {
                            Bundle bundle = new Bundle();
                            bundle.putString("imageData", jSONObject.toJSONString());
                            Nav.d(activity2).C(bundle).z(str);
                        }
                    }
                }, new p<JSONObject, com.aliexpress.android.aesearch.common.floor.product.d, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$5
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((JSONObject) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                        return l.a;
                    }

                    public final void invoke(@NotNull JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar3) {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "-298641873")) {
                            iSurgeon10.surgeon$dispatch("-298641873", new Object[]{this, jSONObject, dVar3});
                            return;
                        }
                        kotlin.jvm.internal.i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                        kotlin.jvm.internal.i.f(dVar3, "vm");
                        dVar.b().c(new pz.b(), "event_add_cart_signal_clear");
                        ItemListModule.v(this, dVar, jSONObject, dVar3);
                        SearchPageViewModel searchPageViewModel = this.e;
                        if (searchPageViewModel != null) {
                            searchPageViewModel.y1(dVar3.f1(), dVar3.h1(), dVar3.c1() != null);
                        }
                    }
                }, new p<String, com.aliexpress.android.aesearch.common.floor.product.d, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$6
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((String) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                        return l.a;
                    }

                    public final void invoke(@Nullable String str, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar3) {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "219050178")) {
                            iSurgeon10.surgeon$dispatch("219050178", new Object[]{this, str, dVar3});
                            return;
                        }
                        kotlin.jvm.internal.i.f(dVar3, "vm");
                        String strC = ne.a.c(dVar.d().getContext());
                        if (strC == null) {
                            strC = InitSecurityBridge.BLANK_STRING;
                        }
                        ItemListModuleViewModel itemListModuleViewModel4 = this.d;
                        if (itemListModuleViewModel4 != null) {
                            itemListModuleViewModel4.g1(str, strC);
                        } else {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                    }
                }, new p<String, com.aliexpress.android.aesearch.common.floor.product.d, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$7
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((String) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                        return l.a;
                    }

                    public final void invoke(@Nullable String str, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar3) {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "1712962627")) {
                            iSurgeon10.surgeon$dispatch("1712962627", new Object[]{this, str, dVar3});
                            return;
                        }
                        kotlin.jvm.internal.i.f(dVar3, "vm");
                        String strC = ne.a.c(dVar.d().getContext());
                        if (strC == null) {
                            strC = InitSecurityBridge.BLANK_STRING;
                        }
                        ItemListModuleViewModel itemListModuleViewModel4 = this.d;
                        if (itemListModuleViewModel4 != null) {
                            itemListModuleViewModel4.g1(str, strC);
                        } else {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                    }
                }, new p<String, com.aliexpress.android.aesearch.common.floor.product.d, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$8
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((String) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                        return l.a;
                    }

                    public final void invoke(@Nullable String str, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar3) {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "-1088092220")) {
                            iSurgeon10.surgeon$dispatch("-1088092220", new Object[]{this, str, dVar3});
                            return;
                        }
                        kotlin.jvm.internal.i.f(dVar3, "<anonymous parameter 1>");
                        String strC = ne.a.c(dVar.d().getContext());
                        if (strC == null) {
                            strC = InitSecurityBridge.BLANK_STRING;
                        }
                        ItemListModuleViewModel itemListModuleViewModel4 = this.d;
                        if (itemListModuleViewModel4 != null) {
                            itemListModuleViewModel4.h1(str, strC);
                        } else {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                    }
                }, new p<JSONObject, String, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$9
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((JSONObject) obj, (String) obj2);
                        return l.a;
                    }

                    public final void invoke(@NotNull JSONObject jSONObject, @NotNull String str) {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "1755116660")) {
                            iSurgeon10.surgeon$dispatch("1755116660", new Object[]{this, jSONObject, str});
                            return;
                        }
                        kotlin.jvm.internal.i.f(jSONObject, "p4pData");
                        kotlin.jvm.internal.i.f(str, "productId");
                        String strC = ne.a.c(dVar.d().getContext());
                        if (strC == null) {
                            strC = InitSecurityBridge.BLANK_STRING;
                        }
                        ItemListModuleViewModel itemListModuleViewModel4 = this.d;
                        if (itemListModuleViewModel4 == null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        itemListModuleViewModel4.r1(jSONObject, str, strC);
                        SearchPageViewModel searchPageViewModel = this.e;
                        if (searchPageViewModel != null) {
                            searchPageViewModel.x1(searchPageViewModel.Z0(), str);
                        }
                    }
                }, new p<String, Integer, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$10
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((String) obj, ((Number) obj2).intValue());
                        return l.a;
                    }

                    public final void invoke(@NotNull String str, int i) {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "-272660769")) {
                            iSurgeon10.surgeon$dispatch("-272660769", new Object[]{this, str, Integer.valueOf(i)});
                            return;
                        }
                        kotlin.jvm.internal.i.f(str, "productId");
                        SearchPageViewModel searchPageViewModel = this.this$0.e;
                        if (searchPageViewModel != null) {
                            searchPageViewModel.z1(i, str);
                        }
                    }
                }, this.k, new p<Integer, kv1.l<? super com.aliexpress.android.aesearch.srp.module.performance.a, ? extends l>, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$11
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke(((Number) obj).intValue(), (kv1.l<? super com.aliexpress.android.aesearch.srp.module.performance.a, l>) obj2);
                        return l.a;
                    }

                    public final void invoke(int i, @NotNull kv1.l<? super com.aliexpress.android.aesearch.srp.module.performance.a, l> lVar) {
                        p<Integer, kv1.l<? super com.aliexpress.android.aesearch.srp.module.performance.a, l>, l> pVarA;
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "1758892336")) {
                            iSurgeon10.surgeon$dispatch("1758892336", new Object[]{this, Integer.valueOf(i), lVar});
                            return;
                        }
                        kotlin.jvm.internal.i.f(lVar, "onResult");
                        d10.a aVar2 = this.this$0.o;
                        if (aVar2 == null || (pVarA = aVar2.a()) == null) {
                            return;
                        }
                        pVarA.invoke(Integer.valueOf(i), lVar);
                    }
                }));
                bVar2.t().x(new p<JSONObject, com.aliexpress.android.aesearch.common.floor.product.d, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$12
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((JSONObject) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                        return l.a;
                    }

                    public final void invoke(@NotNull JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar3) {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "-1083869379")) {
                            iSurgeon10.surgeon$dispatch("-1083869379", new Object[]{this, jSONObject, dVar3});
                            return;
                        }
                        kotlin.jvm.internal.i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                        kotlin.jvm.internal.i.f(dVar3, "vm");
                        ItemListModule.x(this.this$0, dVar, jSONObject, dVar3);
                    }
                });
                bVar2.t().v(new p<JSONObject, com.aliexpress.android.aesearch.common.floor.product.d, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$13
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((JSONObject) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                        return l.a;
                    }

                    public final void invoke(@NotNull JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar3) {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "897292700")) {
                            iSurgeon10.surgeon$dispatch("897292700", new Object[]{this, jSONObject, dVar3});
                            return;
                        }
                        kotlin.jvm.internal.i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                        kotlin.jvm.internal.i.f(dVar3, "vm");
                        dVar.b().c(new pz.b(), "event_add_cart_signal_clear");
                        ItemListModule.w(this, dVar, jSONObject, dVar3);
                    }
                });
                bVar2.t().w(new p<JSONObject, com.aliexpress.android.aesearch.common.floor.product.d, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$registerDelegates$14
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((JSONObject) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                        return l.a;
                    }

                    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
                    public final void invoke(@NotNull JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar3) {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "-1416512517")) {
                            iSurgeon10.surgeon$dispatch("-1416512517", new Object[]{this, jSONObject, dVar3});
                            return;
                        }
                        kotlin.jvm.internal.i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                        kotlin.jvm.internal.i.f(dVar3, "vm");
                        String string = jSONObject.getString("productId");
                        if (string == null) {
                            string = dVar3.h1();
                        } else {
                            if (string.length() <= 0) {
                                string = null;
                            }
                            if (string == null) {
                                string = dVar3.h1();
                            }
                        }
                        Integer numValueOf = Integer.valueOf(jSONObject.getIntValue("pageIndex"));
                        Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
                        int iIntValue = num != null ? num.intValue() : dVar3.f1();
                        SearchPageViewModel searchPageViewModel = this.this$0.e;
                        if (searchPageViewModel != null) {
                            searchPageViewModel.y1(iIntValue, string, false);
                        }
                    }
                });
                adapterHelper.o(com.aliexpress.android.aesearch.common.floor.product.d.class, bVar2);
                tx.a aVar2 = this.j;
                if (aVar2 != null) {
                    adapterHelper.n(aVar2, "viewMore");
                }
            }
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-337703726")) {
                Object[] objArr = new Object[1];
                objArr[c] = this;
                iSurgeon.surgeon$dispatch("-337703726", objArr);
            } else {
                e0VarD = d();
                if (e0VarD != null) {
                    o("event_view_more_clicked", new kv1.l<l, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$observeViewModel$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((l) obj);
                            return l.a;
                        }

                        public final void invoke(@Nullable l lVar) {
                            ISurgeon iSurgeon10 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon10, "1584191122")) {
                                iSurgeon10.surgeon$dispatch("1584191122", new Object[]{this, lVar});
                                return;
                            }
                            ItemListModuleViewModel itemListModuleViewModel4 = this.this$0.d;
                            if (itemListModuleViewModel4 == null) {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                            itemListModuleViewModel4.p1();
                            ItemListModuleViewModel itemListModuleViewModel5 = this.this$0.d;
                            if (itemListModuleViewModel5 == null) {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                            itemListModuleViewModel5.y1();
                            this.this$0.k(null, "event_load_more");
                        }
                    });
                    o("event_show_skeleton", new kv1.l<List<? extends wx.a>, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$observeViewModel$2
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((List<? extends wx.a>) obj);
                            return l.a;
                        }

                        public final void invoke(@Nullable List<? extends wx.a> list) {
                            ISurgeon iSurgeon10 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon10, "1705049581")) {
                                iSurgeon10.surgeon$dispatch("1705049581", new Object[]{this, list});
                                return;
                            }
                            if (list == null) {
                                return;
                            }
                            ItemListModuleViewModel itemListModuleViewModel4 = this.this$0.d;
                            if (itemListModuleViewModel4 != null) {
                                itemListModuleViewModel4.v1(list, EmptyList.INSTANCE);
                            } else {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                        }
                    });
                    o("event_ai_panel_state_changed", new kv1.l<Boolean, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$observeViewModel$3
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Boolean) obj);
                            return l.a;
                        }

                        public final void invoke(@Nullable Boolean bool) {
                            ISurgeon iSurgeon10 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon10, "1198699794")) {
                                iSurgeon10.surgeon$dispatch("1198699794", new Object[]{this, bool});
                                return;
                            }
                            if (kotlin.jvm.internal.i.a(bool, Boolean.FALSE)) {
                                ItemListModuleViewModel itemListModuleViewModel4 = this.this$0.d;
                                if (itemListModuleViewModel4 != null) {
                                    itemListModuleViewModel4.u1(true);
                                } else {
                                    kotlin.jvm.internal.i.o("viewModel");
                                    throw null;
                                }
                            }
                        }
                    });
                    o("event_ai_panel_collapsed", new kv1.l<l, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$observeViewModel$4
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((l) obj);
                            return l.a;
                        }

                        public final void invoke(@Nullable l lVar) {
                            ISurgeon iSurgeon10 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon10, "-352469611")) {
                                iSurgeon10.surgeon$dispatch("-352469611", new Object[]{this, lVar});
                                return;
                            }
                            ItemListModuleViewModel itemListModuleViewModel4 = this.this$0.d;
                            if (itemListModuleViewModel4 != null) {
                                itemListModuleViewModel4.u1(false);
                            } else {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                        }
                    });
                    itemListModuleViewModel = this.d;
                    if (itemListModuleViewModel != null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    kotlinx.coroutines.flow.e.d(new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(itemListModuleViewModel.N0(), new ItemListModule$observeViewModel$5(this, null)), e0VarD);
                    itemListModuleViewModel2 = this.d;
                    if (itemListModuleViewModel2 != null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    kotlinx.coroutines.flow.e.d(new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(itemListModuleViewModel2.f1(), new ItemListModule$observeViewModel$6(this, null)), e0VarD);
                    itemListModuleViewModel3 = this.d;
                    if (itemListModuleViewModel3 != null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    kotlinx.coroutines.flow.e.d(new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(itemListModuleViewModel3.O0(), new ItemListModule$observeViewModel$7(this, null)), e0VarD);
                }
            }
            iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1731515229")) {
                Object[] objArr2 = new Object[1];
                objArr2[c] = this;
                iSurgeon2.surgeon$dispatch("1731515229", objArr2);
            } else {
                vm.b bVar3 = new vm.b("AEDefaultCartDataDidUpdate", new com.aliexpress.android.aesearch.srp.module.waterfall.b(this, 0));
                this.l = bVar3;
                vm.e.a().b(bVar3);
            }
            iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "703071101")) {
                iSurgeon3.surgeon$dispatch("703071101", new Object[]{this});
            } else {
                o("event_pop_price_anim_requested", new kv1.l<l, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$subscribePopPriceAnim$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((l) obj);
                        return l.a;
                    }

                    public final void invoke(@Nullable l lVar) {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "1824151337")) {
                            iSurgeon10.surgeon$dispatch("1824151337", new Object[]{this, lVar});
                            return;
                        }
                        ItemListModuleViewModel itemListModuleViewModel4 = this.this$0.d;
                        if (itemListModuleViewModel4 != null) {
                            itemListModuleViewModel4.z1(true);
                        } else {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                    }
                });
            }
            iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1681910453")) {
                iSurgeon4.surgeon$dispatch("1681910453", new Object[]{this});
            } else {
                o("event_pre_render_handler_ready", new kv1.l<d10.a, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$subscribePreRenderHandler$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((d10.a) obj);
                        return l.a;
                    }

                    public final void invoke(@Nullable d10.a aVar3) {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "-1687880872")) {
                            iSurgeon10.surgeon$dispatch("-1687880872", new Object[]{this, aVar3});
                        } else {
                            this.this$0.o = aVar3;
                        }
                    }
                });
            }
            iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "923236554")) {
                iSurgeon5.surgeon$dispatch("923236554", new Object[]{this, dVar});
                return;
            }
            context = dVar.d().getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (activity == null) {
                return;
            }
            if (this.m == null) {
                this.m = new d(this);
            }
            dVar2 = this.m;
            if (dVar2 != null) {
                ed0.b.a.f(activity, dVar2);
            }
        }
        iSurgeon9.surgeon$dispatch("1802365158", new Object[]{this, dVar});
        c = 0;
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-337703726")) {
            Object[] objArr3 = new Object[1];
            objArr3[c] = this;
            iSurgeon.surgeon$dispatch("-337703726", objArr3);
        } else {
            e0VarD = d();
            if (e0VarD != null) {
                o("event_view_more_clicked", new kv1.l<l, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$observeViewModel$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((l) obj);
                        return l.a;
                    }

                    public final void invoke(@Nullable l lVar) {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "1584191122")) {
                            iSurgeon10.surgeon$dispatch("1584191122", new Object[]{this, lVar});
                            return;
                        }
                        ItemListModuleViewModel itemListModuleViewModel4 = this.this$0.d;
                        if (itemListModuleViewModel4 == null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        itemListModuleViewModel4.p1();
                        ItemListModuleViewModel itemListModuleViewModel5 = this.this$0.d;
                        if (itemListModuleViewModel5 == null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        itemListModuleViewModel5.y1();
                        this.this$0.k(null, "event_load_more");
                    }
                });
                o("event_show_skeleton", new kv1.l<List<? extends wx.a>, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$observeViewModel$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((List<? extends wx.a>) obj);
                        return l.a;
                    }

                    public final void invoke(@Nullable List<? extends wx.a> list) {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "1705049581")) {
                            iSurgeon10.surgeon$dispatch("1705049581", new Object[]{this, list});
                            return;
                        }
                        if (list == null) {
                            return;
                        }
                        ItemListModuleViewModel itemListModuleViewModel4 = this.this$0.d;
                        if (itemListModuleViewModel4 != null) {
                            itemListModuleViewModel4.v1(list, EmptyList.INSTANCE);
                        } else {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                    }
                });
                o("event_ai_panel_state_changed", new kv1.l<Boolean, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$observeViewModel$3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Boolean) obj);
                        return l.a;
                    }

                    public final void invoke(@Nullable Boolean bool) {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "1198699794")) {
                            iSurgeon10.surgeon$dispatch("1198699794", new Object[]{this, bool});
                            return;
                        }
                        if (kotlin.jvm.internal.i.a(bool, Boolean.FALSE)) {
                            ItemListModuleViewModel itemListModuleViewModel4 = this.this$0.d;
                            if (itemListModuleViewModel4 != null) {
                                itemListModuleViewModel4.u1(true);
                            } else {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                        }
                    }
                });
                o("event_ai_panel_collapsed", new kv1.l<l, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$observeViewModel$4
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((l) obj);
                        return l.a;
                    }

                    public final void invoke(@Nullable l lVar) {
                        ISurgeon iSurgeon10 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon10, "-352469611")) {
                            iSurgeon10.surgeon$dispatch("-352469611", new Object[]{this, lVar});
                            return;
                        }
                        ItemListModuleViewModel itemListModuleViewModel4 = this.this$0.d;
                        if (itemListModuleViewModel4 != null) {
                            itemListModuleViewModel4.u1(false);
                        } else {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                    }
                });
                itemListModuleViewModel = this.d;
                if (itemListModuleViewModel != null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                kotlinx.coroutines.flow.e.d(new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(itemListModuleViewModel.N0(), new ItemListModule$observeViewModel$5(this, null)), e0VarD);
                itemListModuleViewModel2 = this.d;
                if (itemListModuleViewModel2 != null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                kotlinx.coroutines.flow.e.d(new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(itemListModuleViewModel2.f1(), new ItemListModule$observeViewModel$6(this, null)), e0VarD);
                itemListModuleViewModel3 = this.d;
                if (itemListModuleViewModel3 != null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                kotlinx.coroutines.flow.e.d(new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(itemListModuleViewModel3.O0(), new ItemListModule$observeViewModel$7(this, null)), e0VarD);
            }
        }
        iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1731515229")) {
            Object[] objArr4 = new Object[1];
            objArr4[c] = this;
            iSurgeon2.surgeon$dispatch("1731515229", objArr4);
        } else {
            vm.b bVar4 = new vm.b("AEDefaultCartDataDidUpdate", new com.aliexpress.android.aesearch.srp.module.waterfall.b(this, 0));
            this.l = bVar4;
            vm.e.a().b(bVar4);
        }
        iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "703071101")) {
            iSurgeon3.surgeon$dispatch("703071101", new Object[]{this});
        } else {
            o("event_pop_price_anim_requested", new kv1.l<l, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$subscribePopPriceAnim$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((l) obj);
                    return l.a;
                }

                public final void invoke(@Nullable l lVar) {
                    ISurgeon iSurgeon10 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon10, "1824151337")) {
                        iSurgeon10.surgeon$dispatch("1824151337", new Object[]{this, lVar});
                        return;
                    }
                    ItemListModuleViewModel itemListModuleViewModel4 = this.this$0.d;
                    if (itemListModuleViewModel4 != null) {
                        itemListModuleViewModel4.z1(true);
                    } else {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                }
            });
        }
        iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1681910453")) {
            iSurgeon4.surgeon$dispatch("1681910453", new Object[]{this});
        } else {
            o("event_pre_render_handler_ready", new kv1.l<d10.a, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule$subscribePreRenderHandler$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((d10.a) obj);
                    return l.a;
                }

                public final void invoke(@Nullable d10.a aVar3) {
                    ISurgeon iSurgeon10 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon10, "-1687880872")) {
                        iSurgeon10.surgeon$dispatch("-1687880872", new Object[]{this, aVar3});
                    } else {
                        this.this$0.o = aVar3;
                    }
                }
            });
        }
        iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "923236554")) {
            iSurgeon5.surgeon$dispatch("923236554", new Object[]{this, dVar});
            return;
        }
        context = dVar.d().getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null) {
            return;
        }
        if (this.m == null) {
            this.m = new d(this);
        }
        dVar2 = this.m;
        if (dVar2 != null) {
            ed0.b.a.f(activity, dVar2);
        }
    }

    @Override // j00.c
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "70298613")) {
            iSurgeon.surgeon$dispatch("70298613", new Object[]{this});
            return;
        }
        SRPAddCartOverlayModule sRPAddCartOverlayModule = this.f;
        if (sRPAddCartOverlayModule != null) {
            sRPAddCartOverlayModule.b();
        }
        this.f = null;
        com.aliexpress.android.aesearch.common.ahe.widget.player.b bVar = this.k;
        if (bVar != null) {
            bVar.h();
        }
        this.k = null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2027318170")) {
            iSurgeon2.surgeon$dispatch("2027318170", new Object[]{this});
        } else {
            SwipeRefreshLayout swipeRefreshLayout = this.g;
            Context context = swipeRefreshLayout != null ? swipeRefreshLayout.getContext() : null;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null && this.m != null) {
                ed0.b.a.h(activity);
            }
            this.m = null;
        }
        vm.e.a().g(this.l);
        this.l = null;
        this.e = null;
        this.g = null;
        this.h = null;
        this.n = null;
        this.i = null;
        this.j = null;
        this.o = null;
    }

    @Override // j00.c
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1471939847")) {
            iSurgeon.surgeon$dispatch("-1471939847", new Object[]{this});
            return;
        }
        com.aliexpress.android.aesearch.common.ahe.widget.player.b bVar = this.k;
        if (bVar != null) {
            bVar.l();
        }
        SRPAddCartOverlayModule sRPAddCartOverlayModule = this.f;
        if (sRPAddCartOverlayModule != null) {
            sRPAddCartOverlayModule.j();
        }
    }

    @Override // j00.c
    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1032675794")) {
            iSurgeon.surgeon$dispatch("-1032675794", new Object[]{this});
            return;
        }
        com.aliexpress.android.aesearch.common.ahe.widget.player.b bVar = this.k;
        if (bVar != null) {
            bVar.m();
        }
        SRPAddCartOverlayModule sRPAddCartOverlayModule = this.f;
        if (sRPAddCartOverlayModule != null) {
            sRPAddCartOverlayModule.l();
        }
    }

    @Override // j00.c
    public final void m(@Nullable wx.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1724917089")) {
            iSurgeon.surgeon$dispatch("1724917089", new Object[]{this, bVar});
            return;
        }
        SRPAddCartOverlayModule sRPAddCartOverlayModule = this.f;
        if (sRPAddCartOverlayModule != null) {
            sRPAddCartOverlayModule.m(bVar);
        }
    }
}
