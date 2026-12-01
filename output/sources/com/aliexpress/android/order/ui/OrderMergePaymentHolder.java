package com.aliexpress.android.order.ui;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.button.TouchDelegateCheckBox;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.viewmodel.OrderMergePaymentFloorViewModel;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.nav.Nav;
import com.taobao.ju.track.constants.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/order/ui/OrderMergePaymentHolder;", "Lcom/aliexpress/android/order/ui/OrderBaseFloorHolder;", "Lcom/aliexpress/android/order/viewmodel/OrderMergePaymentFloorViewModel;", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderMergePaymentHolder extends OrderBaseFloorHolder<OrderMergePaymentFloorViewModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final LinearLayout f23691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final TouchDelegateCheckBox f23692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final TextView f23693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final TextView f23694d;

    public OrderMergePaymentHolder(@NotNull View view) {
        super(view);
        this.f23691a = (LinearLayout) view.findViewById(2131361981);
        this.f23692b = (TouchDelegateCheckBox) view.findViewById(2131362011);
        this.f23693c = (TextView) view.findViewById(2131362056);
        this.f23694d = (TextView) view.findViewById(2131361997);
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
    public static void T(final OrderMergePaymentFloorViewModel vm2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-814380185")) {
            iSurgeon.surgeon$dispatch("-814380185", new Object[]{vm2, view});
        } else {
            kotlin.jvm.internal.i.f(vm2, "$vm");
            z70.a.f75272a.a(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderMergePaymentHolder$bindPayButton$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Override // kv1.a
                public /* bridge */ /* synthetic */ kotlin.l invoke() {
                    invoke2();
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-953658883")) {
                        iSurgeon2.surgeon$dispatch("-953658883", new Object[]{this});
                    } else {
                        vm2.U0();
                    }
                }
            });
        }
    }

    public static void U(OrderMergePaymentHolder this$0, OrderMergePaymentFloorViewModel vm2, View view) {
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2036224033")) {
            iSurgeon.surgeon$dispatch("-2036224033", new Object[]{this$0, vm2, view});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        kotlin.jvm.internal.i.f(vm2, "$vm");
        x70.l lVarV0 = vm2.V0();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-318773804")) {
            iSurgeon2.surgeon$dispatch("-318773804", new Object[]{this$0, lVarV0});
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
                ToastUtil.b(this$0.itemView.getContext(), 0, strA);
                Result.m197constructorimpl(kotlin.l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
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
        Context context = orderMergePaymentHolder.itemView.getContext();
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
                Result.m197constructorimpl(kotlin.l.f58020a);
                return;
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
                return;
            }
        }
        if (bVar instanceof OrderMergePaymentFloorViewModel.b.a) {
            try {
                Result.m197constructorimpl(Boolean.valueOf(Nav.d(context).z(((OrderMergePaymentFloorViewModel.b.a) bVar).a())));
                return;
            } catch (Throwable th3) {
                Result.m197constructorimpl(kotlin.g.a(th3));
                return;
            }
        }
        if (bVar instanceof OrderMergePaymentFloorViewModel.b.C0206b) {
            try {
                z70.b bVar2 = z70.b.f75274a;
                JSONObject jSONObjectA = ((OrderMergePaymentFloorViewModel.b.C0206b) bVar).a();
                Result.m197constructorimpl(Boolean.valueOf(bVar2.a(context, "aecmd://trade/order/outstock/popup", jSONObjectA != null ? jSONObjectA.toJSONString() : null)));
            } catch (Throwable th4) {
                Result.m197constructorimpl(kotlin.g.a(th4));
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
        int i12 = 0;
        OrderMergePaymentFloorViewModel orderMergePaymentFloorViewModel = (OrderMergePaymentFloorViewModel) aVar;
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
            LinearLayout linearLayout = this.f23691a;
            if (zO0) {
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                TextView textView = this.f23693c;
                if (textView != null) {
                    String strN0 = orderMergePaymentFloorViewModel.N0();
                    if (strN0 == null) {
                        strN0 = "";
                    }
                    textView.setText(strN0);
                }
                TouchDelegateCheckBox touchDelegateCheckBox = this.f23692b;
                if (touchDelegateCheckBox != null) {
                    touchDelegateCheckBox.setChecked(orderMergePaymentFloorViewModel.W0());
                }
                if (touchDelegateCheckBox != null) {
                    touchDelegateCheckBox.setOnClickListener(new a0(this, orderMergePaymentFloorViewModel, i12));
                }
            } else if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2042430523")) {
            iSurgeon3.surgeon$dispatch("2042430523", new Object[]{this, orderMergePaymentFloorViewModel});
        } else {
            TextView textView2 = this.f23694d;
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

            @Override // kv1.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ kotlin.l mo0invoke(String str, Map<String, ? extends String> map) {
                invoke2(str, (Map<String, String>) map);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String clickName, @NotNull Map<String, String> args) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-745272291")) {
                    iSurgeon5.surgeon$dispatch("-745272291", new Object[]{this, clickName, args});
                    return;
                }
                kotlin.jvm.internal.i.f(clickName, "clickName");
                kotlin.jvm.internal.i.f(args, "args");
                try {
                    String str = args.get(Constants.PARAM_OUTER_SPM_CNT);
                    if (str == null) {
                        str = "a1z65.Page_OrderList." + clickName + ".0";
                    } else {
                        if (str.length() <= 0) {
                            str = null;
                        }
                        if (str == null) {
                            str = "a1z65.Page_OrderList." + clickName + ".0";
                        }
                    }
                    ke.i.E("Page_OrderList", clickName, str, kotlin.collections.i0.s(args));
                    Result.m197constructorimpl(kotlin.l.f58020a);
                } catch (Throwable th2) {
                    Result.m197constructorimpl(kotlin.g.a(th2));
                }
            }
        });
        orderMergePaymentFloorViewModel.b1(new kv1.l<OrderMergePaymentFloorViewModel.b, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderMergePaymentHolder$wireCallbacks$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(OrderMergePaymentFloorViewModel.b bVar) {
                invoke2(bVar);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull OrderMergePaymentFloorViewModel.b result) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "1418546668")) {
                    iSurgeon5.surgeon$dispatch("1418546668", new Object[]{this, result});
                } else {
                    kotlin.jvm.internal.i.f(result, "result");
                    OrderMergePaymentHolder.V(this.this$0, result);
                }
            }
        });
        orderMergePaymentFloorViewModel.c1(new kv1.l<Boolean, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderMergePaymentHolder$wireCallbacks$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return kotlin.l.f58020a;
            }

            public final void invoke(boolean z12) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-419221640")) {
                    iSurgeon5.surgeon$dispatch("-419221640", new Object[]{this, Boolean.valueOf(z12)});
                    return;
                }
                TextView textView3 = this.this$0.f23694d;
                if (textView3 == null) {
                    return;
                }
                textView3.setEnabled(!z12);
            }
        });
    }
}
