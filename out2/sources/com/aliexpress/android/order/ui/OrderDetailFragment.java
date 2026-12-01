package com.aliexpress.android.order.ui;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.order.ahe.AHEDataParserOrderContextGet;
import com.aliexpress.android.order.ahe.AHEOrderActionEventHandler;
import com.aliexpress.android.order.ahe.AHEOrderLocalNavEventHandler;
import com.aliexpress.android.order.ahe.AHEOrderPriceOpenUrlEventHandler;
import com.aliexpress.android.order.ahe.OrderAHECollectCouponEventHandler;
import com.aliexpress.android.order.ahe.OrderAHEPageRefreshEventHandler;
import com.aliexpress.android.order.ahe.OrderAHERefreshAndEditLocalDataEventHandler;
import com.aliexpress.android.order.bridge.AEWVAIOrderItemInfo;
import com.aliexpress.android.order.types.OrderBottomActionButtonModel;
import com.aliexpress.android.order.ui.widget.OrderAHEToast;
import com.aliexpress.android.order.ui.widget.OrderConfirmDialog;
import com.aliexpress.android.order.ui.widget.OrderConfirmReceiptGoodsDialog;
import com.aliexpress.android.order.usecase.OrderCheckBoxContext;
import com.aliexpress.android.order.viewmodel.OrderDetailPageViewModel;
import com.aliexpress.android.order.viewmodel.OrderMergePaymentFloorViewModel;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.cart.anc.engine.ANCCartEngine;
import com.aliexpress.module.cart.engine.data.RenderData;
import com.aliexpress.service.nav.Nav;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import io.supercharge.shimmerlayout.ShimmerLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/order/ui/OrderDetailFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "Lcom/aliexpress/android/order/ui/d;", "Lz0/b;", "<init>", "()V", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderDetailFragment extends AEBasicFragment implements d, z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a i = new a();

    @Nullable
    public x0 a;

    @Nullable
    public OrderAHEAdapterDelegate b;

    @Nullable
    public ANCContainerView d;

    @Nullable
    public ShimmerLayout e;

    @Nullable
    public ri.a f;

    @Nullable
    public OrderDetailFragment$registerExternalRefreshBroadcast$receiver$1 h;

    @NotNull
    public final kotlin.e c = kotlin.f.b(new kv1.a<OrderDetailPageViewModel>() { // from class: com.aliexpress.android.order.ui.OrderDetailFragment$viewModel$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final class a implements z0.b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ OrderDetailFragment a;

            public a(OrderDetailFragment orderDetailFragment) {
                this.a = orderDetailFragment;
            }

            public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
                return a1.a(this, cls, cVar);
            }

            @NotNull
            public final <T extends v0> T b(@NotNull Class<T> cls) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1141095917")) {
                    return (T) iSurgeon.surgeon$dispatch("-1141095917", new Object[]{this, cls});
                }
                kotlin.jvm.internal.i.f(cls, "modelClass");
                com.aliexpress.android.order.repo.d dVar = new com.aliexpress.android.order.repo.d(null);
                return new OrderDetailPageViewModel(new com.aliexpress.android.order.usecase.c(dVar), new com.aliexpress.android.order.viewmodel.f(this.a.requireContext().getApplicationContext(), 2), new com.aliexpress.android.order.usecase.f(dVar));
            }
        }

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final OrderDetailPageViewModel m842invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1949513627")) {
                return (OrderDetailPageViewModel) iSurgeon.surgeon$dispatch("1949513627", new Object[]{this});
            }
            OrderDetailFragment orderDetailFragment = this.this$0;
            return (OrderDetailPageViewModel) new z0(orderDetailFragment, new a(orderDetailFragment)).a(OrderDetailPageViewModel.class);
        }
    });
    public boolean g = true;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final OrderDetailFragment a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "475399795")) {
                return (OrderDetailFragment) iSurgeon.surgeon$dispatch("475399795", new Object[]{this, str});
            }
            OrderDetailFragment orderDetailFragment = new OrderDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putString("tradeOrderId", str);
            orderDetailFragment.setArguments(bundle);
            return orderDetailFragment;
        }
    }

    public static void E2(OrderDetailFragment orderDetailFragment, d5.c cVar) {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-303625305")) {
            iSurgeon.surgeon$dispatch("-303625305", new Object[]{orderDetailFragment, cVar});
            return;
        }
        ArrayList arrayList = cVar.a;
        ArrayList arrayListE = arrayList != null ? kotlin.collections.y.E(arrayList) : null;
        if (arrayListE == null) {
            arrayListE = EmptyList.INSTANCE;
        }
        if (arrayListE.isEmpty() || (view = orderDetailFragment.getView()) == null) {
            return;
        }
        view.post(new com.aliexpress.android.aehome.modules.motion.b(orderDetailFragment, 1));
    }

    public static void F2(final OrderDetailFragment orderDetailFragment, com.aliexpress.android.order.viewmodel.q qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1126668119")) {
            iSurgeon.surgeon$dispatch("1126668119", new Object[]{orderDetailFragment, qVar});
            return;
        }
        if (qVar instanceof com.aliexpress.android.order.viewmodel.q.f) {
            kotlin.jvm.internal.i.e(qVar, "event");
            final com.aliexpress.android.order.viewmodel.q.f fVar = (com.aliexpress.android.order.viewmodel.q.f) qVar;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-792782904")) {
                iSurgeon2.surgeon$dispatch("-792782904", new Object[]{orderDetailFragment, fVar});
                return;
            }
            Context contextRequireContext = orderDetailFragment.requireContext();
            kotlin.jvm.internal.i.e(contextRequireContext, "requireContext()");
            OrderConfirmDialog orderConfirmDialog = new OrderConfirmDialog(contextRequireContext);
            orderConfirmDialog.h(fVar.d(), new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderDetailFragment$showConfirmDialog$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m840invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m840invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1598931797")) {
                        iSurgeon3.surgeon$dispatch("1598931797", new Object[]{this});
                    } else {
                        this.this$0.M2().a1().e(new com.aliexpress.android.order.viewmodel.q.b(fVar.b(), fVar.e(), fVar.a(), fVar.c()));
                    }
                }
            }, new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderDetailFragment$showConfirmDialog$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull String str) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1685631618")) {
                        iSurgeon3.surgeon$dispatch("-1685631618", new Object[]{this, str});
                    } else {
                        kotlin.jvm.internal.i.f(str, "href");
                        this.this$0.M2().a1().e(new com.aliexpress.android.order.viewmodel.q.d(str, null, null, 6));
                    }
                }
            }, orderDetailFragment.K2(fVar), new kv1.l<OrderBottomActionButtonModel.UtParams, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderDetailFragment$showConfirmDialog$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((OrderBottomActionButtonModel.UtParams) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull OrderBottomActionButtonModel.UtParams utParams) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-645485817")) {
                        iSurgeon3.surgeon$dispatch("-645485817", new Object[]{this, utParams});
                        return;
                    }
                    kotlin.jvm.internal.i.f(utParams, "ut");
                    this.this$0.M2().a1().k(utParams.getClickName() + "_Exposure", utParams.getArgs());
                }
            });
            orderConfirmDialog.p();
            return;
        }
        if (qVar instanceof com.aliexpress.android.order.viewmodel.q.h) {
            kotlin.jvm.internal.i.e(qVar, "event");
            com.aliexpress.android.order.viewmodel.q.h hVar = (com.aliexpress.android.order.viewmodel.q.h) qVar;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1730975937")) {
                iSurgeon3.surgeon$dispatch("1730975937", new Object[]{orderDetailFragment, hVar});
                return;
            }
            x0 x0Var = orderDetailFragment.a;
            if (hVar.a() == null || x0Var == null) {
                String strB = hVar.b();
                if (strB == null || strB.length() == 0) {
                    return;
                }
                ToastUtil.b(orderDetailFragment.requireContext(), 0, hVar.b());
                return;
            }
            OrderAHEToast orderAHEToast = OrderAHEToast.a;
            Context contextRequireContext2 = orderDetailFragment.requireContext();
            kotlin.jvm.internal.i.e(contextRequireContext2, "requireContext()");
            View viewRequireView = orderDetailFragment.requireView();
            kotlin.jvm.internal.i.e(viewRequireView, "requireView()");
            orderAHEToast.d(contextRequireContext2, viewRequireView, x0Var, hVar.a(), hVar.b());
            return;
        }
        if (qVar instanceof com.aliexpress.android.order.viewmodel.q.e) {
            kotlin.jvm.internal.i.e(qVar, "event");
            com.aliexpress.android.order.viewmodel.q.e eVar = (com.aliexpress.android.order.viewmodel.q.e) qVar;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "123797080")) {
                iSurgeon4.surgeon$dispatch("123797080", new Object[]{orderDetailFragment, eVar});
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("confirm_receipt_goods_data", JSON.toJSONString(eVar.b()));
            if (eVar.d()) {
                bundle.putString("custom_type", "US");
            }
            OrderConfirmReceiptGoodsDialog.a aVar = OrderConfirmReceiptGoodsDialog.A;
            OrderConfirmReceiptGoodsDialog orderConfirmReceiptGoodsDialogL = aVar.l(bundle);
            orderConfirmReceiptGoodsDialogL.I2(aVar.c(eVar.a(), eVar.c(), new kv1.l<com.aliexpress.android.order.viewmodel.q, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderDetailFragment$showConfirmReceiptGoodsDialog$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((com.aliexpress.android.order.viewmodel.q) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull com.aliexpress.android.order.viewmodel.q qVar2) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "898710802")) {
                        iSurgeon5.surgeon$dispatch("898710802", new Object[]{this, qVar2});
                    } else {
                        kotlin.jvm.internal.i.f(qVar2, "it");
                        this.this$0.M2().a1().e(qVar2);
                    }
                }
            }));
            orderConfirmReceiptGoodsDialogL.show(orderDetailFragment.getChildFragmentManager(), "OrderConfirmReceiptGoodsDialog");
            return;
        }
        if (qVar instanceof com.aliexpress.android.order.viewmodel.q.g) {
            kotlin.jvm.internal.i.e(qVar, "event");
            final com.aliexpress.android.order.viewmodel.q.g gVar = (com.aliexpress.android.order.viewmodel.q.g) qVar;
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-730119170")) {
                iSurgeon5.surgeon$dispatch("-730119170", new Object[]{orderDetailFragment, gVar});
                return;
            }
            Context contextRequireContext3 = orderDetailFragment.requireContext();
            kotlin.jvm.internal.i.e(contextRequireContext3, "requireContext()");
            new com.aliexpress.android.order.ui.widget.u(contextRequireContext3, gVar.c(), gVar.d()).h(new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderDetailFragment$showExtendDeliveryDialog$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull String str) {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "-1095442955")) {
                        iSurgeon6.surgeon$dispatch("-1095442955", new Object[]{this, str});
                    } else {
                        kotlin.jvm.internal.i.f(str, "days");
                        this.this$0.M2().a1().e(new com.aliexpress.android.order.viewmodel.q.b(str, gVar.e(), gVar.a(), gVar.b()));
                    }
                }
            });
            return;
        }
        if (qVar instanceof com.aliexpress.android.order.viewmodel.q.a) {
            kotlin.jvm.internal.i.e(qVar, "event");
            com.aliexpress.android.order.viewmodel.q.a aVar2 = (com.aliexpress.android.order.viewmodel.q.a) qVar;
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-847489838")) {
                iSurgeon6.surgeon$dispatch("-847489838", new Object[]{orderDetailFragment, aVar2});
                return;
            }
            androidx.lifecycle.x viewLifecycleOwner = orderDetailFragment.getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner, "viewLifecycleOwner");
            kotlinx.coroutines.f.a(androidx.lifecycle.y.a(viewLifecycleOwner), (kotlinx.coroutines.z) null, (CoroutineStart) null, new OrderDetailFragment$handleAsyncOperationEvent$1(aVar2, orderDetailFragment, null), 3);
        }
    }

    public static void G2(OrderDetailFragment orderDetailFragment) {
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "284632173")) {
            iSurgeon.surgeon$dispatch("284632173", new Object[]{orderDetailFragment});
            return;
        }
        ANCContainerView aNCContainerView = orderDetailFragment.d;
        if (aNCContainerView == null || (recyclerView = aNCContainerView.getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    public static final void H2(OrderDetailFragment orderDetailFragment, OrderMergePaymentFloorViewModel.b bVar) {
        String string;
        orderDetailFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-467333197")) {
            iSurgeon.surgeon$dispatch("-467333197", new Object[]{orderDetailFragment, bVar});
            return;
        }
        Context context = orderDetailFragment.getContext();
        if (context == null) {
            return;
        }
        if (bVar instanceof OrderMergePaymentFloorViewModel.b.c) {
            String strA = ((OrderMergePaymentFloorViewModel.b.c) bVar).a();
            if (strA == null) {
                string = context.getString(2131889880);
            } else {
                string = strA.length() > 0 ? strA : null;
                if (string == null) {
                    string = context.getString(2131889880);
                }
            }
            try {
                ToastUtil.b(context, 0, string);
                Result.constructor-impl(kotlin.l.a);
                return;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return;
            }
        }
        if (bVar instanceof OrderMergePaymentFloorViewModel.b.a) {
            try {
                Result.constructor-impl(Boolean.valueOf(Nav.d(context).z(((OrderMergePaymentFloorViewModel.b.a) bVar).a())));
                return;
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
                return;
            }
        }
        if (bVar instanceof OrderMergePaymentFloorViewModel.b.C0074b) {
            try {
                z70.b bVar2 = z70.b.a;
                JSONObject jSONObjectA = ((OrderMergePaymentFloorViewModel.b.C0074b) bVar).a();
                Result.constructor-impl(Boolean.valueOf(bVar2.a(context, "aecmd://trade/order/outstock/popup", jSONObjectA != null ? jSONObjectA.toJSONString() : null)));
            } catch (Throwable th3) {
                Result.constructor-impl(kotlin.g.a(th3));
            }
        }
    }

    public static final void I2(OrderDetailFragment orderDetailFragment) {
        kotlin.l lVar;
        orderDetailFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2063814452")) {
            iSurgeon.surgeon$dispatch("-2063814452", new Object[]{orderDetailFragment});
            return;
        }
        if (orderDetailFragment.g) {
            SwipeRefreshLayout swipeRefreshLayout = orderDetailFragment.d;
            if (swipeRefreshLayout != null) {
                swipeRefreshLayout.setVisibility(4);
            }
            ShimmerLayout shimmerLayout = orderDetailFragment.e;
            if (shimmerLayout != null) {
                shimmerLayout.setVisibility(0);
                shimmerLayout.startShimmerAnimation();
                return;
            }
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "287145282")) {
            iSurgeon2.surgeon$dispatch("287145282", new Object[]{orderDetailFragment});
            return;
        }
        if (orderDetailFragment.isAdded()) {
            if (orderDetailFragment.f == null) {
                orderDetailFragment.f = new ri.a(orderDetailFragment.requireContext(), orderDetailFragment.getString(2131886720));
            }
            try {
                ri.a aVar = orderDetailFragment.f;
                if (aVar != null) {
                    aVar.show();
                    lVar = kotlin.l.a;
                } else {
                    lVar = null;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public static final void J2(OrderDetailFragment orderDetailFragment) {
        orderDetailFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1089341605")) {
            iSurgeon.surgeon$dispatch("1089341605", new Object[]{orderDetailFragment});
            return;
        }
        orderDetailFragment.L2();
        SwipeRefreshLayout swipeRefreshLayout = orderDetailFragment.d;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setVisibility(0);
        }
        ShimmerLayout shimmerLayout = orderDetailFragment.e;
        if (shimmerLayout != null) {
            shimmerLayout.setVisibility(8);
            shimmerLayout.stopShimmerAnimation();
        }
        orderDetailFragment.g = false;
    }

    public final OrderConfirmDialog.a K2(final com.aliexpress.android.order.viewmodel.q.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "94178202") ? (OrderConfirmDialog.a) iSurgeon.surgeon$dispatch("94178202", new Object[]{this, fVar}) : new OrderConfirmDialog.a(new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderDetailFragment$buildDialogButtonCallbacks$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1974575870")) {
                    iSurgeon2.surgeon$dispatch("-1974575870", new Object[]{this, str});
                } else {
                    kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
                    this.this$0.M2().a1().e(new com.aliexpress.android.order.viewmodel.q.d(str, null, null, 6));
                }
            }
        }, new kv1.p<OrderBottomActionButtonModel.DialogData.ActionButton, kv1.p<? super Boolean, ? super String, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderDetailFragment$buildDialogButtonCallbacks$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((OrderBottomActionButtonModel.DialogData.ActionButton) obj, (kv1.p<? super Boolean, ? super String, kotlin.l>) obj2);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull OrderBottomActionButtonModel.DialogData.ActionButton actionButton, @NotNull final kv1.p<? super Boolean, ? super String, kotlin.l> pVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2081767605")) {
                    iSurgeon2.surgeon$dispatch("-2081767605", new Object[]{this, actionButton, pVar});
                    return;
                }
                kotlin.jvm.internal.i.f(actionButton, "button");
                kotlin.jvm.internal.i.f(pVar, "onResult");
                com.aliexpress.android.order.usecase.b bVar = new com.aliexpress.android.order.usecase.b();
                JSONObject extMap = actionButton.getExtMap();
                final OrderDetailFragment orderDetailFragment = this.this$0;
                bVar.b(extMap, new kv1.p<Boolean, String, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderDetailFragment$buildDialogButtonCallbacks$2.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke(((Boolean) obj).booleanValue(), (String) obj2);
                        return kotlin.l.a;
                    }

                    public final void invoke(boolean z, @Nullable String str) {
                        Context context;
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-889245132")) {
                            iSurgeon3.surgeon$dispatch("-889245132", new Object[]{this, Boolean.valueOf(z), str});
                            return;
                        }
                        if (!z && str != null && str.length() != 0 && (context = orderDetailFragment.getContext()) != null) {
                            ToastUtil.b(context, 0, str);
                        }
                        pVar.invoke(Boolean.valueOf(z), str);
                    }
                });
            }
        }, new kv1.l<OrderBottomActionButtonModel.DialogData.ActionButton, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderDetailFragment$buildDialogButtonCallbacks$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((OrderBottomActionButtonModel.DialogData.ActionButton) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull OrderBottomActionButtonModel.DialogData.ActionButton actionButton) {
                String strA;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1644306265")) {
                    iSurgeon2.surgeon$dispatch("-1644306265", new Object[]{this, actionButton});
                    return;
                }
                kotlin.jvm.internal.i.f(actionButton, "button");
                com.aliexpress.android.order.viewmodel.r rVarA1 = this.this$0.M2().a1();
                Object actionData = actionButton.getActionData();
                if (actionData == null) {
                    com.aliexpress.android.order.viewmodel.q.f fVar2 = fVar;
                    actionData = fVar2 != null ? fVar2.b() : null;
                }
                String orderId = actionButton.getOrderId();
                String str = InitSecurityBridge.BLANK_STRING;
                if (orderId == null) {
                    orderId = InitSecurityBridge.BLANK_STRING;
                }
                com.aliexpress.android.order.viewmodel.q.f fVar3 = fVar;
                if (orderId.length() == 0 && (fVar3 == null || (orderId = fVar3.e()) == null)) {
                    orderId = InitSecurityBridge.BLANK_STRING;
                }
                String type = actionButton.getType();
                if (type == null) {
                    type = InitSecurityBridge.BLANK_STRING;
                }
                com.aliexpress.android.order.viewmodel.q.f fVar4 = fVar;
                if (type.length() == 0) {
                    if (fVar4 != null && (strA = fVar4.a()) != null) {
                        str = strA;
                    }
                    type = str;
                }
                com.aliexpress.android.order.viewmodel.q.f fVar5 = fVar;
                rVarA1.e(new com.aliexpress.android.order.viewmodel.q.b(actionData, orderId, type, fVar5 != null ? fVar5.c() : null));
            }
        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderDetailFragment$buildDialogButtonCallbacks$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m839invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m839invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-698678955")) {
                    iSurgeon2.surgeon$dispatch("-698678955", new Object[]{this});
                } else {
                    this.this$0.M2().a1().e(com.aliexpress.android.order.viewmodel.q.c.a);
                }
            }
        }, new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderDetailFragment$buildDialogButtonCallbacks$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1929311362")) {
                    iSurgeon2.surgeon$dispatch("-1929311362", new Object[]{this, str});
                } else {
                    kotlin.jvm.internal.i.f(str, "orderId");
                    this.this$0.M2().a1().e(new com.aliexpress.android.order.viewmodel.q.a(str, InitSecurityBridge.BLANK_STRING));
                }
            }
        }, new kv1.l<OrderBottomActionButtonModel.DialogData, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderDetailFragment$buildDialogButtonCallbacks$6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((OrderBottomActionButtonModel.DialogData) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull OrderBottomActionButtonModel.DialogData dialogData) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1306119386")) {
                    iSurgeon2.surgeon$dispatch("1306119386", new Object[]{this, dialogData});
                } else {
                    kotlin.jvm.internal.i.f(dialogData, "secondConfirm");
                    this.this$0.M2().a1().e(new com.aliexpress.android.order.viewmodel.q.f(dialogData));
                }
            }
        }, new kv1.l<OrderBottomActionButtonModel.UtParams, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderDetailFragment$buildDialogButtonCallbacks$7
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((OrderBottomActionButtonModel.UtParams) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull OrderBottomActionButtonModel.UtParams utParams) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "810527654")) {
                    iSurgeon2.surgeon$dispatch("810527654", new Object[]{this, utParams});
                } else {
                    kotlin.jvm.internal.i.f(utParams, "ut");
                    this.this$0.M2().a1().k(utParams.getClickName(), utParams.getArgs());
                }
            }
        });
    }

    public final void L2() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "637517991")) {
            iSurgeon.surgeon$dispatch("637517991", new Object[]{this});
            return;
        }
        ri.a aVar = this.f;
        if (aVar != null) {
            try {
                aVar.dismiss();
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Result.box-impl(obj);
        }
    }

    public final OrderDetailPageViewModel M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1342753587") ? (OrderDetailPageViewModel) iSurgeon.surgeon$dispatch("1342753587", new Object[]{this}) : (OrderDetailPageViewModel) this.c.getValue();
    }

    public final void N2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1686585590")) {
            iSurgeon.surgeon$dispatch("-1686585590", new Object[]{this, str});
            return;
        }
        L2();
        SwipeRefreshLayout swipeRefreshLayout = this.d;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setVisibility(0);
        }
        ShimmerLayout shimmerLayout = this.e;
        if (shimmerLayout != null) {
            shimmerLayout.setVisibility(8);
            shimmerLayout.stopShimmerAnimation();
        }
        this.g = false;
        if (kotlin.text.w.E(str)) {
            str = getString(2131886722);
            kotlin.jvm.internal.i.e(str, "getString(R.string.aeai_order_page_load_error)");
        }
        Snackbar snackbarG = Snackbar.g(requireView(), str, 0);
        TextView textView = (TextView) ((BaseTransientBottomBar) snackbarG).c.findViewById(2131366459);
        if (textView != null) {
            textView.setAutoLinkMask(15);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        snackbarG.i();
    }

    @Override // com.aliexpress.android.order.ui.d
    public final boolean d() {
        Map<String, String> mapE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1259216625")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1259216625", new Object[]{this})).booleanValue();
        }
        OrderBottomActionButtonModel.DialogData dialogDataV0 = M2().V0();
        if (dialogDataV0 == null) {
            return false;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2132205285")) {
            iSurgeon2.surgeon$dispatch("2132205285", new Object[]{this, dialogDataV0});
        } else {
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.i.e(contextRequireContext, "requireContext()");
            OrderConfirmDialog orderConfirmDialog = new OrderConfirmDialog(contextRequireContext);
            orderConfirmDialog.h(dialogDataV0, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderDetailFragment$showExitRetentionDialog$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m841invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1320464395")) {
                        iSurgeon3.surgeon$dispatch("-1320464395", new Object[]{this});
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m841invoke();
                    return kotlin.l.a;
                }
            }, new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderDetailFragment$showExitRetentionDialog$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull String str) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "3600926")) {
                        iSurgeon3.surgeon$dispatch("3600926", new Object[]{this, str});
                    } else {
                        kotlin.jvm.internal.i.f(str, "href");
                        this.this$0.M2().a1().e(new com.aliexpress.android.order.viewmodel.q.d(str, null, null, 6));
                    }
                }
            }, K2(null), null);
            orderConfirmDialog.p();
            com.aliexpress.android.order.viewmodel.r rVarA1 = M2().a1();
            OrderBottomActionButtonModel.UtParams utParams = dialogDataV0.getUtParams();
            if (utParams == null || (mapE = utParams.getArgs()) == null) {
                mapE = kotlin.collections.i0.e();
            }
            rVarA1.k("RetentionDialogExp", mapE);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.view.View, com.aliexpress.anc.core.container.ANCContainerView] */
    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1479305782")) {
            return (View) iSurgeon.surgeon$dispatch("1479305782", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        ShimmerLayout shimmerLayoutInflate = LayoutInflater.from(requireContext()).inflate(2131558627, viewGroup, false);
        kotlin.jvm.internal.i.d(shimmerLayoutInflate, "null cannot be cast to non-null type io.supercharge.shimmerlayout.ShimmerLayout");
        ShimmerLayout shimmerLayout = shimmerLayoutInflate;
        this.e = shimmerLayout;
        shimmerLayout.setVisibility(8);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.i.e(contextRequireContext, "requireContext()");
        ?? aNCContainerView = new ANCContainerView(contextRequireContext);
        this.d = aNCContainerView;
        RecyclerView recyclerView = aNCContainerView.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        }
        FrameLayout frameLayout = new FrameLayout(requireContext());
        frameLayout.addView(aNCContainerView);
        frameLayout.addView(shimmerLayout);
        return frameLayout;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1011904178")) {
            iSurgeon.surgeon$dispatch("-1011904178", new Object[]{this});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            int iHashCode = activity.hashCode();
            AEWVAIOrderItemInfo.b.a.b(iHashCode);
            AEWVAIOrderItemInfo.d.a.b(iHashCode);
        }
        super.onDestroy();
    }

    public final void onDestroyView() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1130961897")) {
            iSurgeon.surgeon$dispatch("1130961897", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-615326828")) {
            iSurgeon2.surgeon$dispatch("-615326828", new Object[]{this});
        } else {
            Context context = getContext();
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            OrderDetailFragment$registerExternalRefreshBroadcast$receiver$1 orderDetailFragment$registerExternalRefreshBroadcast$receiver$1 = this.h;
            if (orderDetailFragment$registerExternalRefreshBroadcast$receiver$1 != null && applicationContext != null) {
                try {
                    l2.a.b(applicationContext).e(orderDetailFragment$registerExternalRefreshBroadcast$receiver$1);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
            this.h = null;
        }
        z0.d.c().f(this);
        L2();
        this.f = null;
        ShimmerLayout shimmerLayout = this.e;
        if (shimmerLayout != null) {
            shimmerLayout.stopShimmerAnimation();
        }
        this.e = null;
        this.d = null;
        this.b = null;
        x0 x0Var = this.a;
        if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
            aHEngineH.B();
        }
        this.a = null;
        super.onDestroyView();
    }

    @Nullable
    public final z0.c onEvent(int i2, @Nullable z0.a aVar, @NotNull Object... objArr) {
        Object obj;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "226644886")) {
            return (z0.c) iSurgeon.surgeon$dispatch("226644886", new Object[]{this, Integer.valueOf(i2), aVar, objArr});
        }
        if (i2 == 3005) {
            try {
                Object objN = kotlin.collections.o.n(objArr);
                JSONObject object = JSON.parseObject(objN != null ? objN.toString() : null);
                String string = object != null ? object.getString("event") : null;
                if (kotlin.jvm.internal.i.a(string, "refresh_order_detail")) {
                    if (isAdded()) {
                        M2().p1();
                    }
                } else if (kotlin.jvm.internal.i.a(string, "AEOrderDetailNeedRefreshNotification")) {
                    String string2 = (object == null || (jSONObject = object.getJSONObject("param")) == null) ? null : jSONObject.getString("orderId");
                    Bundle arguments = getArguments();
                    if (kotlin.jvm.internal.i.a(string2, arguments != null ? arguments.getString("tradeOrderId") : null) && isAdded()) {
                        M2().p1();
                    }
                }
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                HashMap mapC = com.alibaba.sky.auth.user.pojo.a.c("OrderDetailFragment", i.a.a(th2, new StringBuilder("parseWvEvent failed: ")), new Object[0]);
                mapC.put("print", th2.toString());
                mapC.put("tag", "DetailFragment_parseWvEvent");
                ke.i.u("OrderJSONParseError", mapC);
            }
        }
        return null;
    }

    public final void onPause() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1665244526")) {
            iSurgeon.surgeon$dispatch("-1665244526", new Object[]{this});
            return;
        }
        super.onPause();
        x0 x0Var = this.a;
        if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
            aHEngineH.C();
        }
        ANCContainerView aNCContainerView = this.d;
        if (aNCContainerView != null) {
            aNCContainerView.onPause();
        }
        fd0.a.a.a().d(OrderDetailActivity.PAGE_NAME);
        gd0.e.a.a().i(OrderDetailActivity.PAGE_NAME);
    }

    public final void onResume() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1564813749")) {
            iSurgeon.surgeon$dispatch("1564813749", new Object[]{this});
            return;
        }
        super.onResume();
        x0 x0Var = this.a;
        if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
            aHEngineH.D();
        }
        ANCContainerView aNCContainerView = this.d;
        if (aNCContainerView != null) {
            aNCContainerView.onResume();
        }
    }

    public final void onStart() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1622139738")) {
            iSurgeon.surgeon$dispatch("-1622139738", new Object[]{this});
            return;
        }
        super.onStart();
        x0 x0Var = this.a;
        if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
            aHEngineH.I();
        }
        M2().m1();
    }

    public final void onStop() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1009361664")) {
            iSurgeon.surgeon$dispatch("-1009361664", new Object[]{this});
            return;
        }
        super.onStop();
        x0 x0Var = this.a;
        if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
            aHEngineH.J();
        }
        M2().n1();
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
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Lifecycle lifecycle;
        ANCAdapterHelper adapterHelper;
        ANCAdapterHelper adapterHelper2;
        ANCAdapterHelper adapterHelper3;
        ANCAdapterHelper adapterHelper4;
        ANCAdapterHelper adapterHelper5;
        ANCAdapterHelper adapterHelper6;
        ANCAdapterHelper adapterHelper7;
        ANCAdapterHelper adapterHelper8;
        ANCAdapterHelper adapterHelper9;
        final int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-850914905")) {
            iSurgeon.surgeon$dispatch("-850914905", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*tf0.b*/.onViewCreated(view, bundle);
        ke.f activity = getActivity();
        ke.f fVar = activity instanceof ke.f ? activity : null;
        if (fVar != null) {
            fd0.a.a.a().e(fVar);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-639698209")) {
            iSurgeon2.surgeon$dispatch("-639698209", new Object[]{this});
        } else {
            x0 x0Var = new x0(com.lazada.msg.ui.component.translationpanel.i.a("aeg_order", true));
            this.a = x0Var;
            x0Var.n(OrderAHERefreshAndEditLocalDataEventHandler.AHE_EVENT_ID, new OrderAHERefreshAndEditLocalDataEventHandler());
            x0 x0Var2 = this.a;
            if (x0Var2 != null) {
                x0Var2.n(596685058997605181L, new OrderAHEPageRefreshEventHandler());
            }
            x0 x0Var3 = this.a;
            if (x0Var3 != null) {
                x0Var3.n(OrderAHECollectCouponEventHandler.AHE_EVENT_ID, new OrderAHECollectCouponEventHandler());
            }
            x0 x0Var4 = this.a;
            if (x0Var4 != null) {
                x0Var4.m(AHEDataParserAiParseUnifiedPrice.AHE_PARSER_AIPARSEUNIFIEDPRICE, new AHEDataParserAiParseUnifiedPrice());
            }
            x0 x0Var5 = this.a;
            if (x0Var5 != null) {
                x0Var5.n(AHEOrderPriceOpenUrlEventHandler.AHE_EVENT_ORDERPRICEOPENURL, new AHEOrderPriceOpenUrlEventHandler());
            }
            x0 x0Var6 = this.a;
            if (x0Var6 != null) {
                x0Var6.n(AHEOrderLocalNavEventHandler.AHE_EVENT_ORDERLOCALNAV, new AHEOrderLocalNavEventHandler());
            }
            x0 x0Var7 = this.a;
            if (x0Var7 != null) {
                x0Var7.n(AHEOrderActionEventHandler.AHE_EVENT_ORDERBTNACTION, new AHEOrderActionEventHandler());
            }
            x0 x0Var8 = this.a;
            if (x0Var8 != null) {
                x0Var8.m(AHEDataParserOrderContextGet.AHE_PARSER_ORDERCONTEXTGET, new AHEDataParserOrderContextGet());
            }
            x0 x0Var9 = this.a;
            if (x0Var9 != null) {
                x0Var9.o(new d5.g() { // from class: com.aliexpress.android.order.ui.k
                    public final void onNotificationListener(d5.c cVar) {
                        OrderDetailFragment.E2(this.a, cVar);
                    }
                });
            }
        }
        AppCompatActivity activity2 = getActivity();
        AppCompatActivity appCompatActivity = activity2 instanceof AppCompatActivity ? activity2 : null;
        if (appCompatActivity == null || (lifecycle = appCompatActivity.getLifecycle()) == null) {
            lifecycle = getViewLifecycleOwner().getLifecycle();
        }
        kotlin.jvm.internal.i.e(lifecycle, "(activity as? AppCompatA…wLifecycleOwner.lifecycle");
        ANCContainerView aNCContainerView = this.d;
        if (aNCContainerView != null) {
            aNCContainerView.setViewModel(M2());
        }
        ANCContainerView aNCContainerView2 = this.d;
        if (aNCContainerView2 != null) {
            aNCContainerView2.bindObserver(lifecycle);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1471151001")) {
            iSurgeon3.surgeon$dispatch("1471151001", new Object[]{this});
        } else {
            x0 x0Var10 = this.a;
            if (x0Var10 != null) {
                FragmentActivity activity3 = getActivity();
                OrderDetailFragment orderDetailFragment = activity3 instanceof ke.f ? (ke.f) activity3 : null;
                if (orderDetailFragment == null) {
                    orderDetailFragment = this;
                }
                OrderAHEAdapterDelegate orderAHEAdapterDelegate = new OrderAHEAdapterDelegate(x0Var10, orderDetailFragment);
                this.b = orderAHEAdapterDelegate;
                ANCContainerView aNCContainerView3 = this.d;
                if (aNCContainerView3 != null && (adapterHelper9 = aNCContainerView3.getAdapterHelper()) != null) {
                    orderAHEAdapterDelegate.setLifecycleOwner(adapterHelper9.h());
                    adapterHelper9.g().E().k(IAncItemModel.class, orderAHEAdapterDelegate);
                }
                ANCContainerView aNCContainerView4 = this.d;
                if (aNCContainerView4 != null && (adapterHelper8 = aNCContainerView4.getAdapterHelper()) != null) {
                    adapterHelper8.n(new e0(), IAncItemModel.INSTANCE.viewTypeId("native", "app_oml_recommend_std", InitSecurityBridge.BLANK_STRING));
                }
                ANCContainerView aNCContainerView5 = this.d;
                if (aNCContainerView5 != null && (adapterHelper7 = aNCContainerView5.getAdapterHelper()) != null) {
                    adapterHelper7.n(new f(), IAncItemModel.INSTANCE.viewTypeId("native", "app_omd_bottom_action_std", InitSecurityBridge.BLANK_STRING));
                }
                ANCContainerView aNCContainerView6 = this.d;
                if (aNCContainerView6 != null && (adapterHelper6 = aNCContainerView6.getAdapterHelper()) != null) {
                    adapterHelper6.n(new i(), IAncItemModel.INSTANCE.viewTypeId("native", "app_omd_bottom_action_us", InitSecurityBridge.BLANK_STRING));
                }
                ANCContainerView aNCContainerView7 = this.d;
                if (aNCContainerView7 != null && (adapterHelper5 = aNCContainerView7.getAdapterHelper()) != null) {
                    adapterHelper5.n(new n(), IAncItemModel.INSTANCE.viewTypeId("native", "app_oml_order_actions_std", InitSecurityBridge.BLANK_STRING));
                }
                ANCContainerView aNCContainerView8 = this.d;
                if (aNCContainerView8 != null && (adapterHelper4 = aNCContainerView8.getAdapterHelper()) != null) {
                    adapterHelper4.n(new d0(), IAncItemModel.INSTANCE.viewTypeId("native", "app_omd_status_reminder_std", InitSecurityBridge.BLANK_STRING));
                }
                ANCContainerView aNCContainerView9 = this.d;
                if (aNCContainerView9 != null && (adapterHelper3 = aNCContainerView9.getAdapterHelper()) != null) {
                    adapterHelper3.n(new com.aliexpress.android.order.ui.a(), IAncItemModel.INSTANCE.viewTypeId("native", "app_om_collect_order_std", InitSecurityBridge.BLANK_STRING));
                }
                ANCContainerView aNCContainerView10 = this.d;
                if (aNCContainerView10 != null && (adapterHelper2 = aNCContainerView10.getAdapterHelper()) != null) {
                    adapterHelper2.n(new b0(), IAncItemModel.INSTANCE.viewTypeId("native", "app_om_notice_std", InitSecurityBridge.BLANK_STRING));
                }
                ANCContainerView aNCContainerView11 = this.d;
                if (aNCContainerView11 != null && (adapterHelper = aNCContainerView11.getAdapterHelper()) != null) {
                    adapterHelper.n(new c(), IAncItemModel.INSTANCE.viewTypeId("native", "app_om_detail_delay_compensation_std", InitSecurityBridge.BLANK_STRING));
                }
            }
        }
        OrderDetailPageViewModel orderDetailPageViewModelM2 = M2();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kotlin.jvm.internal.i.e(fragmentActivityRequireActivity, "requireActivity()");
        orderDetailPageViewModelM2.r1(new c0(fragmentActivityRequireActivity, M2().f1(), M2().a1(), new OrderCheckBoxContext(Integer.MAX_VALUE, Integer.MAX_VALUE, 28)));
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1402711266")) {
            iSurgeon4.surgeon$dispatch("-1402711266", new Object[]{this});
        } else {
            AppCompatActivity appCompatActivityRequireActivity = requireActivity();
            AppCompatActivity appCompatActivity2 = appCompatActivityRequireActivity instanceof AppCompatActivity ? appCompatActivityRequireActivity : null;
            if (appCompatActivity2 != null) {
                com.aliexpress.android.order.ui.toolbar.a aVar = new com.aliexpress.android.order.ui.toolbar.a(appCompatActivity2);
                androidx.lifecycle.x viewLifecycleOwner = getViewLifecycleOwner();
                kotlin.jvm.internal.i.e(viewLifecycleOwner, "viewLifecycleOwner");
                kotlinx.coroutines.f.a(androidx.lifecycle.y.a(viewLifecycleOwner), (kotlinx.coroutines.z) null, (CoroutineStart) null, new OrderDetailFragment$initToolbar$1(this, aVar, null), 3);
                Bundle arguments = getArguments();
                aVar.c(arguments != null ? arguments.getString("tradeOrderId") : null);
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "740821292")) {
            iSurgeon5.surgeon$dispatch("740821292", new Object[]{this});
        } else {
            androidx.lifecycle.x viewLifecycleOwner2 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner2, "viewLifecycleOwner");
            kotlinx.coroutines.f.a(androidx.lifecycle.y.a(viewLifecycleOwner2), (kotlinx.coroutines.z) null, (CoroutineStart) null, new OrderDetailFragment$observeState$1(this, null), 3);
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1491275534")) {
            iSurgeon6.surgeon$dispatch("-1491275534", new Object[]{this});
        } else {
            androidx.lifecycle.x viewLifecycleOwner3 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner3, "viewLifecycleOwner");
            kotlinx.coroutines.f.a(androidx.lifecycle.y.a(viewLifecycleOwner3), (kotlinx.coroutines.z) null, (CoroutineStart) null, new OrderDetailFragment$observeAHETemplates$1(this, null), 3);
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "1836853651")) {
            iSurgeon7.surgeon$dispatch("1836853651", new Object[]{this});
        } else {
            M2().Y0().a().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.order.ui.j
                public final void onChanged(Object obj) {
                    switch (i2) {
                        case 0:
                            OrderDetailFragment.F2((OrderDetailFragment) this, (com.aliexpress.android.order.viewmodel.q) obj);
                            break;
                        default:
                            ANCCartEngine.h((ANCCartEngine) this, (RenderData.PageConfig) obj);
                            break;
                    }
                }
            });
        }
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "-16092211")) {
            iSurgeon8.surgeon$dispatch("-16092211", new Object[]{this});
        } else {
            Context context = getContext();
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            if (applicationContext != null) {
                OrderDetailFragment$registerExternalRefreshBroadcast$receiver$1 orderDetailFragment$registerExternalRefreshBroadcast$receiver$1 = new OrderDetailFragment$registerExternalRefreshBroadcast$receiver$1(this);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("AEAddressClearanceInfoSaveSuccess");
                intentFilter.addAction("EditDisputeSuccessNotification");
                intentFilter.addAction("EditAddressRefresh");
                intentFilter.addAction("NewOrderDetailRefresh");
                l2.a.b(applicationContext).c(orderDetailFragment$registerExternalRefreshBroadcast$receiver$1, intentFilter);
                this.h = orderDetailFragment$registerExternalRefreshBroadcast$receiver$1;
            }
        }
        z0.d.c().a(this);
        ISurgeon iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "50125937")) {
            iSurgeon9.surgeon$dispatch("50125937", new Object[]{this});
        } else {
            Bundle arguments2 = getArguments();
            String string = arguments2 != null ? arguments2.getString("tradeOrderId") : null;
            if (string == null || string.length() == 0) {
                N2("tradeOrderId is required");
            } else {
                M2().j1(string);
            }
        }
        SwipeRefreshLayout swipeRefreshLayout = this.d;
        if (swipeRefreshLayout != null) {
            com.aliexpress.android.order.ui.widget.e.a.d(swipeRefreshLayout);
        }
    }
}
