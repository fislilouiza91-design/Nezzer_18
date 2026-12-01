package com.aliexpress.android.order.ui;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.button.TouchDelegateCheckBox;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.viewmodel.OrderMergePaymentFloorViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.module.placeorder.biz.components_v2.address_checkout2.galaxy.AddressVH;
import com.aliexpress.service.nav.Nav;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/order/ui/OrderMergePaymentHolder;", "Lcom/aliexpress/android/order/ui/OrderBaseFloorHolder;", "Lcom/aliexpress/android/order/viewmodel/OrderMergePaymentFloorViewModel;", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderMergePaymentHolder extends OrderBaseFloorHolder<OrderMergePaymentFloorViewModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final LinearLayout a;

    @Nullable
    public final TouchDelegateCheckBox b;

    @Nullable
    public final TextView c;

    @Nullable
    public final TextView d;

    public OrderMergePaymentHolder(@NotNull View view) {
        super(view);
        this.a = (LinearLayout) view.findViewById(2131361981);
        this.b = view.findViewById(2131362011);
        this.c = (TextView) view.findViewById(2131362056);
        this.d = (TextView) view.findViewById(2131361997);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.android.order.ui.OrderMergePaymentHolder$bindPayButton$1$1] */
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
    public static void T(final OrderMergePaymentFloorViewModel orderMergePaymentFloorViewModel, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-814380185")) {
            iSurgeon.surgeon$dispatch("-814380185", new Object[]{orderMergePaymentFloorViewModel, view});
        } else {
            kotlin.jvm.internal.i.f(orderMergePaymentFloorViewModel, "$vm");
            z70.a.a.a(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderMergePaymentHolder$bindPayButton$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m849invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m849invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-953658883")) {
                        iSurgeon2.surgeon$dispatch("-953658883", new Object[]{this});
                    } else {
                        orderMergePaymentFloorViewModel.U0();
                    }
                }
            });
        }
    }

    public static void U(OrderMergePaymentHolder orderMergePaymentHolder, OrderMergePaymentFloorViewModel orderMergePaymentFloorViewModel, View view) {
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2036224033")) {
            iSurgeon.surgeon$dispatch("-2036224033", new Object[]{orderMergePaymentHolder, orderMergePaymentFloorViewModel, view});
            return;
        }
        kotlin.jvm.internal.i.f(orderMergePaymentHolder, "this$0");
        kotlin.jvm.internal.i.f(orderMergePaymentFloorViewModel, "$vm");
        x70.l lVarV0 = orderMergePaymentFloorViewModel.V0();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-318773804")) {
            iSurgeon2.surgeon$dispatch("-318773804", new Object[]{orderMergePaymentHolder, lVarV0});
            return;
        }
        if (lVarV0 instanceof x70.l.b) {
            strA = ((x70.l.b) lVarV0).a();
        } else if (!(lVarV0 instanceof x70.l.c)) {
            return;
        } else {
            strA = ((x70.l.c) lVarV0).a();
        }
        if (strA.length() > 0) {
            try {
                ToastUtil.b(((RecyclerView.ViewHolder) orderMergePaymentHolder).itemView.getContext(), 0, strA);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    public static final void V(OrderMergePaymentHolder orderMergePaymentHolder, OrderMergePaymentFloorViewModel.b bVar) {
        String string;
        orderMergePaymentHolder.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1130821738")) {
            iSurgeon.surgeon$dispatch("-1130821738", new Object[]{orderMergePaymentHolder, bVar});
            return;
        }
        Context context = ((RecyclerView.ViewHolder) orderMergePaymentHolder).itemView.getContext();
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.android.order.ui.OrderMergePaymentHolder$wireCallbacks$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.android.order.ui.OrderMergePaymentHolder$wireCallbacks$2] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.aliexpress.android.order.ui.OrderMergePaymentHolder$wireCallbacks$3] */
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
    @Override // com.aliexpress.android.order.ui.OrderBaseFloorHolder
    public final void S(dt.a aVar) {
        final int i = 0;
        final OrderMergePaymentFloorViewModel orderMergePaymentFloorViewModel = (OrderMergePaymentFloorViewModel) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "752705832")) {
            iSurgeon.surgeon$dispatch("752705832", new Object[]{this, orderMergePaymentFloorViewModel});
            return;
        }
        if (orderMergePaymentFloorViewModel == 0) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1886972683")) {
            iSurgeon2.surgeon$dispatch("1886972683", new Object[]{this, orderMergePaymentFloorViewModel});
        } else {
            boolean zO0 = orderMergePaymentFloorViewModel.O0();
            LinearLayout linearLayout = this.a;
            if (zO0) {
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                TextView textView = this.c;
                if (textView != null) {
                    String strN0 = orderMergePaymentFloorViewModel.N0();
                    if (strN0 == null) {
                        strN0 = InitSecurityBridge.BLANK_STRING;
                    }
                    textView.setText(strN0);
                }
                TouchDelegateCheckBox touchDelegateCheckBox = this.b;
                if (touchDelegateCheckBox != null) {
                    touchDelegateCheckBox.setChecked(orderMergePaymentFloorViewModel.W0());
                }
                if (touchDelegateCheckBox != null) {
                    touchDelegateCheckBox.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.order.ui.a0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            switch (i) {
                                case 0:
                                    OrderMergePaymentHolder.U((OrderMergePaymentHolder) this, (OrderMergePaymentFloorViewModel) orderMergePaymentFloorViewModel, view);
                                    break;
                                default:
                                    AddressVH.create.1.X((com.aliexpress.module.placeorder.biz.components_v2.address_checkout2.galaxy.b) this, (com.aliexpress.module.placeorder.biz.components_v2.address_checkout2.galaxy.a) orderMergePaymentFloorViewModel, view);
                                    break;
                            }
                        }
                    });
                }
            } else if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2042430523")) {
            iSurgeon3.surgeon$dispatch("2042430523", new Object[]{this, orderMergePaymentFloorViewModel});
        } else {
            TextView textView2 = this.d;
            if (textView2 != null) {
                textView2.setText(orderMergePaymentFloorViewModel.Y0(orderMergePaymentFloorViewModel.T0().size()));
            }
            if (textView2 != null) {
                textView2.setBackgroundResource(2131233556);
            }
            if (textView2 != null) {
                textView2.setEnabled(!orderMergePaymentFloorViewModel.X0());
            }
            if (textView2 != null) {
                textView2.setOnClickListener(new com.alibaba.aliexpresshd.home.splash.x(orderMergePaymentFloorViewModel, 4));
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1012962001")) {
            iSurgeon4.surgeon$dispatch("-1012962001", new Object[]{this, orderMergePaymentFloorViewModel});
            return;
        }
        orderMergePaymentFloorViewModel.f1(new kv1.p<String, Map<String, ? extends String>, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderMergePaymentHolder$wireCallbacks$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, (Map<String, String>) obj2);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str, @NotNull Map<String, String> map) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-745272291")) {
                    iSurgeon5.surgeon$dispatch("-745272291", new Object[]{this, str, map});
                    return;
                }
                kotlin.jvm.internal.i.f(str, "clickName");
                kotlin.jvm.internal.i.f(map, "args");
                try {
                    String str2 = map.get("spm-cnt");
                    if (str2 == null) {
                        str2 = "a1z65.Page_OrderList." + str + ".0";
                    } else {
                        if (str2.length() <= 0) {
                            str2 = null;
                        }
                        if (str2 == null) {
                            str2 = "a1z65.Page_OrderList." + str + ".0";
                        }
                    }
                    ke.i.E("Page_OrderList", str, str2, kotlin.collections.i0.s(map));
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
        });
        orderMergePaymentFloorViewModel.b1(new kv1.l<OrderMergePaymentFloorViewModel.b, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderMergePaymentHolder$wireCallbacks$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((OrderMergePaymentFloorViewModel.b) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull OrderMergePaymentFloorViewModel.b bVar) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "1418546668")) {
                    iSurgeon5.surgeon$dispatch("1418546668", new Object[]{this, bVar});
                } else {
                    kotlin.jvm.internal.i.f(bVar, "result");
                    OrderMergePaymentHolder.V(this.this$0, bVar);
                }
            }
        });
        orderMergePaymentFloorViewModel.c1(new kv1.l<Boolean, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderMergePaymentHolder$wireCallbacks$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.l.a;
            }

            public final void invoke(boolean z) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-419221640")) {
                    iSurgeon5.surgeon$dispatch("-419221640", new Object[]{this, Boolean.valueOf(z)});
                    return;
                }
                TextView textView3 = this.this$0.d;
                if (textView3 == null) {
                    return;
                }
                textView3.setEnabled(!z);
            }
        });
    }
}
