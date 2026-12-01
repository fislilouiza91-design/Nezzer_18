package com.aliexpress.android.order.viewmodel;

import aa0.z0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.order.types.OrderMergePaymentButtonModel;
import com.aliexpress.android.order.ui.OrderMergePaymentHolder$wireCallbacks$1;
import com.aliexpress.android.order.ui.OrderMergePaymentHolder$wireCallbacks$2;
import com.aliexpress.android.order.ui.OrderMergePaymentHolder$wireCallbacks$3;
import com.aliexpress.android.order.usecase.OrderCheckBoxContext;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class OrderMergePaymentFloorViewModel extends u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a j = new a();

    @Nullable
    public com.aliexpress.android.order.ui.c0 a;

    @Nullable
    public final String b;

    @Nullable
    public final OrderMergePaymentButtonModel c;

    @NotNull
    public Object d;

    @Nullable
    public OrderListPageViewModel$injectContext$1$1$1 e;

    @Nullable
    public OrderMergePaymentHolder$wireCallbacks$1 f;

    @Nullable
    public OrderMergePaymentHolder$wireCallbacks$2 g;

    @Nullable
    public OrderMergePaymentHolder$wireCallbacks$3 h;
    public volatile boolean i;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b a(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1989268968")) {
                return (b) iSurgeon.surgeon$dispatch("-1989268968", new Object[]{this, jSONObject});
            }
            if (jSONObject == null) {
                return new b.c(null);
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("module");
            JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("field") : null;
            if (kotlin.jvm.internal.i.a(jSONObject2 != null ? jSONObject2.getString("optType") : null, "ERROR")) {
                return new b.c(jSONObject3 != null ? jSONObject3.getString("msg") : null);
            }
            if (!kotlin.jvm.internal.i.a(jSONObject3 != null ? jSONObject3.getString(INoCaptchaComponent.status) : null, "nonOutOfStock")) {
                return new b.C0074b(jSONObject);
            }
            String string = jSONObject3.getString("payUrl");
            return (string == null || string.length() == 0) ? new b.c(null) : new b.a(string);
        }
    }

    public static abstract class b {

        public static final class a extends b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String a;

            public a(@NotNull String str) {
                this.a = str;
            }

            @NotNull
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-741897043") ? (String) iSurgeon.surgeon$dispatch("-741897043", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1448357957")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1448357957", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && kotlin.jvm.internal.i.a(this.a, ((a) obj).a);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-838035086") ? ((Integer) iSurgeon.surgeon$dispatch("-838035086", new Object[]{this})).intValue() : this.a.hashCode();
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-837747502") ? (String) iSurgeon.surgeon$dispatch("-837747502", new Object[]{this}) : z0.b(new StringBuilder("OpenCashier(payUrl="), this.a, ')');
            }
        }

        /* JADX INFO: renamed from: com.aliexpress.android.order.viewmodel.OrderMergePaymentFloorViewModel$b$b, reason: collision with other inner class name */
        public static final class C0074b extends b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final JSONObject a;

            public C0074b(@Nullable JSONObject jSONObject) {
                this.a = jSONObject;
            }

            @Nullable
            public final JSONObject a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1021763630") ? (JSONObject) iSurgeon.surgeon$dispatch("1021763630", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-876352966")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-876352966", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0074b) && kotlin.jvm.internal.i.a(this.a, ((C0074b) obj).a);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "550474225")) {
                    return ((Integer) iSurgeon.surgeon$dispatch("550474225", new Object[]{this})).intValue();
                }
                JSONObject jSONObject = this.a;
                if (jSONObject == null) {
                    return 0;
                }
                return jSONObject.hashCode();
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-285461965") ? (String) iSurgeon.surgeon$dispatch("-285461965", new Object[]{this}) : android.taobao.windvane.webview.c.b(new StringBuilder("OpenOutStockPopup(serverData="), this.a, ')');
            }
        }

        public static final class c extends b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final String a;

            public c(@Nullable String str) {
                this.a = str;
            }

            @Nullable
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1358204744") ? (String) iSurgeon.surgeon$dispatch("1358204744", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1731358454")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1731358454", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && kotlin.jvm.internal.i.a(this.a, ((c) obj).a);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1289692991")) {
                    return ((Integer) iSurgeon.surgeon$dispatch("-1289692991", new Object[]{this})).intValue();
                }
                String str = this.a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1020828317") ? (String) iSurgeon.surgeon$dispatch("-1020828317", new Object[]{this}) : z0.b(new StringBuilder("ShowToast(message="), this.a, ')');
            }
        }
    }

    public OrderMergePaymentFloorViewModel(@NotNull IGalaxyComponent iGalaxyComponent) {
        Object obj;
        super(iGalaxyComponent, "native", "app_oml_bottom_action_std", InitSecurityBridge.BLANK_STRING);
        this.d = EmptyList.INSTANCE;
        JSONObject fields = iGalaxyComponent.getFields();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1006960949")) {
            iSurgeon.surgeon$dispatch("-1006960949", new Object[]{this, fields});
            return;
        }
        OrderMergePaymentButtonModel orderMergePaymentButtonModel = null;
        if (fields == null) {
            this.b = null;
            this.c = null;
            return;
        }
        this.b = fields.getString("allText");
        JSONArray jSONArray = fields.getJSONArray("buttons");
        if (jSONArray != null) {
            try {
                List array = JSON.parseArray(jSONArray.toJSONString(), OrderMergePaymentButtonModel.class);
                obj = Result.constructor-impl(array != null ? (OrderMergePaymentButtonModel) kotlin.collections.y.J(0, array) : null);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                HashMap mapC = com.alibaba.sky.auth.user.pojo.a.c("OrderMergePaymentVM", i.a.a(th2, new StringBuilder("parsePayButton failed: ")), new Object[0]);
                mapC.put("print", th2.toString());
                mapC.put("tag", "MergePayment_parsePayButton");
                ke.i.u("OrderJSONParseError", mapC);
            }
            orderMergePaymentButtonModel = (OrderMergePaymentButtonModel) (Result.isFailure-impl(obj) ? null : obj);
        }
        this.c = orderMergePaymentButtonModel;
    }

    @Nullable
    public final String N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2122076720") ? (String) iSurgeon.surgeon$dispatch("2122076720", new Object[]{this}) : this.b;
    }

    public final boolean O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1914233996")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1914233996", new Object[]{this})).booleanValue();
        }
        String str = this.b;
        return !(str == null || kotlin.text.w.E(str));
    }

    @Nullable
    public final kv1.l<b, kotlin.l> P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "624737212") ? (kv1.l) iSurgeon.surgeon$dispatch("624737212", new Object[]{this}) : this.g;
    }

    @Nullable
    public final kv1.l<Boolean, kotlin.l> S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1230178481") ? (kv1.l) iSurgeon.surgeon$dispatch("1230178481", new Object[]{this}) : this.h;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<java.lang.String>] */
    @NotNull
    public final List<String> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1553060448") ? (List) iSurgeon.surgeon$dispatch("1553060448", new Object[]{this}) : this.d;
    }

    public final void U0() {
        OrderMergePaymentButtonModel.UtParams utParams;
        OrderMergePaymentHolder$wireCallbacks$1 orderMergePaymentHolder$wireCallbacks$1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "45341650")) {
            iSurgeon.surgeon$dispatch("45341650", new Object[]{this});
            return;
        }
        if (this.i) {
            return;
        }
        this.i = true;
        OrderMergePaymentHolder$wireCallbacks$3 orderMergePaymentHolder$wireCallbacks$3 = this.h;
        if (orderMergePaymentHolder$wireCallbacks$3 != null) {
            orderMergePaymentHolder$wireCallbacks$3.invoke(Boolean.TRUE);
        }
        OrderMergePaymentButtonModel orderMergePaymentButtonModel = this.c;
        if (orderMergePaymentButtonModel != null && (utParams = orderMergePaymentButtonModel.getUtParams()) != null && (orderMergePaymentHolder$wireCallbacks$1 = this.f) != null) {
            orderMergePaymentHolder$wireCallbacks$1.invoke(utParams.getClickName(), utParams.getArgs());
        }
        OrderListPageViewModel$injectContext$1$1$1 orderListPageViewModel$injectContext$1$1$1 = this.e;
        if (orderListPageViewModel$injectContext$1$1$1 != null) {
            orderListPageViewModel$injectContext$1$1$1.invoke(new x70.h("MERGE_PAY", kotlin.collections.y.N((Iterable) this.d, ",", (String) null, (String) null, (kv1.l) null, 62)), new kv1.l<x70.i<? extends JSONObject>, kotlin.l>() { // from class: com.aliexpress.android.order.viewmodel.OrderMergePaymentFloorViewModel$handleMergePayClick$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((x70.i<? extends JSONObject>) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull x70.i<? extends JSONObject> iVar) {
                    OrderMergePaymentFloorViewModel.b cVar;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1327325248")) {
                        iSurgeon2.surgeon$dispatch("-1327325248", new Object[]{this, iVar});
                        return;
                    }
                    kotlin.jvm.internal.i.f(iVar, "result");
                    try {
                        if (iVar instanceof x70.i.b) {
                            cVar = this.this$0.Z0((JSONObject) ((x70.i.b) iVar).a());
                        } else {
                            if (!(iVar instanceof x70.i.a)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            cVar = new OrderMergePaymentFloorViewModel.b.c(null);
                        }
                        kv1.l<OrderMergePaymentFloorViewModel.b, kotlin.l> lVarP0 = this.this$0.P0();
                        if (lVarP0 != null) {
                            lVarP0.invoke(cVar);
                        }
                        this.this$0.i = false;
                        kv1.l<Boolean, kotlin.l> lVarS0 = this.this$0.S0();
                        if (lVarS0 != null) {
                            lVarS0.invoke(Boolean.FALSE);
                        }
                    } catch (Throwable th) {
                        this.this$0.i = false;
                        kv1.l<Boolean, kotlin.l> lVarS1 = this.this$0.S0();
                        if (lVarS1 != null) {
                            lVarS1.invoke(Boolean.FALSE);
                        }
                        throw th;
                    }
                }
            });
            return;
        }
        this.i = false;
        OrderMergePaymentHolder$wireCallbacks$3 orderMergePaymentHolder$wireCallbacks$4 = this.h;
        if (orderMergePaymentHolder$wireCallbacks$4 != null) {
            orderMergePaymentHolder$wireCallbacks$4.invoke(Boolean.FALSE);
        }
    }

    @NotNull
    public final x70.l V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-81207483")) {
            return (x70.l) iSurgeon.surgeon$dispatch("-81207483", new Object[]{this});
        }
        com.aliexpress.android.order.ui.c0 c0Var = this.a;
        if (c0Var == null) {
            return x70.l.d.a;
        }
        x70.l lVarG = c0Var.c().g();
        c0Var.b().d(x70.e.a.a);
        return lVarG;
    }

    public final boolean W0() {
        OrderCheckBoxContext orderCheckBoxContextC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-758419628")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-758419628", new Object[]{this})).booleanValue();
        }
        com.aliexpress.android.order.ui.c0 c0Var = this.a;
        if (c0Var == null || (orderCheckBoxContextC = c0Var.c()) == null) {
            return false;
        }
        return orderCheckBoxContextC.e();
    }

    public final boolean X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2138277873") ? ((Boolean) iSurgeon.surgeon$dispatch("-2138277873", new Object[]{this})).booleanValue() : this.i;
    }

    @NotNull
    public final String Y0(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-476891144")) {
            return (String) iSurgeon.surgeon$dispatch("-476891144", new Object[]{this, Integer.valueOf(i)});
        }
        OrderMergePaymentButtonModel orderMergePaymentButtonModel = this.c;
        String text = orderMergePaymentButtonModel != null ? orderMergePaymentButtonModel.getText() : null;
        if (text == null) {
            text = InitSecurityBridge.BLANK_STRING;
        }
        return kotlin.text.t.p(text, "{0}", String.valueOf(i));
    }

    @NotNull
    public final b Z0(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-46472864") ? (b) iSurgeon.surgeon$dispatch("-46472864", new Object[]{this, jSONObject}) : j.a(jSONObject);
    }

    public final void a1(@NotNull com.aliexpress.android.order.ui.c0 c0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-880223254")) {
            iSurgeon.surgeon$dispatch("-880223254", new Object[]{this, c0Var});
        } else {
            kotlin.jvm.internal.i.f(c0Var, "ctx");
            this.a = c0Var;
        }
    }

    public final void b1(@Nullable OrderMergePaymentHolder$wireCallbacks$2 orderMergePaymentHolder$wireCallbacks$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1896762330")) {
            iSurgeon.surgeon$dispatch("1896762330", new Object[]{this, orderMergePaymentHolder$wireCallbacks$2});
        } else {
            this.g = orderMergePaymentHolder$wireCallbacks$2;
        }
    }

    public final void c1(@Nullable OrderMergePaymentHolder$wireCallbacks$3 orderMergePaymentHolder$wireCallbacks$3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1593657117")) {
            iSurgeon.surgeon$dispatch("1593657117", new Object[]{this, orderMergePaymentHolder$wireCallbacks$3});
        } else {
            this.h = orderMergePaymentHolder$wireCallbacks$3;
        }
    }

    public final void d1(@Nullable OrderListPageViewModel$injectContext$1$1$1 orderListPageViewModel$injectContext$1$1$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "460455181")) {
            iSurgeon.surgeon$dispatch("460455181", new Object[]{this, orderListPageViewModel$injectContext$1$1$1});
        } else {
            this.e = orderListPageViewModel$injectContext$1$1$1;
        }
    }

    public final void e1(@NotNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1606293652")) {
            iSurgeon.surgeon$dispatch("-1606293652", new Object[]{this, arrayList});
        } else {
            this.d = arrayList;
        }
    }

    public final void f1(@Nullable OrderMergePaymentHolder$wireCallbacks$1 orderMergePaymentHolder$wireCallbacks$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "752645416")) {
            iSurgeon.surgeon$dispatch("752645416", new Object[]{this, orderMergePaymentHolder$wireCallbacks$1});
        } else {
            this.f = orderMergePaymentHolder$wireCallbacks$1;
        }
    }
}
