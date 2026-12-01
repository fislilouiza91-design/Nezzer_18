package com.aliexpress.android.order.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.service.searchlist.ISearchListModuleService;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.base.AEBasicFragment;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i0 extends st.a<com.aliexpress.android.order.viewmodel.h0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final WeakReference<AEBasicFragment> a;

    @Nullable
    public final com.aliexpress.android.order.viewmodel.j0 b;

    @NotNull
    public final OrderListFragment$registerFloorDelegates$1 c;

    @NotNull
    public final OrderListFragment$registerFloorDelegates$2 d;

    @Nullable
    public OrderSearchRecommendHolder e;

    @Nullable
    public String f;

    @Nullable
    public nz.a g;

    @NotNull
    public final j0 h = new j0(this);

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[OrderSearchRecommendQueryPolicy.Decision.values().length];
            iArr[OrderSearchRecommendQueryPolicy.Decision.SKIP_EMPTY_QUERY.ordinal()] = 1;
            iArr[OrderSearchRecommendQueryPolicy.Decision.CREATE.ordinal()] = 2;
            iArr[OrderSearchRecommendQueryPolicy.Decision.REFRESH.ordinal()] = 3;
            iArr[OrderSearchRecommendQueryPolicy.Decision.SKIP_SAME_QUERY.ordinal()] = 4;
            a = iArr;
        }
    }

    public i0(@NotNull OrderListFragment orderListFragment, @Nullable com.aliexpress.android.order.viewmodel.j0 j0Var, @NotNull OrderListFragment$registerFloorDelegates$1 orderListFragment$registerFloorDelegates$1, @NotNull OrderListFragment$registerFloorDelegates$2 orderListFragment$registerFloorDelegates$2) {
        this.a = new WeakReference<>(orderListFragment);
        this.b = j0Var;
        this.c = orderListFragment$registerFloorDelegates$1;
        this.d = orderListFragment$registerFloorDelegates$2;
    }

    public static final void s(i0 i0Var, boolean z) {
        int i = 0;
        i0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "194928247")) {
            iSurgeon.surgeon$dispatch("194928247", new Object[]{i0Var, Boolean.valueOf(z)});
            return;
        }
        try {
            OrderSearchRecommendHolder orderSearchRecommendHolder = i0Var.e;
            View view = orderSearchRecommendHolder != null ? ((RecyclerView.ViewHolder) orderSearchRecommendHolder).itemView : null;
            if (view != null) {
                if (!z) {
                    i = 8;
                }
                view.setVisibility(i);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static final void t(i0 i0Var, nz.d dVar, boolean z) {
        i0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927795612")) {
            iSurgeon.surgeon$dispatch("-1927795612", new Object[]{i0Var, dVar, Boolean.valueOf(z)});
            return;
        }
        try {
            ke.i.u("OrderJSONParseError", k0.a.a(dVar.b(), dVar.d(), z, dVar.e()));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1893840680")) {
            return (OrderSearchRecommendHolder) iSurgeon.surgeon$dispatch("-1893840680", new Object[]{this, viewGroup});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        return u(viewGroup);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a8  */
    @Override // com.aliexpress.anc.adapter.multitype.h, com.aliexpress.anc.adapter.multitype.c
    public final RecyclerView.ViewHolder preInitHolder(ViewGroup viewGroup, Object obj) {
        Object obj2;
        nz.b bVar;
        Map<String, String> mapD;
        Object obj3;
        Object obj4;
        OrderSearchRecommendHolder orderSearchRecommendHolder;
        com.aliexpress.android.order.viewmodel.h0 h0Var = (com.aliexpress.android.order.viewmodel.h0) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1705588573")) {
            return (OrderSearchRecommendHolder) iSurgeon.surgeon$dispatch("1705588573", new Object[]{this, viewGroup, h0Var});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        kotlin.jvm.internal.i.f(h0Var, AHEWrapperView.DATA);
        String str = (String) invoke();
        OrderSearchRecommendQueryPolicy orderSearchRecommendQueryPolicy = OrderSearchRecommendQueryPolicy.a;
        int i = a.a[orderSearchRecommendQueryPolicy.a(this.f, str).ordinal()];
        if (i == 1) {
            OrderSearchRecommendHolder orderSearchRecommendHolder2 = this.e;
            return orderSearchRecommendHolder2 == null ? u(viewGroup) : orderSearchRecommendHolder2;
        }
        if (i != 2) {
            if (i == 3) {
                String strB = orderSearchRecommendQueryPolicy.b(str);
                nz.a aVar = this.g;
                if (aVar == null) {
                    OrderSearchRecommendHolder orderSearchRecommendHolder3 = this.e;
                    return orderSearchRecommendHolder3 == null ? u(viewGroup) : orderSearchRecommendHolder3;
                }
                try {
                    Result.constructor-impl(Boolean.valueOf(nz.a.C0171a.a(aVar, orderSearchRecommendQueryPolicy.c(strB), 2)));
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
                this.f = strB;
            }
        } else if (this.e == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1579486140")) {
                orderSearchRecommendHolder = (OrderSearchRecommendHolder) iSurgeon2.surgeon$dispatch("-1579486140", new Object[]{this, viewGroup, h0Var});
            } else {
                AEBasicFragment aEBasicFragment = this.a.get();
                if (aEBasicFragment == null) {
                    orderSearchRecommendHolder = null;
                } else {
                    try {
                        obj2 = Result.constructor-impl((ISearchListModuleService) com.alibaba.droid.ripper.c.getServiceInstance(ISearchListModuleService.class));
                    } catch (Throwable th2) {
                        obj2 = Result.constructor-impl(kotlin.g.a(th2));
                    }
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    ISearchListModuleService iSearchListModuleService = (ISearchListModuleService) obj2;
                    if (iSearchListModuleService == null) {
                        orderSearchRecommendHolder = null;
                    } else {
                        String strB2 = orderSearchRecommendQueryPolicy.b(h0Var.O0());
                        String strN0 = h0Var.N0();
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-892220468")) {
                            bVar = (nz.b) iSurgeon3.surgeon$dispatch("-892220468", new Object[]{this, strB2, strN0});
                        } else {
                            kotlin.jvm.internal.i.f(strB2, "query");
                            com.aliexpress.android.order.viewmodel.j0 j0Var = this.b;
                            Map mapE = (j0Var == null || (mapD = j0Var.d()) == null) ? kotlin.collections.i0.e() : kotlin.collections.i0.q(mapD);
                            String strB3 = orderSearchRecommendQueryPolicy.b(strB2);
                            if (strN0 == null) {
                                strN0 = "orderList";
                            }
                            bVar = new nz.b(strB3, strN0, OrderListActivity.SPM_B, OrderListActivity.PAGE_NAME, mapE);
                        }
                        try {
                            obj3 = Result.constructor-impl(iSearchListModuleService.createBridge(aEBasicFragment, bVar, this.h));
                        } catch (Throwable th3) {
                            obj3 = Result.constructor-impl(kotlin.g.a(th3));
                        }
                        if (Result.isFailure-impl(obj3)) {
                            obj3 = null;
                        }
                        nz.a aVar2 = (nz.a) obj3;
                        if (aVar2 == null) {
                            orderSearchRecommendHolder = null;
                        } else {
                            try {
                                Context context = viewGroup.getContext();
                                kotlin.jvm.internal.i.e(context, "parent.context");
                                obj4 = Result.constructor-impl(aVar2.c(context));
                            } catch (Throwable th4) {
                                obj4 = Result.constructor-impl(kotlin.g.a(th4));
                            }
                            if (Result.isFailure-impl(obj4)) {
                                obj4 = null;
                            }
                            View view = (View) obj4;
                            if (view == null) {
                                orderSearchRecommendHolder = null;
                            } else {
                                ViewParent parent = view.getParent();
                                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(view);
                                }
                                OrderSearchRecommendHolder orderSearchRecommendHolder4 = new OrderSearchRecommendHolder(view);
                                this.e = orderSearchRecommendHolder4;
                                this.g = aVar2;
                                this.f = strB2;
                                try {
                                    Result.constructor-impl(Boolean.valueOf(nz.a.C0171a.a(aVar2, null, 3)));
                                } catch (Throwable th5) {
                                    Result.constructor-impl(kotlin.g.a(th5));
                                }
                                orderSearchRecommendHolder = orderSearchRecommendHolder4;
                            }
                        }
                    }
                }
            }
            if (orderSearchRecommendHolder == null) {
                return u(viewGroup);
            }
            this.e = orderSearchRecommendHolder;
        }
        OrderSearchRecommendHolder orderSearchRecommendHolder5 = this.e;
        if (orderSearchRecommendHolder5 != null) {
            orderSearchRecommendHolder5.S(h0Var);
        }
        return this.e;
    }

    public final OrderSearchRecommendHolder u(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298465205")) {
            return (OrderSearchRecommendHolder) iSurgeon.surgeon$dispatch("-298465205", new Object[]{this, viewGroup});
        }
        OrderSearchRecommendHolder orderSearchRecommendHolder = this.e;
        if (orderSearchRecommendHolder != null) {
            return orderSearchRecommendHolder;
        }
        View view = new View(viewGroup.getContext());
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, 1));
        return new OrderSearchRecommendHolder(view);
    }
}
