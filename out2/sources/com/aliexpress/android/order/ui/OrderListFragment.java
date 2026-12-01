package com.aliexpress.android.order.ui;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Bundle;
import android.taobao.windvane.jsbridge.WVPluginManager;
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
import com.alibaba.global.payment.ui.viewmodel.PaymentPaymentResultActionViewModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.moduleaisku.ui.d2;
import com.aliexpress.android.order.ahe.AHEDataParserOrderContextGet;
import com.aliexpress.android.order.ahe.AHEOrderActionEventHandler;
import com.aliexpress.android.order.ahe.AHEOrderLocalNavEventHandler;
import com.aliexpress.android.order.ahe.AHEOrderPriceOpenUrlEventHandler;
import com.aliexpress.android.order.ahe.OrderAHECollectCouponEventHandler;
import com.aliexpress.android.order.ahe.OrderAHEPageRefreshEventHandler;
import com.aliexpress.android.order.ahe.OrderAHERefreshAndEditLocalDataEventHandler;
import com.aliexpress.android.order.ahe.OrderStatusInfoEventHandler;
import com.aliexpress.android.order.ahe.widget.AHEAEOrderNoticeWidgetNode;
import com.aliexpress.android.order.bridge.AEWVAIOrderItemInfo;
import com.aliexpress.android.order.types.OrderBottomActionButtonModel;
import com.aliexpress.android.order.ui.toolbar.OrderListToolbarManager;
import com.aliexpress.android.order.ui.widget.OrderAHEToast;
import com.aliexpress.android.order.ui.widget.OrderConfirmDialog;
import com.aliexpress.android.order.ui.widget.OrderConfirmReceiptGoodsDialog;
import com.aliexpress.android.order.ui.widget.tip.OrderActionTipScheduler;
import com.aliexpress.android.order.usecase.OrderCheckBoxContext;
import com.aliexpress.android.order.viewmodel.OrderListPageViewModel;
import com.aliexpress.android.order.viewmodel.OrderMergePaymentFloorViewModel;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.global.payment.one_click.OneClickResultFragment2;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.sky.user.ui.fragments.cpf.SkyCpfVerifyFragment;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.taobao.android.ultron.common.model.IDMComponent;
import io.supercharge.shimmerlayout.ShimmerLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/order/ui/OrderListFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "Lz0/b;", "<init>", "()V", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderListFragment extends AEBasicFragment implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a j = new a();

    @Nullable
    public x0 a;

    @Nullable
    public OrderAHEAdapterDelegate b;

    @Nullable
    public OrderCheckBoxContext c;

    @Nullable
    public ANCContainerView e;

    @Nullable
    public ri.a f;

    @Nullable
    public ShimmerLayout g;

    @Nullable
    public OrderListFragment$registerExternalRefreshBroadcast$receiver$1 i;

    @NotNull
    public final kotlin.e d = kotlin.f.b(new kv1.a<OrderListPageViewModel>() { // from class: com.aliexpress.android.order.ui.OrderListFragment$viewModel$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final class a implements z0.b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ OrderListFragment a;

            public a(OrderListFragment orderListFragment) {
                this.a = orderListFragment;
            }

            public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
                return a1.a(this, cls, cVar);
            }

            @NotNull
            public final <T extends v0> T b(@NotNull Class<T> cls) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "854186662")) {
                    return (T) iSurgeon.surgeon$dispatch("854186662", new Object[]{this, cls});
                }
                kotlin.jvm.internal.i.f(cls, "modelClass");
                com.aliexpress.android.order.repo.d dVar = new com.aliexpress.android.order.repo.d(null);
                return new OrderListPageViewModel(new com.aliexpress.android.order.usecase.d(dVar), new com.aliexpress.android.order.viewmodel.f(this.a.requireContext().getApplicationContext(), 2), new com.aliexpress.android.order.usecase.e(dVar), new com.aliexpress.android.order.usecase.f(dVar));
            }
        }

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final OrderListPageViewModel m848invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1196653445")) {
                return (OrderListPageViewModel) iSurgeon.surgeon$dispatch("-1196653445", new Object[]{this});
            }
            OrderListFragment orderListFragment = this.this$0;
            return (OrderListPageViewModel) new z0(orderListFragment, new a(orderListFragment)).a(OrderListPageViewModel.class);
        }
    });
    public boolean h = true;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final OrderListFragment a(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull Map map, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "613939864")) {
                return (OrderListFragment) iSurgeon.surgeon$dispatch("613939864", new Object[]{this, str, str2, str3, Boolean.valueOf(z), map});
            }
            kotlin.jvm.internal.i.f(str, "statusTab");
            OrderListFragment orderListFragment = new OrderListFragment();
            Bundle bundleA = androidx.recyclerview.widget.c.a("statusTab", str);
            if (str2 != null) {
                bundleA.putString("searchWord", str2);
            }
            if (str3 != null) {
                bundleA.putString("timeOption", str3);
            }
            bundleA.putBoolean("hideSearchBar", z);
            if (!map.isEmpty()) {
                bundleA.putString("urlParams", JSON.toJSONString(map));
            }
            orderListFragment.setArguments(bundleA);
            return orderListFragment;
        }
    }

    public static void E2(OrderListFragment orderListFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2136768083")) {
            iSurgeon.surgeon$dispatch("2136768083", new Object[]{orderListFragment});
            return;
        }
        ANCContainerView aNCContainerView = orderListFragment.e;
        if (aNCContainerView != null) {
            ANCContainerView.scrollToTop$default(aNCContainerView, false, 1, null);
        }
    }

    public static void F2(final OrderListFragment orderListFragment, com.aliexpress.android.order.viewmodel.q qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1933107912")) {
            iSurgeon.surgeon$dispatch("-1933107912", new Object[]{orderListFragment, qVar});
            return;
        }
        if (qVar instanceof com.aliexpress.android.order.viewmodel.q.f) {
            kotlin.jvm.internal.i.e(qVar, "event");
            final com.aliexpress.android.order.viewmodel.q.f fVar = (com.aliexpress.android.order.viewmodel.q.f) qVar;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-2054510315")) {
                iSurgeon2.surgeon$dispatch("-2054510315", new Object[]{orderListFragment, fVar});
                return;
            }
            Context contextRequireContext = orderListFragment.requireContext();
            kotlin.jvm.internal.i.e(contextRequireContext, "requireContext()");
            OrderConfirmDialog orderConfirmDialog = new OrderConfirmDialog(contextRequireContext);
            OrderBottomActionButtonModel.DialogData dialogDataD = fVar.d();
            kv1.a<kotlin.l> aVar = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderListFragment$showConfirmDialog$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m847invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m847invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1426854424")) {
                        iSurgeon3.surgeon$dispatch("-1426854424", new Object[]{this});
                    } else {
                        this.this$0.P2().d1().e(new com.aliexpress.android.order.viewmodel.q.b(fVar.b(), fVar.e(), fVar.a(), fVar.c()));
                    }
                }
            };
            kv1.l<String, kotlin.l> lVar = new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderListFragment$showConfirmDialog$2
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
                    if (InstrumentAPI.support(iSurgeon3, "-1769137839")) {
                        iSurgeon3.surgeon$dispatch("-1769137839", new Object[]{this, str});
                    } else {
                        kotlin.jvm.internal.i.f(str, "href");
                        this.this$0.P2().d1().e(new com.aliexpress.android.order.viewmodel.q.d(str, null, null, 6));
                    }
                }
            };
            ISurgeon iSurgeon3 = $surgeonFlag;
            orderConfirmDialog.h(dialogDataD, aVar, lVar, InstrumentAPI.support(iSurgeon3, "-759135507") ? (OrderConfirmDialog.a) iSurgeon3.surgeon$dispatch("-759135507", new Object[]{orderListFragment, fVar}) : new OrderConfirmDialog.a(new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderListFragment$buildDialogButtonCallbacks$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull String str) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1171968369")) {
                        iSurgeon4.surgeon$dispatch("-1171968369", new Object[]{this, str});
                    } else {
                        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
                        this.this$0.P2().d1().e(new com.aliexpress.android.order.viewmodel.q.d(str, null, null, 6));
                    }
                }
            }, new kv1.p<OrderBottomActionButtonModel.DialogData.ActionButton, kv1.p<? super Boolean, ? super String, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderListFragment$buildDialogButtonCallbacks$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((OrderBottomActionButtonModel.DialogData.ActionButton) obj, (kv1.p<? super Boolean, ? super String, kotlin.l>) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull OrderBottomActionButtonModel.DialogData.ActionButton actionButton, @NotNull final kv1.p<? super Boolean, ? super String, kotlin.l> pVar) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-956276450")) {
                        iSurgeon4.surgeon$dispatch("-956276450", new Object[]{this, actionButton, pVar});
                        return;
                    }
                    kotlin.jvm.internal.i.f(actionButton, "button");
                    kotlin.jvm.internal.i.f(pVar, "onResult");
                    com.aliexpress.android.order.usecase.b bVar = new com.aliexpress.android.order.usecase.b();
                    JSONObject extMap = actionButton.getExtMap();
                    final OrderListFragment orderListFragment2 = this.this$0;
                    bVar.b(extMap, new kv1.p<Boolean, String, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderListFragment$buildDialogButtonCallbacks$2.1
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
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon5, "-492119673")) {
                                iSurgeon5.surgeon$dispatch("-492119673", new Object[]{this, Boolean.valueOf(z), str});
                                return;
                            }
                            if (!z && str != null && str.length() != 0 && (context = orderListFragment2.getContext()) != null) {
                                ToastUtil.b(context, 0, str);
                            }
                            pVar.invoke(Boolean.valueOf(z), str);
                        }
                    });
                }
            }, new kv1.l<OrderBottomActionButtonModel.DialogData.ActionButton, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderListFragment$buildDialogButtonCallbacks$3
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
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-2110288262")) {
                        iSurgeon4.surgeon$dispatch("-2110288262", new Object[]{this, actionButton});
                        return;
                    }
                    kotlin.jvm.internal.i.f(actionButton, "button");
                    com.aliexpress.android.order.viewmodel.r rVarD1 = this.this$0.P2().d1();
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
                    rVarD1.e(new com.aliexpress.android.order.viewmodel.q.b(actionData, orderId, type, fVar5 != null ? fVar5.c() : null));
                }
            }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderListFragment$buildDialogButtonCallbacks$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m844invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m844invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1741681630")) {
                        iSurgeon4.surgeon$dispatch("-1741681630", new Object[]{this});
                    } else {
                        this.this$0.P2().d1().e(com.aliexpress.android.order.viewmodel.q.c.a);
                    }
                }
            }, new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderListFragment$buildDialogButtonCallbacks$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull String str) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1126703861")) {
                        iSurgeon4.surgeon$dispatch("-1126703861", new Object[]{this, str});
                    } else {
                        kotlin.jvm.internal.i.f(str, "orderId");
                        this.this$0.P2().d1().e(new com.aliexpress.android.order.viewmodel.q.a(str, InitSecurityBridge.BLANK_STRING));
                    }
                }
            }, new kv1.l<OrderBottomActionButtonModel.DialogData, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderListFragment$buildDialogButtonCallbacks$6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((OrderBottomActionButtonModel.DialogData) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull OrderBottomActionButtonModel.DialogData dialogData) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-2038750169")) {
                        iSurgeon4.surgeon$dispatch("-2038750169", new Object[]{this, dialogData});
                    } else {
                        kotlin.jvm.internal.i.f(dialogData, "secondConfirm");
                        this.this$0.P2().d1().e(new com.aliexpress.android.order.viewmodel.q.f(dialogData));
                    }
                }
            }, new kv1.l<OrderBottomActionButtonModel.UtParams, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderListFragment$buildDialogButtonCallbacks$7
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((OrderBottomActionButtonModel.UtParams) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull OrderBottomActionButtonModel.UtParams utParams) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1946710579")) {
                        iSurgeon4.surgeon$dispatch("1946710579", new Object[]{this, utParams});
                    } else {
                        kotlin.jvm.internal.i.f(utParams, "ut");
                        this.this$0.P2().d1().k(utParams.getClickName(), utParams.getArgs());
                    }
                }
            }), new kv1.l<OrderBottomActionButtonModel.UtParams, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderListFragment$showConfirmDialog$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((OrderBottomActionButtonModel.UtParams) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull OrderBottomActionButtonModel.UtParams utParams) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1572004314")) {
                        iSurgeon4.surgeon$dispatch("1572004314", new Object[]{this, utParams});
                        return;
                    }
                    kotlin.jvm.internal.i.f(utParams, "ut");
                    this.this$0.P2().d1().k(utParams.getClickName() + "_Exposure", utParams.getArgs());
                }
            });
            orderConfirmDialog.p();
            return;
        }
        if (qVar instanceof com.aliexpress.android.order.viewmodel.q.h) {
            kotlin.jvm.internal.i.e(qVar, "event");
            com.aliexpress.android.order.viewmodel.q.h hVar = (com.aliexpress.android.order.viewmodel.q.h) qVar;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "858991060")) {
                iSurgeon4.surgeon$dispatch("858991060", new Object[]{orderListFragment, hVar});
                return;
            }
            x0 x0Var = orderListFragment.a;
            if (hVar.a() == null || x0Var == null) {
                String strB = hVar.b();
                if (strB == null || strB.length() == 0) {
                    return;
                }
                ToastUtil.b(orderListFragment.requireContext(), 0, hVar.b());
                return;
            }
            OrderAHEToast orderAHEToast = OrderAHEToast.a;
            Context contextRequireContext2 = orderListFragment.requireContext();
            kotlin.jvm.internal.i.e(contextRequireContext2, "requireContext()");
            View viewRequireView = orderListFragment.requireView();
            kotlin.jvm.internal.i.e(viewRequireView, "requireView()");
            orderAHEToast.d(contextRequireContext2, viewRequireView, x0Var, hVar.a(), hVar.b());
            return;
        }
        if (qVar instanceof com.aliexpress.android.order.viewmodel.q.e) {
            kotlin.jvm.internal.i.e(qVar, "event");
            com.aliexpress.android.order.viewmodel.q.e eVar = (com.aliexpress.android.order.viewmodel.q.e) qVar;
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1667796395")) {
                iSurgeon5.surgeon$dispatch("1667796395", new Object[]{orderListFragment, eVar});
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("confirm_receipt_goods_data", JSON.toJSONString(eVar.b()));
            if (eVar.d()) {
                bundle.putString("custom_type", "US");
            }
            OrderConfirmReceiptGoodsDialog.a aVar2 = OrderConfirmReceiptGoodsDialog.A;
            OrderConfirmReceiptGoodsDialog orderConfirmReceiptGoodsDialogL = aVar2.l(bundle);
            orderConfirmReceiptGoodsDialogL.I2(aVar2.c(eVar.a(), eVar.c(), new kv1.l<com.aliexpress.android.order.viewmodel.q, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderListFragment$showConfirmReceiptGoodsDialog$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((com.aliexpress.android.order.viewmodel.q) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull com.aliexpress.android.order.viewmodel.q qVar2) {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "-1178766363")) {
                        iSurgeon6.surgeon$dispatch("-1178766363", new Object[]{this, qVar2});
                    } else {
                        kotlin.jvm.internal.i.f(qVar2, "it");
                        this.this$0.P2().d1().e(qVar2);
                    }
                }
            }));
            orderConfirmReceiptGoodsDialogL.show(orderListFragment.getChildFragmentManager(), "OrderConfirmReceiptGoodsDialog");
            return;
        }
        if (qVar instanceof com.aliexpress.android.order.viewmodel.q.g) {
            kotlin.jvm.internal.i.e(qVar, "event");
            final com.aliexpress.android.order.viewmodel.q.g gVar = (com.aliexpress.android.order.viewmodel.q.g) qVar;
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "131813137")) {
                iSurgeon6.surgeon$dispatch("131813137", new Object[]{orderListFragment, gVar});
                return;
            }
            Context contextRequireContext3 = orderListFragment.requireContext();
            kotlin.jvm.internal.i.e(contextRequireContext3, "requireContext()");
            new com.aliexpress.android.order.ui.widget.u(contextRequireContext3, gVar.c(), gVar.d()).h(new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderListFragment$showExtendDeliveryDialog$1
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
                    ISurgeon iSurgeon7 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon7, "1899802306")) {
                        iSurgeon7.surgeon$dispatch("1899802306", new Object[]{this, str});
                    } else {
                        kotlin.jvm.internal.i.f(str, "days");
                        this.this$0.P2().d1().e(new com.aliexpress.android.order.viewmodel.q.b(str, gVar.e(), gVar.a(), gVar.b()));
                    }
                }
            });
            return;
        }
        if (qVar instanceof com.aliexpress.android.order.viewmodel.q.a) {
            kotlin.jvm.internal.i.e(qVar, "event");
            com.aliexpress.android.order.viewmodel.q.a aVar3 = (com.aliexpress.android.order.viewmodel.q.a) qVar;
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "-1646306657")) {
                iSurgeon7.surgeon$dispatch("-1646306657", new Object[]{orderListFragment, aVar3});
                return;
            }
            androidx.lifecycle.x viewLifecycleOwner = orderListFragment.getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner, "viewLifecycleOwner");
            kotlinx.coroutines.f.a(androidx.lifecycle.y.a(viewLifecycleOwner), (kotlinx.coroutines.z) null, (CoroutineStart) null, new OrderListFragment$handleAsyncOperationEvent$1(aVar3, orderListFragment, null), 3);
        }
    }

    public static void G2(OrderListFragment orderListFragment, d5.c cVar) {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1986092859")) {
            iSurgeon.surgeon$dispatch("-1986092859", new Object[]{orderListFragment, cVar});
            return;
        }
        ArrayList arrayList = cVar.a;
        ArrayList arrayListE = arrayList != null ? kotlin.collections.y.E(arrayList) : null;
        if (arrayListE == null) {
            arrayListE = EmptyList.INSTANCE;
        }
        if (arrayListE.isEmpty() || (view = orderListFragment.getView()) == null) {
            return;
        }
        view.post(new com.alibaba.aliexpress.android.search.core.pop.feedback.e(orderListFragment, 1));
    }

    public static void H2(OrderListFragment orderListFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1576802155")) {
            iSurgeon.surgeon$dispatch("-1576802155", new Object[]{orderListFragment, str});
            return;
        }
        kotlin.jvm.internal.i.e(str, "message");
        if (kotlin.text.w.E(str)) {
            return;
        }
        if (kotlin.text.w.E(str)) {
            str = orderListFragment.getString(2131886722);
        }
        Snackbar.g(orderListFragment.requireView(), str, 0).i();
    }

    public static void I2(OrderListFragment orderListFragment) {
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1694450415")) {
            iSurgeon.surgeon$dispatch("-1694450415", new Object[]{orderListFragment});
            return;
        }
        ANCContainerView aNCContainerView = orderListFragment.e;
        if (aNCContainerView == null || (recyclerView = aNCContainerView.getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    public static void J2(final OrderListFragment orderListFragment, Boolean bool) {
        SwipeRefreshLayout swipeRefreshLayout;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "151712510")) {
            iSurgeon.surgeon$dispatch("151712510", new Object[]{orderListFragment, bool});
        } else if (bool.booleanValue() && (swipeRefreshLayout = orderListFragment.e) != null) {
            swipeRefreshLayout.postDelayed(new Runnable() { // from class: com.aliexpress.android.order.ui.v
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            OrderListFragment.E2((OrderListFragment) orderListFragment);
                            break;
                        case 1:
                            com.aliexpress.module.global.payment.result.e.K1((PaymentPaymentResultActionViewModel) orderListFragment);
                            break;
                        default:
                            SkyCpfVerifyFragment.U2((SkyCpfVerifyFragment) orderListFragment);
                            break;
                    }
                }
            }, 100L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    public static final void K2(OrderListFragment orderListFragment, OrderMergePaymentFloorViewModel.b bVar) {
        String string;
        orderListFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2043529152")) {
            iSurgeon.surgeon$dispatch("2043529152", new Object[]{orderListFragment, bVar});
            return;
        }
        Context context = orderListFragment.getContext();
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

    public static final void L2(OrderListFragment orderListFragment, String str) {
        orderListFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1645644265")) {
            iSurgeon.surgeon$dispatch("-1645644265", new Object[]{orderListFragment, str});
            return;
        }
        orderListFragment.O2();
        SwipeRefreshLayout swipeRefreshLayout = orderListFragment.e;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setVisibility(0);
        }
        ShimmerLayout shimmerLayout = orderListFragment.g;
        if (shimmerLayout != null) {
            shimmerLayout.setVisibility(8);
            shimmerLayout.stopShimmerAnimation();
        }
        orderListFragment.h = false;
        if (kotlin.text.w.E(str)) {
            str = orderListFragment.getString(2131886722);
            kotlin.jvm.internal.i.e(str, "getString(R.string.aeai_order_page_load_error)");
        }
        Snackbar snackbarG = Snackbar.g(orderListFragment.requireView(), str, 0);
        TextView textView = (TextView) ((BaseTransientBottomBar) snackbarG).c.findViewById(2131366459);
        if (textView != null) {
            textView.setAutoLinkMask(15);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        snackbarG.i();
    }

    public static final void M2(OrderListFragment orderListFragment) {
        kotlin.l lVar;
        orderListFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1473192409")) {
            iSurgeon.surgeon$dispatch("1473192409", new Object[]{orderListFragment});
            return;
        }
        if (orderListFragment.h) {
            SwipeRefreshLayout swipeRefreshLayout = orderListFragment.e;
            if (swipeRefreshLayout != null) {
                swipeRefreshLayout.setVisibility(4);
            }
            ShimmerLayout shimmerLayout = orderListFragment.g;
            if (shimmerLayout != null) {
                shimmerLayout.setVisibility(0);
                shimmerLayout.startShimmerAnimation();
                return;
            }
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1368878769")) {
            iSurgeon2.surgeon$dispatch("-1368878769", new Object[]{orderListFragment});
            return;
        }
        if (orderListFragment.isAdded()) {
            if (orderListFragment.f == null) {
                orderListFragment.f = new ri.a(orderListFragment.requireContext(), orderListFragment.getString(2131886720));
            }
            try {
                ri.a aVar = orderListFragment.f;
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

    public static final void N2(OrderListFragment orderListFragment, JSONObject jSONObject) {
        Object obj;
        Object obj2;
        Object obj3;
        orderListFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1454849918")) {
            iSurgeon.surgeon$dispatch("1454849918", new Object[]{orderListFragment, jSONObject});
            return;
        }
        orderListFragment.O2();
        SwipeRefreshLayout swipeRefreshLayout = orderListFragment.e;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setVisibility(0);
        }
        ShimmerLayout shimmerLayout = orderListFragment.g;
        if (shimmerLayout != null) {
            shimmerLayout.setVisibility(8);
            shimmerLayout.stopShimmerAnimation();
        }
        orderListFragment.h = false;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-572854706")) {
            iSurgeon2.surgeon$dispatch("-572854706", new Object[]{orderListFragment, jSONObject});
            return;
        }
        OrderCheckBoxContext orderCheckBoxContext = orderListFragment.c;
        if (orderCheckBoxContext == null) {
            return;
        }
        try {
            obj = Result.constructor-impl(jSONObject.getJSONObject("global"));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        if (jSONObject2 == null) {
            return;
        }
        try {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("contentText");
            obj2 = Result.constructor-impl(jSONObject3 != null ? jSONObject3.getJSONObject("i18n") : null);
        } catch (Throwable th2) {
            obj2 = Result.constructor-impl(kotlin.g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj2);
        if (th3 != null) {
            orderListFragment.R2("contentText", th3);
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        JSONObject jSONObject4 = (JSONObject) obj2;
        String string = jSONObject4 != null ? jSONObject4.getString("merge_pay_out_limit") : null;
        String str = string == null ? InitSecurityBridge.BLANK_STRING : string;
        String string2 = jSONObject4 != null ? jSONObject4.getString("merge_pay_out_line_limit") : null;
        String str2 = string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
        String string3 = jSONObject4 != null ? jSONObject4.getString("payment_disable_box_reason_different_currency") : null;
        String str3 = string3 == null ? InitSecurityBridge.BLANK_STRING : string3;
        try {
            obj3 = Result.constructor-impl(jSONObject2.getJSONObject("payInfo"));
        } catch (Throwable th4) {
            obj3 = Result.constructor-impl(kotlin.g.a(th4));
        }
        Throwable th5 = Result.exceptionOrNull-impl(obj3);
        if (th5 != null) {
            orderListFragment.R2("payInfo", th5);
        }
        JSONObject jSONObject5 = (JSONObject) (Result.isFailure-impl(obj3) ? null : obj3);
        orderCheckBoxContext.h(orderListFragment.Q2(100, "mergePayLimitOfOrder", jSONObject5), str, orderListFragment.Q2(200, "mergePayLimitOfOrderLine", jSONObject5), str2, str3);
    }

    public final void O2() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1980623494")) {
            iSurgeon.surgeon$dispatch("-1980623494", new Object[]{this});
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

    public final OrderListPageViewModel P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2048911277") ? (OrderListPageViewModel) iSurgeon.surgeon$dispatch("-2048911277", new Object[]{this}) : (OrderListPageViewModel) this.d.getValue();
    }

    public final int Q2(int i, String str, JSONObject jSONObject) {
        Integer numValueOf;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038451111")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2038451111", new Object[]{this, jSONObject, str, Integer.valueOf(i)})).intValue();
        }
        if (jSONObject != null) {
            try {
                numValueOf = Integer.valueOf(jSONObject.getIntValue(str));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            numValueOf = null;
        }
        obj = Result.constructor-impl(numValueOf);
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num == null) {
            return i;
        }
        Integer num2 = num.intValue() > 0 ? num : null;
        return num2 != null ? num2.intValue() : i;
    }

    public final void R2(String str, Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1495352293")) {
            iSurgeon.surgeon$dispatch("1495352293", new Object[]{this, str, th});
            return;
        }
        try {
            com.aliexpress.service.utils.l.c("OrderListFragment", "global." + str + " parse failed: " + th.getMessage(), new Object[0]);
            HashMap map = new HashMap();
            map.put("print", th.toString());
            map.put("tag", "ListPage_injectCheckBoxI18n_".concat(str));
            ke.i.u("OrderJSONParseError", map);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.view.View, com.aliexpress.anc.core.container.ANCContainerView] */
    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2111424439")) {
            return (View) iSurgeon.surgeon$dispatch("-2111424439", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        ShimmerLayout shimmerLayoutInflate = LayoutInflater.from(requireContext()).inflate(2131558627, viewGroup, false);
        kotlin.jvm.internal.i.d(shimmerLayoutInflate, "null cannot be cast to non-null type io.supercharge.shimmerlayout.ShimmerLayout");
        ShimmerLayout shimmerLayout = shimmerLayoutInflate;
        this.g = shimmerLayout;
        shimmerLayout.setVisibility(8);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.i.e(contextRequireContext, "requireContext()");
        ?? aNCContainerView = new ANCContainerView(contextRequireContext);
        this.e = aNCContainerView;
        RecyclerView recyclerView = aNCContainerView.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        }
        RecyclerView recyclerView2 = aNCContainerView.getRecyclerView();
        if (recyclerView2 != null) {
            OrderActionTipScheduler.a.c(recyclerView2);
        }
        aNCContainerView.setBackgroundColor(Color.parseColor("#F5F5F5"));
        Context contextRequireContext2 = requireContext();
        kotlin.jvm.internal.i.e(contextRequireContext2, "requireContext()");
        aNCContainerView.setLoadMoreProvider(new y(contextRequireContext2));
        FrameLayout frameLayout = new FrameLayout(requireContext());
        frameLayout.addView(aNCContainerView);
        frameLayout.addView(shimmerLayout);
        return frameLayout;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1769864613")) {
            iSurgeon.surgeon$dispatch("-1769864613", new Object[]{this});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            int iHashCode = activity.hashCode();
            AEWVAIOrderItemInfo.b.a.b(iHashCode);
            AEWVAIOrderItemInfo.d.a.b(iHashCode);
        }
        OrderActionTipScheduler.a.e();
        super.onDestroy();
    }

    public final void onDestroyView() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1772994954")) {
            iSurgeon.surgeon$dispatch("-1772994954", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2121974567")) {
            iSurgeon2.surgeon$dispatch("2121974567", new Object[]{this});
        } else {
            Context context = getContext();
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            OrderListFragment$registerExternalRefreshBroadcast$receiver$1 orderListFragment$registerExternalRefreshBroadcast$receiver$1 = this.i;
            if (orderListFragment$registerExternalRefreshBroadcast$receiver$1 != null && applicationContext != null) {
                try {
                    l2.a.b(applicationContext).e(orderListFragment$registerExternalRefreshBroadcast$receiver$1);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
            this.i = null;
        }
        z0.d.c().f(this);
        O2();
        this.f = null;
        ShimmerLayout shimmerLayout = this.g;
        if (shimmerLayout != null) {
            shimmerLayout.stopShimmerAnimation();
        }
        this.g = null;
        this.e = null;
        this.b = null;
        this.c = null;
        x0 x0Var = this.a;
        if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
            aHEngineH.B();
        }
        this.a = null;
        super.onDestroyView();
    }

    @Nullable
    public final z0.c onEvent(int i, @Nullable z0.a aVar, @NotNull Object... objArr) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "845983395")) {
            return (z0.c) iSurgeon.surgeon$dispatch("845983395", new Object[]{this, Integer.valueOf(i), aVar, objArr});
        }
        if (i == 3005) {
            try {
                Object objN = kotlin.collections.o.n(objArr);
                JSONObject object = JSON.parseObject(objN != null ? objN.toString() : null);
                if (kotlin.jvm.internal.i.a(object != null ? object.getString("event") : null, "AEOrderListNeedRefreshNotification") && isAdded()) {
                    P2().B1();
                }
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                HashMap mapC = com.alibaba.sky.auth.user.pojo.a.c("OrderListFragment", i.a.a(th2, new StringBuilder("parseWvEvent failed: ")), new Object[0]);
                mapC.put("print", th2.toString());
                mapC.put("tag", "ListFragment_parseWvEvent");
                ke.i.u("OrderJSONParseError", mapC);
            }
        }
        return null;
    }

    public final void onPause() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1817988385")) {
            iSurgeon.surgeon$dispatch("-1817988385", new Object[]{this});
            return;
        }
        super.onPause();
        x0 x0Var = this.a;
        if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
            aHEngineH.C();
        }
        ANCContainerView aNCContainerView = this.e;
        if (aNCContainerView != null) {
            aNCContainerView.onPause();
        }
        OrderActionTipScheduler.a.d();
        fd0.a.a.a().d(OrderListActivity.PAGE_NAME);
        gd0.e.a.a().i(OrderListActivity.PAGE_NAME);
    }

    public final void onResume() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1124721416")) {
            iSurgeon.surgeon$dispatch("1124721416", new Object[]{this});
            return;
        }
        super.onResume();
        x0 x0Var = this.a;
        if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
            aHEngineH.D();
        }
        ANCContainerView aNCContainerView = this.e;
        if (aNCContainerView != null) {
            aNCContainerView.onResume();
        }
        OrderActionTipScheduler.a.h();
    }

    public final void onStart() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1774883597")) {
            iSurgeon.surgeon$dispatch("-1774883597", new Object[]{this});
            return;
        }
        super.onStart();
        x0 x0Var = this.a;
        if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
            aHEngineH.I();
        }
        P2().x1();
    }

    public final void onStop() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-737194221")) {
            iSurgeon.surgeon$dispatch("-737194221", new Object[]{this});
            return;
        }
        super.onStop();
        x0 x0Var = this.a;
        if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
            aHEngineH.J();
        }
        P2().y1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v56, types: [com.aliexpress.android.order.ui.OrderListFragment$initToolbar$1] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.aliexpress.android.order.ui.OrderListFragment$registerFloorDelegates$1] */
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
        ANCAdapterHelper adapterHelper10;
        Map mapE;
        Object obj;
        String string;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2144330356")) {
            iSurgeon.surgeon$dispatch("2144330356", new Object[]{this, view, bundle});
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
        if (InstrumentAPI.support(iSurgeon2, "-436836238")) {
            iSurgeon2.surgeon$dispatch("-436836238", new Object[]{this});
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
                x0Var4.q(AHEAEOrderNoticeWidgetNode.AHE_WIDGET_AEORDERNOTICE, new AHEAEOrderNoticeWidgetNode.Builder());
            }
            this.c = new OrderCheckBoxContext(100, 200, 16);
            x0 x0Var5 = this.a;
            if (x0Var5 != null) {
                x0Var5.n(OrderStatusInfoEventHandler.AHE_EVENT_ID, new OrderStatusInfoEventHandler());
            }
            x0 x0Var6 = this.a;
            if (x0Var6 != null) {
                x0Var6.m(AHEDataParserAiParseUnifiedPrice.AHE_PARSER_AIPARSEUNIFIEDPRICE, new AHEDataParserAiParseUnifiedPrice());
            }
            x0 x0Var7 = this.a;
            if (x0Var7 != null) {
                x0Var7.n(AHEOrderPriceOpenUrlEventHandler.AHE_EVENT_ORDERPRICEOPENURL, new AHEOrderPriceOpenUrlEventHandler());
            }
            x0 x0Var8 = this.a;
            if (x0Var8 != null) {
                x0Var8.n(AHEOrderLocalNavEventHandler.AHE_EVENT_ORDERLOCALNAV, new AHEOrderLocalNavEventHandler());
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-885096122")) {
                iSurgeon3.surgeon$dispatch("-885096122", new Object[]{this});
            } else {
                x0 x0Var9 = this.a;
                if (x0Var9 != null) {
                    x0Var9.n(AHEOrderActionEventHandler.AHE_EVENT_ORDERBTNACTION, new AHEOrderActionEventHandler());
                }
                x0 x0Var10 = this.a;
                if (x0Var10 != null) {
                    x0Var10.m(AHEDataParserOrderContextGet.AHE_PARSER_ORDERCONTEXTGET, new AHEDataParserOrderContextGet());
                }
            }
            x0 x0Var11 = this.a;
            if (x0Var11 != null) {
                x0Var11.o(new d5.g() { // from class: com.aliexpress.android.order.ui.s
                    public final void onNotificationListener(d5.c cVar) {
                        OrderListFragment.G2(this.a, cVar);
                    }
                });
            }
        }
        WVPluginManager.registerPlugin("AEWVAIOrderItemInfo", AEWVAIOrderItemInfo.class, true);
        AppCompatActivity activity2 = getActivity();
        AppCompatActivity appCompatActivity = activity2 instanceof AppCompatActivity ? activity2 : null;
        if (appCompatActivity == null || (lifecycle = appCompatActivity.getLifecycle()) == null) {
            lifecycle = getViewLifecycleOwner().getLifecycle();
        }
        kotlin.jvm.internal.i.e(lifecycle, "(activity as? AppCompatA…wLifecycleOwner.lifecycle");
        ANCContainerView aNCContainerView = this.e;
        if (aNCContainerView != null) {
            aNCContainerView.setViewModel(P2());
        }
        ANCContainerView aNCContainerView2 = this.e;
        if (aNCContainerView2 != null) {
            aNCContainerView2.bindObserver(lifecycle);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1387644780")) {
            iSurgeon4.surgeon$dispatch("1387644780", new Object[]{this});
        } else {
            x0 x0Var12 = this.a;
            if (x0Var12 != null) {
                FragmentActivity activity3 = getActivity();
                OrderListFragment orderListFragment = activity3 instanceof ke.f ? (ke.f) activity3 : null;
                if (orderListFragment == null) {
                    orderListFragment = this;
                }
                OrderAHEAdapterDelegate orderAHEAdapterDelegate = new OrderAHEAdapterDelegate(x0Var12, orderListFragment);
                this.b = orderAHEAdapterDelegate;
                ANCContainerView aNCContainerView3 = this.e;
                if (aNCContainerView3 != null && (adapterHelper10 = aNCContainerView3.getAdapterHelper()) != null) {
                    orderAHEAdapterDelegate.setLifecycleOwner(adapterHelper10.h());
                    adapterHelper10.g().E().k(IAncItemModel.class, orderAHEAdapterDelegate);
                }
                ANCContainerView aNCContainerView4 = this.e;
                if (aNCContainerView4 != null && (adapterHelper9 = aNCContainerView4.getAdapterHelper()) != null) {
                    adapterHelper9.n(new e0(), IAncItemModel.INSTANCE.viewTypeId("native", "app_oml_recommend_std", InitSecurityBridge.BLANK_STRING));
                }
                ANCContainerView aNCContainerView5 = this.e;
                if (aNCContainerView5 != null && (adapterHelper8 = aNCContainerView5.getAdapterHelper()) != null) {
                    adapterHelper8.n(new f(), IAncItemModel.INSTANCE.viewTypeId("native", "app_omd_bottom_action_std", InitSecurityBridge.BLANK_STRING));
                }
                ANCContainerView aNCContainerView6 = this.e;
                if (aNCContainerView6 != null && (adapterHelper7 = aNCContainerView6.getAdapterHelper()) != null) {
                    adapterHelper7.n(new i(), IAncItemModel.INSTANCE.viewTypeId("native", "app_omd_bottom_action_us", InitSecurityBridge.BLANK_STRING));
                }
                ANCContainerView aNCContainerView7 = this.e;
                if (aNCContainerView7 != null && (adapterHelper6 = aNCContainerView7.getAdapterHelper()) != null) {
                    adapterHelper6.n(new n(), IAncItemModel.INSTANCE.viewTypeId("native", "app_oml_order_actions_std", InitSecurityBridge.BLANK_STRING));
                }
                ANCContainerView aNCContainerView8 = this.e;
                if (aNCContainerView8 != null && (adapterHelper5 = aNCContainerView8.getAdapterHelper()) != null) {
                    adapterHelper5.n(new m0(), IAncItemModel.INSTANCE.viewTypeId("native", "app_oml_status_tabs_std", InitSecurityBridge.BLANK_STRING));
                }
                ANCContainerView aNCContainerView9 = this.e;
                if (aNCContainerView9 != null && (adapterHelper4 = aNCContainerView9.getAdapterHelper()) != null) {
                    adapterHelper4.n(new com.aliexpress.android.order.ui.a(), IAncItemModel.INSTANCE.viewTypeId("native", "app_om_collect_order_std", InitSecurityBridge.BLANK_STRING));
                }
                ANCContainerView aNCContainerView10 = this.e;
                if (aNCContainerView10 != null && (adapterHelper3 = aNCContainerView10.getAdapterHelper()) != null) {
                    adapterHelper3.n(new b0(), IAncItemModel.INSTANCE.viewTypeId("native", "app_om_notice_std", InitSecurityBridge.BLANK_STRING));
                }
                ANCContainerView aNCContainerView11 = this.e;
                if (aNCContainerView11 != null && (adapterHelper2 = aNCContainerView11.getAdapterHelper()) != null) {
                    adapterHelper2.n(new z(), IAncItemModel.INSTANCE.viewTypeId("native", "app_oml_bottom_action_std", InitSecurityBridge.BLANK_STRING));
                }
                ANCContainerView aNCContainerView12 = this.e;
                if (aNCContainerView12 != null && (adapterHelper = aNCContainerView12.getAdapterHelper()) != null) {
                    adapterHelper.n(new i0(this, P2().p1(), new kv1.a<String>() { // from class: com.aliexpress.android.order.ui.OrderListFragment$registerFloorDelegates$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        @Nullable
                        public final String invoke() {
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon5, "-2057931302")) {
                                return (String) iSurgeon5.surgeon$dispatch("-2057931302", new Object[]{this});
                            }
                            x70.j jVar = (x70.j) this.this$0.P2().o1().getValue();
                            if (jVar != null) {
                                return jVar.f();
                            }
                            return null;
                        }
                    }, new OrderListFragment$registerFloorDelegates$2(P2())), IAncItemModel.INSTANCE.viewTypeId("native", "app_oml_search_recommend_std", InitSecurityBridge.BLANK_STRING));
                }
            }
        }
        OrderListPageViewModel orderListPageViewModelP2 = P2();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kotlin.jvm.internal.i.e(fragmentActivityRequireActivity, "requireActivity()");
        com.aliexpress.android.order.viewmodel.j0 j0VarP1 = P2().p1();
        com.aliexpress.android.order.viewmodel.r rVarD1 = P2().d1();
        OrderCheckBoxContext orderCheckBoxContext = this.c;
        kotlin.jvm.internal.i.c(orderCheckBoxContext);
        orderListPageViewModelP2.E1(new c0(fragmentActivityRequireActivity, j0VarP1, rVarD1, orderCheckBoxContext));
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "341751019")) {
            iSurgeon5.surgeon$dispatch("341751019", new Object[]{this});
        } else {
            AppCompatActivity appCompatActivityRequireActivity = requireActivity();
            AppCompatActivity appCompatActivity2 = appCompatActivityRequireActivity instanceof AppCompatActivity ? appCompatActivityRequireActivity : null;
            if (appCompatActivity2 != null) {
                Bundle arguments = getArguments();
                OrderListToolbarManager orderListToolbarManager = new OrderListToolbarManager(arguments != null && arguments.getBoolean("hideSearchBar", false), appCompatActivity2);
                orderListToolbarManager.l();
                orderListToolbarManager.g(new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderListFragment$initToolbar$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((String) obj2);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull String str) {
                        String string2;
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "-555811694")) {
                            iSurgeon6.surgeon$dispatch("-555811694", new Object[]{this, str});
                            return;
                        }
                        kotlin.jvm.internal.i.f(str, "timeOption");
                        x70.j jVar = (x70.j) this.this$0.P2().o1().getValue();
                        if (jVar == null || (string2 = jVar.g()) == null) {
                            Bundle arguments2 = this.this$0.getArguments();
                            string2 = arguments2 != null ? arguments2.getString("statusTab") : null;
                            if (string2 == null) {
                                string2 = "aeAllOrders";
                            }
                        }
                        String str2 = string2;
                        Bundle arguments3 = this.this$0.getArguments();
                        this.this$0.P2().v1(new x70.g(56, str2, arguments3 != null ? arguments3.getString("searchWord") : null, str, null, false), null);
                        ke.i.F(OrderListActivity.PAGE_NAME, "TimeFilter", kotlin.collections.h0.b(new Pair("code", str)));
                    }
                });
                orderListToolbarManager.k();
                orderListToolbarManager.h();
                androidx.lifecycle.x viewLifecycleOwner = getViewLifecycleOwner();
                kotlin.jvm.internal.i.e(viewLifecycleOwner, "viewLifecycleOwner");
                kotlinx.coroutines.f.a(androidx.lifecycle.y.a(viewLifecycleOwner), (kotlinx.coroutines.z) null, (CoroutineStart) null, new OrderListFragment$initToolbar$2(this, orderListToolbarManager, null), 3);
            }
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1015422721")) {
            iSurgeon6.surgeon$dispatch("-1015422721", new Object[]{this});
        } else {
            androidx.lifecycle.x viewLifecycleOwner2 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner2, "viewLifecycleOwner");
            kotlinx.coroutines.f.a(androidx.lifecycle.y.a(viewLifecycleOwner2), (kotlinx.coroutines.z) null, (CoroutineStart) null, new OrderListFragment$observeState$1(this, null), 3);
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "974670755")) {
            iSurgeon7.surgeon$dispatch("974670755", new Object[]{this});
        } else {
            P2().g1().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.order.ui.u
                public final void onChanged(Object obj2) {
                    OrderListFragment.H2(this.a, (String) obj2);
                }
            });
        }
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "964414118")) {
            iSurgeon8.surgeon$dispatch("964414118", new Object[]{this});
        } else {
            P2().n1().f(getViewLifecycleOwner(), new d2(this, 1));
        }
        ISurgeon iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "502478271")) {
            iSurgeon9.surgeon$dispatch("502478271", new Object[]{this});
        } else {
            androidx.lifecycle.x viewLifecycleOwner3 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner3, "viewLifecycleOwner");
            kotlinx.coroutines.f.a(androidx.lifecycle.y.a(viewLifecycleOwner3), (kotlinx.coroutines.z) null, (CoroutineStart) null, new OrderListFragment$observeAHETemplates$1(this, null), 3);
        }
        ISurgeon iSurgeon10 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon10, "1877794976")) {
            iSurgeon10.surgeon$dispatch("1877794976", new Object[]{this});
        } else {
            P2().b1().a().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.order.ui.t
                public final void onChanged(Object obj2) {
                    switch (i) {
                        case 0:
                            OrderListFragment.F2((OrderListFragment) this, (com.aliexpress.android.order.viewmodel.q) obj2);
                            break;
                        case 1:
                            OneClickResultFragment2.H3((OneClickResultFragment2) this, (IDMComponent) obj2);
                            break;
                        default:
                            com.aliexpress.module.home.homev3.view.manager.i.f((com.aliexpress.module.home.homev3.view.manager.i) this, (xp0.j) obj2);
                            break;
                    }
                }
            });
        }
        ISurgeon iSurgeon11 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon11, "-1675811808")) {
            iSurgeon11.surgeon$dispatch("-1675811808", new Object[]{this});
        } else {
            Context context = getContext();
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            if (applicationContext != null) {
                OrderListFragment$registerExternalRefreshBroadcast$receiver$1 orderListFragment$registerExternalRefreshBroadcast$receiver$1 = new OrderListFragment$registerExternalRefreshBroadcast$receiver$1(this);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("AEAddressClearanceInfoSaveSuccess");
                intentFilter.addAction("EditDisputeSuccessNotification");
                intentFilter.addAction("EditAddressRefresh");
                intentFilter.addAction("refreshOrderList");
                intentFilter.addAction("LeaveFeedbackSuccess");
                intentFilter.addAction("NewOrderDetailRefresh");
                l2.a.b(applicationContext).c(orderListFragment$registerExternalRefreshBroadcast$receiver$1, intentFilter);
                this.i = orderListFragment$registerExternalRefreshBroadcast$receiver$1;
            }
        }
        z0.d.c().a(this);
        ISurgeon iSurgeon12 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon12, "-389966396")) {
            iSurgeon12.surgeon$dispatch("-389966396", new Object[]{this});
        } else {
            Bundle arguments2 = getArguments();
            String string2 = arguments2 != null ? arguments2.getString("urlParams") : null;
            if (string2 == null || kotlin.text.w.E(string2)) {
                mapE = kotlin.collections.i0.e();
            } else {
                try {
                    obj = Result.constructor-impl(JSON.parseObject(string2));
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject != null) {
                    Map mapQ = kotlin.collections.i0.q(jSONObject);
                    mapE = new LinkedHashMap(kotlin.collections.h0.a(mapQ.size()));
                    for (Map.Entry entry : mapQ.entrySet()) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if (value == null || (string = value.toString()) == null) {
                            string = InitSecurityBridge.BLANK_STRING;
                        }
                        mapE.put(key, string);
                    }
                } else {
                    mapE = kotlin.collections.i0.e();
                }
            }
            Map map = mapE;
            Bundle arguments3 = getArguments();
            String string3 = arguments3 != null ? arguments3.getString("statusTab") : null;
            if (string3 == null) {
                string3 = "aeAllOrders";
            }
            String str = string3;
            Bundle arguments4 = getArguments();
            String string4 = arguments4 != null ? arguments4.getString("searchWord") : null;
            Bundle arguments5 = getArguments();
            P2().v1(new x70.g(24, str, string4, arguments5 != null ? arguments5.getString("timeOption") : null, map, false), null);
        }
        SwipeRefreshLayout swipeRefreshLayout = this.e;
        if (swipeRefreshLayout != null) {
            com.aliexpress.android.order.ui.widget.e.a.d(swipeRefreshLayout);
        }
    }
}
