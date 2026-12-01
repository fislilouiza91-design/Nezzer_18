package com.aliexpress.android.placeorder.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.extra.uc.m;
import android.widget.Toast;
import androidx.credentials.d1;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import androidx.lifecycle.i0;
import androidx.lifecycle.v0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.vm.o;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.AsyncRefreshParams;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.types.RenderError;
import com.aliexpress.android.placeorder.types.RenderParams;
import com.aliexpress.android.placeorder.types.SubmitOrderResult;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.android.placeorder.types.popup.GlobalPopupData;
import com.aliexpress.android.placeorder.usecase.SubmitOrderUseCase;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.global.payment.front.AEFrontPaymentEngine;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.taobao.tao.log.TLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.text.w;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PlaceOrderViewModel extends v0 implements o, f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a P = new a();

    @NotNull
    public final SubmitFlowDelegate A;

    @NotNull
    public final d B;

    @NotNull
    public final e0<List<IAncItemModel>> C;

    @NotNull
    public final e0<List<IAncItemModel>> D;

    @NotNull
    public final e0<List<IAncItemModel>> E;

    @NotNull
    public final e0<com.alibaba.arch.h> F;

    @NotNull
    public final e0<com.alibaba.arch.h> G;

    @NotNull
    public final e0<Boolean> H;

    @NotNull
    public final e0<Boolean> I;

    @NotNull
    public final e0<List<List<IAncItemModel>>> J;

    @NotNull
    public final e0<JSONObject> K;

    @Nullable
    public String L;
    public boolean M;

    @NotNull
    public final Handler N;

    @NotNull
    public final i0 O;

    @NotNull
    public final com.aliexpress.android.placeorder.usecase.d a;

    @NotNull
    public final com.aliexpress.android.placeorder.usecase.c b;

    @NotNull
    public final com.aliexpress.android.placeorder.usecase.a c;

    @NotNull
    public final d80.h d;

    @NotNull
    public final d80.g e;

    @Nullable
    public final com.aliexpress.android.placeorder.usecase.b f;

    @NotNull
    public final String g;

    @Nullable
    public com.aliexpress.android.placeorder.usecase.f h;
    public boolean i;

    @NotNull
    public final com.aliexpress.android.galaxy.datamodel.imp.a j;

    @NotNull
    public final j k;

    @Nullable
    public RenderParams l;

    @NotNull
    public Map<String, ? extends Object> m;

    @Nullable
    public com.aliexpress.android.placeorder.ui.g n;

    @NotNull
    public final String o;

    @NotNull
    public final e0<d80.e> p;

    @NotNull
    public final e0<List<AHETemplateItem>> q;

    @NotNull
    public final e0<IAncItemModel> r;

    @NotNull
    public final e0<DialogData> s;

    @NotNull
    public final e0<b> t;

    @NotNull
    public final e0<d80.b> u;

    @NotNull
    public final e0<d80.k> v;

    @NotNull
    public final e0<GlobalPopupData> w;

    @NotNull
    public final e0<DialogData> x;

    @NotNull
    public final e0<PageConfig> y;

    @NotNull
    public final e0<OrderTotalData.PriceReminder> z;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final b a(@NotNull e80.c cVar, @NotNull Map<String, ? extends Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "908580241")) {
                return (b) iSurgeon.surgeon$dispatch("908580241", new Object[]{this, cVar, map});
            }
            kotlin.jvm.internal.i.f(cVar, "event");
            kotlin.jvm.internal.i.f(map, "currentPageParams");
            if (!(cVar instanceof e80.c.b)) {
                return null;
            }
            e80.c.b bVar = (e80.c.b) cVar;
            return new b(bVar.a(), bVar.b(), map);
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        @NotNull
        public final Map<String, Object> c;

        public b(@NotNull String str, @NotNull String str2, @NotNull Map map) {
            kotlin.jvm.internal.i.f(str, "asyncCacheId");
            kotlin.jvm.internal.i.f(str2, "methodCode");
            kotlin.jvm.internal.i.f(map, "queryParams");
            this.a = str;
            this.b = str2;
            this.c = map;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1130497637") ? (String) iSurgeon.surgeon$dispatch("1130497637", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1962276941") ? (String) iSurgeon.surgeon$dispatch("1962276941", new Object[]{this}) : "fillCardPage";
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1802203250") ? (String) iSurgeon.surgeon$dispatch("1802203250", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-686003655")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-686003655", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof b) {
                    b bVar = (b) obj;
                    if (kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b) && kotlin.jvm.internal.i.a(this.c, bVar.c)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-649203728") ? ((Integer) iSurgeon.surgeon$dispatch("-649203728", new Object[]{this})).intValue() : this.c.hashCode() + d1.a(((this.a.hashCode() * 31) - 1043697566) * 31, 31, this.b);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1320399380")) {
                return (String) iSurgeon.surgeon$dispatch("1320399380", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("FillCardNavParams(asyncCacheId=");
            sb.append(this.a);
            sb.append(", checkoutMode=fillCardPage, methodCode=");
            sb.append(this.b);
            sb.append(", queryParams=");
            return m.b(sb, this.c, ')');
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$renderDelegate$1] */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$submitFlowDelegate$4] */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$submitFlowDelegate$5] */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$submitFlowDelegate$6] */
    /* JADX WARN: Type inference failed for: r12v1, types: [com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$fastPayFlowDelegate$4] */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$submitFlowDelegate$7] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$submitFlowDelegate$1] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$submitFlowDelegate$2] */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$fastPayFlowDelegate$1] */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$submitFlowDelegate$3] */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$fastPayFlowDelegate$2] */
    public PlaceOrderViewModel(@NotNull com.aliexpress.android.placeorder.usecase.d dVar, @NotNull com.aliexpress.android.placeorder.usecase.c cVar, @NotNull com.aliexpress.android.placeorder.usecase.a aVar, @NotNull SubmitOrderUseCase submitOrderUseCase, @NotNull d80.h hVar, @NotNull d80.g gVar, @NotNull Context context, @Nullable com.aliexpress.android.placeorder.usecase.b bVar, boolean z) {
        kotlin.jvm.internal.i.f(dVar, "parseIntentUseCase");
        kotlin.jvm.internal.i.f(cVar, "loadPageUseCase");
        kotlin.jvm.internal.i.f(aVar, "asyncRefreshUseCase");
        this.a = dVar;
        this.b = cVar;
        this.c = aVar;
        this.d = hVar;
        this.e = gVar;
        this.f = bVar;
        this.g = d80.f.a.a();
        com.aliexpress.android.galaxy.datamodel.imp.a aVar2 = new com.aliexpress.android.galaxy.datamodel.imp.a();
        if (z && b80.b.a.a()) {
            aVar2.C(true);
        }
        this.j = aVar2;
        j jVar = new j(aVar2, new com.aliexpress.component.ahe.ext.a(new com.aliexpress.component.ahe.ext.b.a("placeorder").b().c(true).e().d().a()), new kv1.a<g>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$renderDelegate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final g m944invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1065779128") ? (g) iSurgeon.surgeon$dispatch("-1065779128", new Object[]{this}) : this.this$0.n;
            }
        });
        this.k = jVar;
        this.m = kotlin.collections.i0.e();
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.i.e(string, "randomUUID().toString()");
        this.o = string;
        this.p = new e0<>(d80.e.c.a);
        this.q = new e0<>();
        this.r = new e0<>();
        this.s = new e0<>();
        this.t = new e0<>((Object) null);
        e0<d80.b> e0Var = new e0<>((Object) null);
        this.u = e0Var;
        e0<d80.k> e0Var2 = new e0<>((Object) null);
        this.v = e0Var2;
        this.w = new e0<>();
        this.x = new e0<>();
        this.y = new e0<>();
        this.z = new e0<>();
        this.A = new SubmitFlowDelegate(submitOrderUseCase, hVar, gVar, aVar2, this, new l<d80.e, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$submitFlowDelegate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((d80.e) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull d80.e eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1338541884")) {
                    iSurgeon.surgeon$dispatch("-1338541884", new Object[]{this, eVar});
                } else {
                    kotlin.jvm.internal.i.f(eVar, "state");
                    this.this$0.H0().j(eVar);
                }
            }
        }, new kv1.a<g>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$submitFlowDelegate$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final g m945invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "200963545") ? (g) iSurgeon.surgeon$dispatch("200963545", new Object[]{this}) : this.this$0.n;
            }
        }, new l<SubmitOrderResult.RenderData, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$submitFlowDelegate$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SubmitOrderResult.RenderData) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull SubmitOrderResult.RenderData renderData) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1563043273")) {
                    iSurgeon.surgeon$dispatch("-1563043273", new Object[]{this, renderData});
                } else {
                    kotlin.jvm.internal.i.f(renderData, "result");
                    this.this$0.I1(renderData.getRenderJson());
                }
            }
        }, bVar, new l<DialogData, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$submitFlowDelegate$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((DialogData) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull DialogData dialogData) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-447060139")) {
                    iSurgeon.surgeon$dispatch("-447060139", new Object[]{this, dialogData});
                } else {
                    kotlin.jvm.internal.i.f(dialogData, "dialogData");
                    this.this$0.h1().j(dialogData);
                }
            }
        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$submitFlowDelegate$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m946invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m946invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1207790906")) {
                    iSurgeon.surgeon$dispatch("-1207790906", new Object[]{this});
                } else {
                    PlaceOrderViewModel placeOrderViewModel = this.this$0;
                    placeOrderViewModel.D1(placeOrderViewModel.m);
                }
            }
        }, new l<Map<String, ? extends String>, Map<String, ? extends String>>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$submitFlowDelegate$6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @NotNull
            public final Map<String, String> invoke(@Nullable Map<String, String> map) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-630032651") ? (Map) iSurgeon.surgeon$dispatch("-630032651", new Object[]{this, map}) : this.this$0.E1(map);
            }
        }, new p<String, Map<String, ? extends String>, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$submitFlowDelegate$7
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, (Map<String, String>) obj2);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str, @NotNull Map<String, String> map) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-159807625")) {
                    iSurgeon.surgeon$dispatch("-159807625", new Object[]{this, str, map});
                    return;
                }
                kotlin.jvm.internal.i.f(str, "action");
                kotlin.jvm.internal.i.f(map, "params");
                PlaceOrderViewModel.a1(this.this$0, str, map);
            }
        });
        this.B = new d(hVar, new kv1.a<String>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$fastPayFlowDelegate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final String invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1110807210") ? (String) iSurgeon.surgeon$dispatch("-1110807210", new Object[]{this}) : this.this$0.f1();
            }
        }, new kv1.a<g>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$fastPayFlowDelegate$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final g m937invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "923573913") ? (g) iSurgeon.surgeon$dispatch("923573913", new Object[]{this}) : this.this$0.n;
            }
        }, e0Var, e0Var2, PlaceOrderViewModel$fastPayFlowDelegate$3.INSTANCE, new l<d80.e, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$fastPayFlowDelegate$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((d80.e) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull d80.e eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-413184441")) {
                    iSurgeon.surgeon$dispatch("-413184441", new Object[]{this, eVar});
                } else {
                    kotlin.jvm.internal.i.f(eVar, "state");
                    this.this$0.H0().j(eVar);
                }
            }
        });
        this.C = new e0<>();
        this.D = new e0<>();
        this.E = new e0<>();
        this.F = new e0<>();
        this.G = new e0<>();
        Boolean bool = Boolean.FALSE;
        this.H = new e0<>(bool);
        this.I = new e0<>(bool);
        new e0();
        this.J = new e0<>();
        this.K = new e0<>();
        jVar.f();
        gVar.g(new com.alibaba.global.payment.ui.widgets.f(this));
        this.N = new Handler(Looper.getMainLooper());
        this.O = new i0(this, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v42, types: [com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$handleAsyncRefreshStream$1] */
    /* JADX WARN: Type inference failed for: r2v13, types: [com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$handleAsyncRefreshStream$2] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$handleAsyncRefreshStream$3] */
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
    public static void N0(final PlaceOrderViewModel placeOrderViewModel, e80.c cVar) {
        boolean zBooleanValue;
        AsyncRefreshParams asyncRefreshParams;
        PageConfig pageConfigC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1189871557")) {
            iSurgeon.surgeon$dispatch("1189871557", new Object[]{placeOrderViewModel, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(placeOrderViewModel, "this$0");
        kotlin.jvm.internal.i.f(cVar, "event");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "932955140")) {
            iSurgeon2.surgeon$dispatch("932955140", new Object[]{placeOrderViewModel, cVar});
            return;
        }
        boolean z = cVar instanceof e80.c.g;
        d80.g gVar = placeOrderViewModel.e;
        if (z) {
            gVar.a(e80.a.h.a);
            if (placeOrderViewModel.M) {
                placeOrderViewModel.M = false;
                placeOrderViewModel.N.removeCallbacks(placeOrderViewModel.O);
                TLog.logd("placeOrder", "PlaceOrderViewModel", "FP9: PaymentReady received, auto trigger CheckoutTrigger");
                gVar.a(e80.a.e.a);
                return;
            }
            return;
        }
        boolean z2 = cVar instanceof e80.c.i;
        d80.h hVar = placeOrderViewModel.d;
        com.aliexpress.android.galaxy.datamodel.imp.a aVar = placeOrderViewModel.j;
        if (z2) {
            if (placeOrderViewModel.C1()) {
                boolean zE = hVar.E();
                SubmitFlowDelegate submitFlowDelegate = placeOrderViewModel.A;
                if (!zE) {
                    Object objA = ((e80.c.i) cVar).a();
                    IGalaxyComponent iGalaxyComponent = objA instanceof IGalaxyComponent ? (IGalaxyComponent) objA : null;
                    if (iGalaxyComponent == null) {
                        return;
                    }
                    submitFlowDelegate.l(iGalaxyComponent);
                    return;
                }
                Object objA2 = ((e80.c.i) cVar).a();
                IGalaxyComponent iGalaxyComponent2 = objA2 instanceof IGalaxyComponent ? (IGalaxyComponent) objA2 : null;
                String strA = iGalaxyComponent2 != null ? aVar.k().a(aVar, iGalaxyComponent2) : null;
                if (strA == null) {
                    strA = InitSecurityBridge.BLANK_STRING;
                }
                com.aliexpress.android.placeorder.ui.floors.payment.b bVarB1 = placeOrderViewModel.b1();
                submitFlowDelegate.k(strA, bVarB1 != null ? bVarB1.b1() : null);
                return;
            }
            return;
        }
        boolean z3 = cVar instanceof e80.c.a;
        e0<d80.e> e0Var = placeOrderViewModel.p;
        if (!z3) {
            if (cVar instanceof e80.c.k) {
                Object objA3 = ((e80.c.k) cVar).a();
                IAncItemModel iAncItemModel = objA3 instanceof IAncItemModel ? (IAncItemModel) objA3 : null;
                if (iAncItemModel != null) {
                    placeOrderViewModel.r.j(iAncItemModel);
                    return;
                }
                return;
            }
            if (cVar instanceof e80.c.C0107c) {
                e0Var.m(d80.e.c.a);
                return;
            }
            if (cVar instanceof e80.c.d) {
                e0Var.m(d80.e.b.a);
                return;
            }
            if (cVar instanceof e80.c.h) {
                gVar.a(new e80.a.i(((e80.c.h) cVar).a()));
                return;
            }
            if (cVar instanceof e80.c.b) {
                b bVarA = P.a(cVar, placeOrderViewModel.m);
                if (bVarA != null) {
                    placeOrderViewModel.t.j(bVarA);
                    return;
                }
                return;
            }
            boolean z4 = cVar instanceof e80.c.e;
            d dVar = placeOrderViewModel.B;
            if (z4) {
                e80.c.e eVar = (e80.c.e) cVar;
                dVar.c(eVar.a(), eVar.b(), eVar.c());
                return;
            } else if (cVar instanceof e80.c.f) {
                dVar.f(((e80.c.f) cVar).a());
                return;
            } else {
                if (cVar instanceof e80.c.j) {
                    placeOrderViewModel.z.j(((e80.c.j) cVar).a());
                    return;
                }
                return;
            }
        }
        f90.a aVarA = ((e80.c.a) cVar).a();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1041630052")) {
            iSurgeon3.surgeon$dispatch("-1041630052", new Object[]{placeOrderViewModel, aVarA});
            return;
        }
        if (placeOrderViewModel.C1()) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1117427944")) {
                zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("-1117427944", new Object[]{placeOrderViewModel})).booleanValue();
            } else {
                zBooleanValue = aVar.getComponents() != null;
            }
            if (zBooleanValue) {
                hVar.M(true);
                e0Var.m(d80.e.c.a);
                final IGalaxyComponent iGalaxyComponentA = aVarA.a();
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-276389413")) {
                    asyncRefreshParams = (AsyncRefreshParams) iSurgeon5.surgeon$dispatch("-276389413", new Object[]{placeOrderViewModel, iGalaxyComponentA});
                } else {
                    String strA2 = aVar.k().a(aVar, iGalaxyComponentA);
                    kotlin.jvm.internal.i.e(strA2, "galaxyContext.engine.asy…laxyContext, triggerData)");
                    JSONObject fields = iGalaxyComponentA.getFields();
                    String string = fields != null ? fields.getString("methodCode") : null;
                    String strJ = hVar.j();
                    boolean zE2 = hVar.E();
                    String str = zE2 ? "{\"checkoutMode\":\"fillCardPage\"}" : null;
                    String str2 = zE2 ? strJ : null;
                    com.aliexpress.android.placeorder.ui.g gVar2 = placeOrderViewModel.n;
                    asyncRefreshParams = new AsyncRefreshParams(strA2, str2, strJ, string, (gVar2 == null || (pageConfigC = gVar2.c()) == null) ? null : pageConfigC.getAdditionalParams(), str, null, placeOrderViewModel.g, 64, null);
                }
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-391944350")) {
                    iSurgeon6.surgeon$dispatch("-391944350", new Object[]{placeOrderViewModel});
                } else {
                    com.aliexpress.android.placeorder.ui.g gVar3 = placeOrderViewModel.n;
                    ke.f fVarE = gVar3 != null ? gVar3.e() : null;
                    if (!(fVarE != null)) {
                        fVarE = null;
                    }
                    if (fVarE != null) {
                        try {
                            ke.i.H(fVarE.getPage(), "asyncRequest", "PlaceOrder", placeOrderViewModel.E1(null));
                            Result.constructor-impl(kotlin.l.a);
                        } catch (Throwable th) {
                            Result.constructor-impl(kotlin.g.a(th));
                        }
                    }
                }
                boolean zC = hVar.c();
                com.aliexpress.android.placeorder.usecase.a aVar2 = placeOrderViewModel.c;
                if (zC) {
                    ISurgeon iSurgeon7 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon7, "2134033861")) {
                        iSurgeon7.surgeon$dispatch("2134033861", new Object[]{placeOrderViewModel, asyncRefreshParams, iGalaxyComponentA});
                        return;
                    } else {
                        aVar2.b(asyncRefreshParams, new p<Integer, com.aliexpress.android.placeorder.repo.j<JSONObject>, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$handleAsyncRefreshStream$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke(((Number) obj).intValue(), (com.aliexpress.android.placeorder.repo.j<JSONObject>) obj2);
                                return kotlin.l.a;
                            }

                            public final void invoke(int i, @NotNull com.aliexpress.android.placeorder.repo.j<JSONObject> jVar) {
                                ISurgeon iSurgeon8 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon8, "-641889814")) {
                                    iSurgeon8.surgeon$dispatch("-641889814", new Object[]{this, Integer.valueOf(i), jVar});
                                    return;
                                }
                                kotlin.jvm.internal.i.f(jVar, "netResponse");
                                PlaceOrderViewModel.X0(this.this$0, "asyncTraceId", jVar.b());
                                JSONObject jSONObjectA = jVar.a();
                                JSONObject jSONObject = jSONObjectA.getJSONObject("global");
                                String string2 = jSONObject != null ? jSONObject.getString("streamSequence") : null;
                                Boolean boolValueOf = jSONObject != null ? Boolean.valueOf(jSONObject.getBooleanValue("asyncMtopStream")) : null;
                                if (string2 == null || kotlin.jvm.internal.i.a(boolValueOf, Boolean.FALSE)) {
                                    this.this$0.u1().M(false);
                                }
                                PlaceOrderViewModel.Z0(this.this$0);
                                PlaceOrderViewModel.V0(this.this$0, jSONObjectA);
                            }
                        }, new l<Throwable, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$handleAsyncRefreshStream$2
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Throwable) obj);
                                return kotlin.l.a;
                            }

                            public final void invoke(@NotNull Throwable th2) {
                                ISurgeon iSurgeon8 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon8, "-514613560")) {
                                    iSurgeon8.surgeon$dispatch("-514613560", new Object[]{this, th2});
                                    return;
                                }
                                kotlin.jvm.internal.i.f(th2, "error");
                                this.this$0.u1().M(false);
                                if (this.this$0.u1().k()) {
                                    this.this$0.R1(th2);
                                } else {
                                    PlaceOrderViewModel.Y0(this.this$0, th2);
                                }
                                PlaceOrderViewModel.U0(this.this$0, iGalaxyComponentA, th2);
                            }
                        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$handleAsyncRefreshStream$3
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m939invoke();
                                return kotlin.l.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m939invoke() {
                                ISurgeon iSurgeon8 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon8, "-1637122900")) {
                                    iSurgeon8.surgeon$dispatch("-1637122900", new Object[]{this});
                                } else {
                                    this.this$0.u1().M(false);
                                }
                            }
                        });
                        return;
                    }
                }
                ISurgeon iSurgeon8 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon8, "1431539372")) {
                    iSurgeon8.surgeon$dispatch("1431539372", new Object[]{placeOrderViewModel, asyncRefreshParams, iGalaxyComponentA});
                } else {
                    aVar2.a(asyncRefreshParams, new l<Result<? extends com.aliexpress.android.placeorder.repo.j<JSONObject>>, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$handleAsyncRefreshNormal$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m938invoke(((Result) obj).unbox-impl());
                            return kotlin.l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m938invoke(@NotNull Object obj) {
                            ISurgeon iSurgeon9 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon9, "-1665964029")) {
                                iSurgeon9.surgeon$dispatch("-1665964029", new Object[]{this, obj});
                                return;
                            }
                            this.this$0.u1().M(false);
                            PlaceOrderViewModel placeOrderViewModel2 = this.this$0;
                            if (Result.isSuccess-impl(obj)) {
                                com.aliexpress.android.placeorder.repo.j jVar = (com.aliexpress.android.placeorder.repo.j) obj;
                                PlaceOrderViewModel.X0(placeOrderViewModel2, "asyncTraceId", jVar.b());
                                PlaceOrderViewModel.Z0(placeOrderViewModel2);
                                PlaceOrderViewModel.V0(placeOrderViewModel2, (JSONObject) jVar.a());
                            }
                            PlaceOrderViewModel placeOrderViewModel3 = this.this$0;
                            IGalaxyComponent iGalaxyComponent3 = iGalaxyComponentA;
                            Throwable th2 = Result.exceptionOrNull-impl(obj);
                            if (th2 != null) {
                                if (placeOrderViewModel3.u1().k()) {
                                    placeOrderViewModel3.R1(th2);
                                } else {
                                    PlaceOrderViewModel.Y0(placeOrderViewModel3, th2);
                                }
                                PlaceOrderViewModel.U0(placeOrderViewModel3, iGalaxyComponent3, th2);
                            }
                        }
                    });
                }
            }
        }
    }

    public static void O0(PlaceOrderViewModel placeOrderViewModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-935278356")) {
            iSurgeon.surgeon$dispatch("-935278356", new Object[]{placeOrderViewModel});
            return;
        }
        kotlin.jvm.internal.i.f(placeOrderViewModel, "this$0");
        if (placeOrderViewModel.M) {
            placeOrderViewModel.M = false;
            TLog.logw("placeOrder", "PlaceOrderViewModel", "FP9: PaymentReady timeout, skip auto submit");
            placeOrderViewModel.p.m(d80.e.b.a);
        }
    }

    public static final void P0(PlaceOrderViewModel placeOrderViewModel, JSONObject jSONObject) {
        JSONObject jSONObject2;
        com.aliexpress.android.placeorder.usecase.f fVar;
        placeOrderViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635599067")) {
            iSurgeon.surgeon$dispatch("1635599067", new Object[]{placeOrderViewModel, jSONObject});
            return;
        }
        try {
            JSONObject jSONObject3 = jSONObject.getJSONObject("global");
            if (jSONObject3 != null && (jSONObject2 = jSONObject3.getJSONObject("trackInfo")) != null) {
                JSONObject jSONObject4 = jSONObject2.getJSONObject("available_items_info");
                if ((jSONObject4 != null ? jSONObject4.size() : 0) == 0 && (fVar = placeOrderViewModel.h) != null) {
                    fVar.b();
                }
                Result.constructor-impl(kotlin.l.a);
            }
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static final void S0(PlaceOrderViewModel placeOrderViewModel, JSONObject jSONObject) {
        placeOrderViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2130035581")) {
            iSurgeon.surgeon$dispatch("-2130035581", new Object[]{placeOrderViewModel, jSONObject});
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("page");
        if (jSONObject2 == null) {
            return;
        }
        boolean booleanValue = jSONObject2.getBooleanValue("asyncMtopStream");
        d80.h hVar = placeOrderViewModel.d;
        hVar.L(booleanValue);
        hVar.K(placeOrderViewModel.o);
    }

    public static final void T0(PlaceOrderViewModel placeOrderViewModel, Throwable th) {
        placeOrderViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-317681185")) {
            iSurgeon.surgeon$dispatch("-317681185", new Object[]{placeOrderViewModel, th});
            return;
        }
        d80.h hVar = placeOrderViewModel.d;
        if (hVar.k()) {
            placeOrderViewModel.R1(th);
            return;
        }
        if ((th instanceof RenderError.NetworkError) && ((RenderError.NetworkError) th).getDialogData() != null) {
            com.aliexpress.android.placeorder.usecase.f fVar = placeOrderViewModel.h;
            if (fVar != null) {
                fVar.e(placeOrderViewModel.F1(th));
            }
            placeOrderViewModel.A1(th);
            return;
        }
        String strF1 = placeOrderViewModel.F1(th);
        b80.e eVar = b80.e.a;
        if (!eVar.e() && !eVar.g(strF1)) {
            placeOrderViewModel.Q1(th);
            com.aliexpress.android.placeorder.usecase.f fVar2 = placeOrderViewModel.h;
            if (fVar2 != null) {
                fVar2.e(strF1);
            }
            placeOrderViewModel.A1(th);
            return;
        }
        RenderParams renderParams = placeOrderViewModel.l;
        RenderParams renderParamsCopy = renderParams != null ? renderParams.copy((32751 & 1) != 0 ? renderParams.shippingAddressId : null, (32751 & 2) != 0 ? renderParams.orderFrom : null, (32751 & 4) != 0 ? renderParams.items : null, (32751 & 8) != 0 ? renderParams.semiDisplay : false, (32751 & 16) != 0 ? renderParams.requestWithStream : false, (32751 & 32) != 0 ? renderParams.shippingMethodType : null, (32751 & 64) != 0 ? renderParams.pageId : null, (32751 & 128) != 0 ? renderParams.stepMode : null, (32751 & 256) != 0 ? renderParams.bundleId : null, (32751 & 512) != 0 ? renderParams.bundleItemsJsonStr : null, (32751 & 1024) != 0 ? renderParams.needSemiDisplay : false, (32751 & 2048) != 0 ? renderParams.enablePreloadFromCart : false, (32751 & 4096) != 0 ? renderParams.enablePreloadFromDetail : false, (32751 & 8192) != 0 ? renderParams.enablePreloadSemi : false, (32751 & 16384) != 0 ? renderParams.ext : null) : null;
        if (renderParamsCopy == null) {
            com.aliexpress.android.placeorder.usecase.f fVar3 = placeOrderViewModel.h;
            if (fVar3 != null) {
                fVar3.e(strF1);
            }
            placeOrderViewModel.A1(th);
            return;
        }
        hVar.c0(true);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1357796622")) {
            iSurgeon2.surgeon$dispatch("-1357796622", new Object[]{placeOrderViewModel, renderParamsCopy});
        } else {
            placeOrderViewModel.b.a(renderParamsCopy, new PlaceOrderViewModel$loadPageNormal$1(placeOrderViewModel));
        }
    }

    public static final void U0(PlaceOrderViewModel placeOrderViewModel, IGalaxyComponent iGalaxyComponent, Throwable th) {
        placeOrderViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2017139546")) {
            iSurgeon.surgeon$dispatch("-2017139546", new Object[]{placeOrderViewModel, iGalaxyComponent, th});
            return;
        }
        placeOrderViewModel.U1(false);
        if (iGalaxyComponent != null) {
            iGalaxyComponent.rollBack();
        }
        if (!placeOrderViewModel.d.k()) {
            BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
            String message = th.getMessage();
            if (message == null) {
                message = baseInitApplication.getString(2131887390);
            }
            Toast.makeText((Context) baseInitApplication, (CharSequence) message, 0).show();
        }
        if (b80.e.a.b()) {
            placeOrderViewModel.D1(placeOrderViewModel.m);
        } else {
            placeOrderViewModel.p.m(d80.e.b.a);
        }
    }

    public static final void V0(PlaceOrderViewModel placeOrderViewModel, JSONObject jSONObject) {
        PageConfig pageConfigC;
        GlobalPopupData popup;
        placeOrderViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1283624363")) {
            iSurgeon.surgeon$dispatch("-1283624363", new Object[]{placeOrderViewModel, jSONObject});
            return;
        }
        placeOrderViewModel.I1(jSONObject);
        placeOrderViewModel.d.U();
        placeOrderViewModel.W1(jSONObject);
        placeOrderViewModel.U1(true);
        com.aliexpress.android.placeorder.ui.g gVar = placeOrderViewModel.n;
        if (gVar == null || (pageConfigC = gVar.c()) == null || (popup = pageConfigC.getPopup()) == null) {
            return;
        }
        if (!popup.isValid()) {
            popup = null;
        }
        if (popup != null) {
            placeOrderViewModel.w.j(popup);
        }
    }

    public static final void W0(PlaceOrderViewModel placeOrderViewModel) {
        placeOrderViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1800090468")) {
            iSurgeon.surgeon$dispatch("1800090468", new Object[]{placeOrderViewModel});
            return;
        }
        String str = placeOrderViewModel.L;
        placeOrderViewModel.L = null;
        if (!kotlin.jvm.internal.i.a(str, "placeorder")) {
            placeOrderViewModel.p.m(d80.e.b.a);
            return;
        }
        TLog.logd("placeOrder", "PlaceOrderViewModel", "FP9: lastAction=placeorder, waiting for PaymentReady");
        placeOrderViewModel.M = true;
        placeOrderViewModel.N.postDelayed(placeOrderViewModel.O, 5000L);
    }

    public static final void X0(PlaceOrderViewModel placeOrderViewModel, String str, String str2) {
        com.aliexpress.android.placeorder.ui.g gVar;
        Map<String, Object> mapD;
        placeOrderViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2036211077")) {
            iSurgeon.surgeon$dispatch("2036211077", new Object[]{placeOrderViewModel, str, str2});
        } else {
            if (str2 == null || (gVar = placeOrderViewModel.n) == null || (mapD = gVar.d()) == null) {
                return;
            }
            mapD.put(str, str2);
        }
    }

    public static final void Y0(PlaceOrderViewModel placeOrderViewModel, Throwable th) {
        placeOrderViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1642798030")) {
            iSurgeon.surgeon$dispatch("1642798030", new Object[]{placeOrderViewModel, th});
            return;
        }
        com.aliexpress.android.placeorder.ui.g gVar = placeOrderViewModel.n;
        ke.f fVarE = gVar != null ? gVar.e() : null;
        ke.f fVar = fVarE != null ? fVarE : null;
        if (fVar == null) {
            return;
        }
        try {
            ke.i.H(fVar.getPage(), "asyncFailure", "PlaceOrder", placeOrderViewModel.E1(kotlin.collections.i0.k(new Pair[]{new Pair(INoCaptchaComponent.errorCode, placeOrderViewModel.F1(th)), new Pair("errorMessage", th.getMessage())})));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public static final void Z0(PlaceOrderViewModel placeOrderViewModel) {
        placeOrderViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1162693266")) {
            iSurgeon.surgeon$dispatch("-1162693266", new Object[]{placeOrderViewModel});
            return;
        }
        com.aliexpress.android.placeorder.ui.g gVar = placeOrderViewModel.n;
        ke.f fVarE = gVar != null ? gVar.e() : null;
        if (fVarE == null) {
            fVarE = null;
        }
        if (fVarE == null) {
            return;
        }
        Map<String, String> mapE1 = placeOrderViewModel.E1(null);
        try {
            ke.i.B(fVarE, false, mapE1);
            ke.i.H(fVarE.getPage(), "asyncSuccess", "PlaceOrder", mapE1);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static final void a1(PlaceOrderViewModel placeOrderViewModel, String str, Map map) {
        placeOrderViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "103641751")) {
            iSurgeon.surgeon$dispatch("103641751", new Object[]{placeOrderViewModel, str, map});
            return;
        }
        com.aliexpress.android.placeorder.ui.g gVar = placeOrderViewModel.n;
        ke.f fVarE = gVar != null ? gVar.e() : null;
        ke.f fVar = fVarE != null ? fVarE : null;
        if (fVar == null) {
            return;
        }
        try {
            ke.i.H(fVar.getPage(), str, "PlaceOrder", kotlin.collections.i0.s(map));
        } catch (Exception unused) {
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final void A(@Nullable com.aliexpress.anc.core.container.l.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-54087970")) {
            iSurgeon.surgeon$dispatch("-54087970", new Object[]{this, aVar});
        } else {
            aVar.a(true);
        }
    }

    public final void A1(Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-228481217")) {
            iSurgeon.surgeon$dispatch("-228481217", new Object[]{this, th});
            return;
        }
        if (this.i) {
            e0<List<IAncItemModel>> e0VarN = n();
            EmptyList emptyList = EmptyList.INSTANCE;
            e0VarN.m(emptyList);
            L().m(emptyList);
            H().m(emptyList);
        }
        boolean z = th instanceof RenderError.NetworkError;
        e0<d80.e> e0Var = this.p;
        if (z) {
            RenderError.NetworkError networkError = (RenderError.NetworkError) th;
            if (networkError.getDialogData() != null) {
                this.x.j(networkError.getDialogData());
                e0Var.m(new d80.e.a(networkError.getMsg()));
                e0<com.alibaba.arch.h> state = getState();
                com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
                state.m(com.alibaba.arch.h.a.a(th.getMessage(), th));
                return;
            }
        }
        e0Var.m(new d80.e.a(th.getMessage()));
        e0<com.alibaba.arch.h> state2 = getState();
        com.alibaba.arch.h hVar2 = com.alibaba.arch.h.d;
        state2.m(com.alibaba.arch.h.a.a(th.getMessage(), th));
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        String message = th.getMessage();
        if (message == null) {
            message = baseInitApplication.getString(2131887390);
        }
        Toast.makeText((Context) baseInitApplication, (CharSequence) message, 0).show();
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.f
    @NotNull
    public final d80.c B(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1280774088")) {
            return (d80.c) iSurgeon.surgeon$dispatch("1280774088", new Object[]{this, Boolean.valueOf(z)});
        }
        Iterator<i> it = this.k.b().iterator();
        while (it.hasNext()) {
            d80.c cVarZ0 = it.next().Z0(z);
            if (cVarZ0 instanceof d80.c.a) {
                return cVarZ0;
            }
        }
        return d80.c.b.a;
    }

    public final boolean B1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1494174013")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1494174013", new Object[]{this})).booleanValue();
        }
        String strS = this.d.s();
        return !(strS == null || strS.length() == 0);
    }

    public final boolean C1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-449405643")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-449405643", new Object[]{this})).booleanValue();
        }
        d80.h hVar = this.d;
        return hVar.z() && !hVar.D();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageStream$1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageStream$2] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageStream$3] */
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
    public final void D1(@NotNull Map<String, ? extends Object> map) {
        JSONObject object;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "150885008")) {
            iSurgeon.surgeon$dispatch("150885008", new Object[]{this, map});
            return;
        }
        kotlin.jvm.internal.i.f(map, "intentExtras");
        this.m = map;
        RenderParams renderParamsG1 = G1(map);
        Object obj = map.get("checkoutMode");
        boolean zA = kotlin.jvm.internal.i.a(obj instanceof String ? (String) obj : null, "fillCardPage");
        e0<d80.e> e0Var = this.p;
        if (!zA) {
            e0Var.m(d80.e.c.a);
            getState().m(com.alibaba.arch.h.e);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1465884087")) {
                iSurgeon2.surgeon$dispatch("-1465884087", new Object[]{this});
            } else {
                com.aliexpress.android.placeorder.ui.g gVar = this.n;
                ke.f fVarE = gVar != null ? gVar.e() : null;
                if (fVarE == null) {
                    fVarE = null;
                }
                if (fVarE != null) {
                    try {
                        ke.i.h(fVarE.getPage(), "RenderStart", "PlaceOrder", E1(null));
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                }
            }
            com.aliexpress.android.placeorder.usecase.f fVar = this.h;
            if (fVar != null) {
                fVar.f();
            }
            boolean requestWithStream = renderParamsG1.getRequestWithStream();
            com.aliexpress.android.placeorder.usecase.c cVar = this.b;
            if (!requestWithStream || this.i) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1357796622")) {
                    iSurgeon3.surgeon$dispatch("-1357796622", new Object[]{this, renderParamsG1});
                    return;
                } else {
                    cVar.a(renderParamsG1, new PlaceOrderViewModel$loadPageNormal$1(this));
                    return;
                }
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1293538695")) {
                iSurgeon4.surgeon$dispatch("-1293538695", new Object[]{this, renderParamsG1});
                return;
            } else {
                cVar.b(renderParamsG1, new p<Integer, com.aliexpress.android.placeorder.repo.j<JSONObject>, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageStream$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke(((Number) obj2).intValue(), (com.aliexpress.android.placeorder.repo.j<JSONObject>) obj3);
                        return kotlin.l.a;
                    }

                    public final void invoke(int i, @NotNull com.aliexpress.android.placeorder.repo.j<JSONObject> jVar) {
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "2140618232")) {
                            iSurgeon5.surgeon$dispatch("2140618232", new Object[]{this, Integer.valueOf(i), jVar});
                            return;
                        }
                        kotlin.jvm.internal.i.f(jVar, "netResponse");
                        PlaceOrderViewModel.X0(this.this$0, "renderTraceId", jVar.b());
                        JSONObject jSONObjectA = jVar.a();
                        JSONObject jSONObject = jSONObjectA.getJSONObject("global");
                        String string = jSONObject != null ? jSONObject.getString("streamEnd") : null;
                        String string2 = jSONObject != null ? jSONObject.getString("streamSequence") : null;
                        if (kotlin.jvm.internal.i.a(string, "1")) {
                            this.this$0.u1().i0();
                        }
                        if (string2 == null && string == null) {
                            this.this$0.u1().i0();
                        }
                        PlaceOrderViewModel.S0(this.this$0, jSONObjectA);
                        this.this$0.I1(jSONObjectA);
                        if (this.this$0.u1().z()) {
                            this.this$0.W1(jSONObjectA);
                        }
                        if (i == 1) {
                            this.this$0.S1();
                            com.aliexpress.android.placeorder.usecase.f fVarY1 = this.this$0.y1();
                            if (fVarY1 != null) {
                                fVarY1.g();
                            }
                            com.aliexpress.android.placeorder.usecase.f fVarY2 = this.this$0.y1();
                            if (fVarY2 != null) {
                                fVarY2.h(true);
                            }
                            PlaceOrderViewModel.P0(this.this$0, jSONObjectA);
                            this.this$0.B.d();
                        }
                    }
                }, new l<Throwable, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageStream$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Throwable) obj2);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull Throwable th2) {
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "-703526186")) {
                            iSurgeon5.surgeon$dispatch("-703526186", new Object[]{this, th2});
                        } else {
                            kotlin.jvm.internal.i.f(th2, "error");
                            PlaceOrderViewModel.T0(this.this$0, th2);
                        }
                    }
                }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageStream$3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m943invoke();
                        return kotlin.l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m943invoke() {
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "1514333150")) {
                            iSurgeon5.surgeon$dispatch("1514333150", new Object[]{this});
                        } else {
                            this.this$0.u1().i0();
                        }
                    }
                });
                return;
            }
        }
        String str = InitSecurityBridge.BLANK_STRING;
        com.aliexpress.android.galaxy.datamodel.imp.a aVar = this.j;
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1951215453")) {
            iSurgeon5.surgeon$dispatch("-1951215453", new Object[]{this, map});
            return;
        }
        d80.h hVar = this.d;
        hVar.S();
        hVar.i0();
        Object obj2 = map.get("asyncCacheId");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 == null || str2.length() == 0) {
            TLog.loge("placeOrder", "PlaceOrderViewModel", "loadFillCardPage: asyncCacheId missing, finish");
            e0Var.m(new d80.e.a("asyncCacheId missing"));
            return;
        }
        String strC = a80.a.d.a().c(str2);
        if (strC == null) {
            TLog.loge("placeOrder", "PlaceOrderViewModel", "loadFillCardPage: cache miss for asyncCacheId=".concat(str2));
            e0Var.m(new d80.e.a("cache miss"));
            return;
        }
        try {
            object = JSON.parseObject(strC);
        } catch (Exception unused) {
            object = null;
        }
        if (object != null) {
            I1(object);
            com.aliexpress.android.placeorder.usecase.f fVar2 = this.h;
            if (fVar2 != null) {
                fVar2.g();
            }
        }
        String strD = a80.a.d.a().d(str2);
        Object obj3 = map.get("methodCode");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        com.aliexpress.android.placeorder.ui.floors.payment.b bVarB1 = b1();
        try {
            String strA = aVar.k().a(aVar, bVarB1 != null ? bVarB1.getData() : null);
            if (strA != null) {
                str = strA;
            }
        } catch (Exception unused2) {
        }
        AsyncRefreshParams asyncRefreshParams = new AsyncRefreshParams(str, strD, strD, str3, null, "{\"checkoutMode\":\"fillCardPage\"}", null, this.g, 80, null);
        hVar.M(true);
        e0Var.m(d80.e.c.a);
        this.c.a(asyncRefreshParams, new l<Result<? extends com.aliexpress.android.placeorder.repo.j<JSONObject>>, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadFillCardPage$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                m941invoke(((Result) obj4).unbox-impl());
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m941invoke(@NotNull Object obj4) {
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "1229348137")) {
                    iSurgeon6.surgeon$dispatch("1229348137", new Object[]{this, obj4});
                    return;
                }
                this.this$0.u1().M(false);
                PlaceOrderViewModel placeOrderViewModel = this.this$0;
                if (Result.isSuccess-impl(obj4)) {
                    com.aliexpress.android.placeorder.repo.j jVar = (com.aliexpress.android.placeorder.repo.j) obj4;
                    PlaceOrderViewModel.V0(placeOrderViewModel, (JSONObject) jVar.a());
                    JSONObject jSONObject = (JSONObject) jVar.a();
                    String jSONString = jSONObject != null ? jSONObject.toJSONString() : null;
                    if (jSONString != null && !w.E(jSONString)) {
                        a80.a.d.a().e(jSONString);
                    }
                }
                PlaceOrderViewModel placeOrderViewModel2 = this.this$0;
                Throwable th2 = Result.exceptionOrNull-impl(obj4);
                if (th2 != null) {
                    TLog.loge("placeOrder", "PlaceOrderViewModel", "loadFillCardPage: adjustOrder failed: " + th2.getMessage());
                    placeOrderViewModel2.H0().m(new d80.e.a(th2.getMessage()));
                }
            }
        });
    }

    @NotNull
    public final Map<String, String> E1(@Nullable Map<String, String> map) {
        Object obj;
        String str;
        JSONObject jSONObjectF;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Object obj2;
        String str2;
        Map<String, Object> mapD;
        Map<String, String> map2;
        Map<String, Object> mapD2;
        Map<String, Object> mapD3;
        Object obj3;
        Map<String, Object> mapD4;
        Object obj4;
        Map<String, Object> mapD5;
        Object obj5;
        Map<String, Object> mapD6;
        Object obj6;
        Map<? extends String, ? extends String> map3;
        ke.f fVarE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-657809843")) {
            return (Map) iSurgeon.surgeon$dispatch("-657809843", new Object[]{this, map});
        }
        d80.h hVar = this.d;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1038804774")) {
            map2 = (Map) iSurgeon2.surgeon$dispatch("-1038804774", new Object[]{this});
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                linkedHashMap.put("contextID", this.g);
                com.aliexpress.android.placeorder.ui.g gVar = this.n;
                linkedHashMap.put("renderTraceId", (gVar == null || (mapD6 = gVar.d()) == null || (obj6 = mapD6.get("renderTraceId")) == null) ? null : obj6.toString());
                com.aliexpress.android.placeorder.ui.g gVar2 = this.n;
                linkedHashMap.put("asyncTraceId", (gVar2 == null || (mapD5 = gVar2.d()) == null || (obj5 = mapD5.get("asyncTraceId")) == null) ? null : obj5.toString());
                com.aliexpress.android.placeorder.ui.g gVar3 = this.n;
                linkedHashMap.put("submitTraceId", (gVar3 == null || (mapD4 = gVar3.d()) == null || (obj4 = mapD4.get("submitTraceId")) == null) ? null : obj4.toString());
                com.aliexpress.android.placeorder.ui.g gVar4 = this.n;
                linkedHashMap.put("orderIds", (gVar4 == null || (mapD3 = gVar4.d()) == null || (obj3 = mapD3.get("orderIds")) == null) ? null : obj3.toString());
                Object obj7 = hVar.t().get("saasRegion");
                linkedHashMap.put("saasRegion", obj7 != null ? obj7.toString() : null);
                Object obj8 = hVar.t().get("siteType");
                linkedHashMap.put("siteType", obj8 != null ? obj8.toString() : null);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            com.aliexpress.android.placeorder.ui.g gVar5 = this.n;
            if (gVar5 != null && (mapD2 = gVar5.d()) != null) {
                for (Map.Entry<String, Object> entry : mapD2.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    linkedHashMap.put(key, value != null ? value.toString() : null);
                }
            }
            linkedHashMap.put("semiDisplay", String.valueOf(hVar.v()));
            Object obj9 = hVar.t().get("siteType");
            if (obj9 != null) {
                linkedHashMap.put("siteType", obj9.toString());
            }
            Object obj10 = hVar.t().get("pdp-spm");
            if (obj10 != null) {
                linkedHashMap.put("pdp-spm", obj10.toString());
            }
            RenderParams renderParams = this.l;
            linkedHashMap.put("stream-request", String.valueOf(renderParams != null ? renderParams.getRequestWithStream() : false));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1005469562")) {
                str = (String) iSurgeon3.surgeon$dispatch("1005469562", new Object[]{this});
            } else {
                try {
                    HashMap map4 = new HashMap();
                    com.aliexpress.android.placeorder.ui.g gVar6 = this.n;
                    if (gVar6 != null && (jSONObjectF = gVar6.f()) != null && (jSONObject = jSONObjectF.getJSONObject("priceLogInfo")) != null && (jSONObject2 = jSONObject.getJSONObject("placeOrderPriceInfo")) != null) {
                        map4.put("curPagePriceInfo", jSONObject2.clone());
                    }
                    map4.put("shipTo", tg0.e.q().g());
                    Object obj11 = hVar.t().get("lastPagePriceInfo");
                    if (obj11 != null) {
                        map4.put("lastPagePriceInfo", JSON.parseObject(obj11.toString()));
                    }
                    obj = Result.constructor-impl(JSON.toJSONString(map4));
                } catch (Throwable th2) {
                    obj = Result.constructor-impl(kotlin.g.a(th2));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                str = (String) obj;
            }
            if (str != null) {
                linkedHashMap.put("priceConsistencyInfo", str);
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1217987247")) {
                str2 = (String) iSurgeon4.surgeon$dispatch("1217987247", new Object[]{this});
            } else {
                try {
                    HashMap map5 = new HashMap();
                    com.aliexpress.android.placeorder.ui.g gVar7 = this.n;
                    Object obj12 = (gVar7 == null || (mapD = gVar7.d()) == null) ? null : mapD.get("shippingUTParamsList");
                    if (obj12 instanceof ArrayList) {
                        HashMap map6 = new HashMap();
                        map6.put("currentPageType", "placeOrder");
                        ArrayList arrayList = new ArrayList();
                        for (Object obj13 : (Iterable) obj12) {
                            String str3 = obj13 instanceof String ? (String) obj13 : null;
                            if (str3 != null) {
                                arrayList.add(JSON.parseObject(str3));
                            }
                        }
                        map6.put("productLogisticInfo", arrayList);
                        map5.put("curPageLogisticsInfo", map6);
                    }
                    map5.put("shipTo", tg0.e.q().g());
                    Object obj14 = hVar.t().get("lastPageLogisticsInfo");
                    if (obj14 != null) {
                        map5.put("lastPageLogisticsInfo", JSON.parseObject(obj14.toString()));
                    }
                    obj2 = Result.constructor-impl(JSON.toJSONString(map5));
                } catch (Throwable th3) {
                    obj2 = Result.constructor-impl(kotlin.g.a(th3));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                str2 = (String) obj2;
            }
            if (str2 != null) {
                linkedHashMap.put("logisticsConsistencyInfo", str2);
            }
            try {
                linkedHashMap.put("currencyCode", bb0.b.j().getAppCurrencyCode());
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th4) {
                Result.constructor-impl(kotlin.g.a(th4));
            }
            map2 = linkedHashMap;
        }
        if (map != null) {
            map2.putAll(map);
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1379894800")) {
            map3 = (Map) iSurgeon5.surgeon$dispatch("-1379894800", new Object[]{this});
        } else {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("time", Long.valueOf(System.currentTimeMillis()));
            com.aliexpress.android.placeorder.ui.g gVar8 = this.n;
            jSONObject3.put(INoCaptchaComponent.sessionId, (gVar8 == null || (fVarE = gVar8.e()) == null) ? null : fVarE.getPageId());
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("clientBizAttribute", jSONObject3.toJSONString());
            linkedHashMap2.put("serverBizAttribute", null);
            map3 = linkedHashMap2;
        }
        map2.putAll(map3);
        return map2;
    }

    public final String F1(Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "413758806")) {
            return (String) iSurgeon.surgeon$dispatch("413758806", new Object[]{this, th});
        }
        if (!(th instanceof RenderError.NetworkError)) {
            return th.getMessage();
        }
        RenderError.NetworkError networkError = (RenderError.NetworkError) th;
        String businessErrorCode = networkError.getBusinessErrorCode();
        return businessErrorCode == null ? networkError.getMsg() : businessErrorCode;
    }

    @NotNull
    public final RenderParams G1(@NotNull Map<String, ? extends Object> map) {
        Map<String, Object> mapD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "446467537")) {
            return (RenderParams) iSurgeon.surgeon$dispatch("446467537", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "intentExtras");
        com.aliexpress.android.placeorder.usecase.d dVar = this.a;
        String str = this.g;
        RenderParams renderParamsB = dVar.b(str, map);
        this.l = renderParamsB;
        String stepMode = renderParamsB.getStepMode();
        d80.h hVar = this.d;
        hVar.h0(stepMode);
        hVar.N(str);
        hVar.t().put("saasRegion", "aeg");
        Map<String, Object> mapT = hVar.t();
        Object obj = map.get("subPageFrom");
        mapT.put("subPageFrom", obj instanceof String ? (String) obj : null);
        Map<String, Object> mapT2 = hVar.t();
        Object obj2 = map.get("supportSemiDisplay");
        mapT2.put("supportSemiDisplay", obj2 instanceof String ? (String) obj2 : null);
        Map<String, Object> mapT3 = hVar.t();
        Object obj3 = map.get("lastPagePriceInfo");
        mapT3.put("lastPagePriceInfo", obj3 instanceof String ? (String) obj3 : null);
        Map<String, Object> mapT4 = hVar.t();
        Object obj4 = map.get("lastPageLogisticsInfo");
        mapT4.put("lastPageLogisticsInfo", obj4 instanceof String ? (String) obj4 : null);
        Object obj5 = renderParamsB.getExt().get("siteType");
        if (obj5 != null) {
            hVar.t().put("siteType", obj5);
        }
        Object obj6 = renderParamsB.getExt().get("pdp-spm");
        if (obj6 != null) {
            hVar.t().put("pdp-spm", obj6);
        }
        if (kotlin.jvm.internal.i.a(map.get("checkoutMode"), "fastPay")) {
            hVar.t().put("checkoutMode", "fastPay");
        }
        Object obj7 = map.get("fastPayFromContextID");
        String str2 = obj7 instanceof String ? (String) obj7 : null;
        if (str2 != null) {
            String str3 = str2.length() > 0 ? str2 : null;
            if (str3 != null) {
                hVar.P(str3);
            }
        }
        g gVarE1 = e1();
        if (gVarE1 != null && (mapD = gVarE1.d()) != null) {
            mapD.putAll(hVar.t());
        }
        return renderParamsB;
    }

    @NotNull
    public final e0<d80.e> H0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2033896150") ? (e0) iSurgeon.surgeon$dispatch("2033896150", new Object[]{this}) : this.p;
    }

    public final void H1(@NotNull jt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1027377150")) {
            iSurgeon.surgeon$dispatch("1027377150", new Object[]{this, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "galaxyData");
        k kVarA = this.k.a(aVar);
        n().m(kVarA.d());
        L().m(kVarA.c());
        H().m(kVarA.b());
        getState().m(com.alibaba.arch.h.d);
        this.p.m(d80.e.b.a);
        this.q.m(y80.d.a.a());
    }

    public final void I1(@NotNull JSONObject jSONObject) {
        kotlin.l lVar;
        JSONObject trackInfo;
        String string;
        PageConfig pageConfigC;
        com.aliexpress.android.placeorder.usecase.b bVar;
        d80.h hVarA;
        Map<String, Object> mapA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-167878745")) {
            iSurgeon.surgeon$dispatch("-167878745", new Object[]{this, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "response");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-491893888")) {
            iSurgeon2.surgeon$dispatch("-491893888", new Object[]{this, jSONObject});
        } else {
            JSONObject jSONObject2 = jSONObject.getJSONObject("global");
            PageConfig pageConfig = (PageConfig) JSON.toJavaObject(jSONObject2, PageConfig.class);
            if (pageConfig == null) {
                pageConfig = new PageConfig();
            }
            com.aliexpress.android.placeorder.ui.g gVar = this.n;
            if (gVar != null) {
                gVar.h(pageConfig);
            }
            com.aliexpress.android.placeorder.ui.g gVar2 = this.n;
            if (gVar2 != null) {
                gVar2.g(jSONObject2);
            }
            this.y.j(pageConfig);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1444066411")) {
                iSurgeon3.surgeon$dispatch("1444066411", new Object[]{this, jSONObject});
            } else {
                com.aliexpress.android.placeorder.ui.g gVar3 = this.n;
                if (gVar3 != null) {
                    try {
                        PageConfig pageConfigC2 = gVar3.c();
                        if (pageConfigC2 == null || (trackInfo = pageConfigC2.getTrackInfo()) == null) {
                            lVar = null;
                        } else {
                            for (String str : trackInfo.keySet()) {
                                Map<String, Object> mapD = gVar3.d();
                                kotlin.jvm.internal.i.e(str, "key");
                                Object obj = trackInfo.get(str);
                                if (obj == null || (string = obj.toString()) == null) {
                                    string = InitSecurityBridge.BLANK_STRING;
                                }
                                mapD.put(str, string);
                            }
                            lVar = kotlin.l.a;
                        }
                        Result.constructor-impl(lVar);
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                }
            }
        }
        e0<d80.e> e0Var = this.p;
        j jVar = this.k;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "567100096")) {
            iSurgeon4.surgeon$dispatch("567100096", new Object[]{this, jSONObject});
            return;
        }
        com.aliexpress.android.placeorder.ui.g gVar4 = this.n;
        if (gVar4 != null && (hVarA = gVar4.a()) != null && (mapA = hVarA.A()) != null) {
            mapA.clear();
        }
        this.e.c();
        try {
            k kVarG = jVar.g(jSONObject);
            List<AHETemplateItem> listA = kVarG.a();
            if (listA != null) {
                this.q.m(listA);
            }
            n().m(kVarG.d());
            L().m(kVarG.c());
            H().m(kVarG.b());
            getState().m(com.alibaba.arch.h.d);
            e0Var.m(new d80.e.d(jSONObject));
            jVar.e();
            com.aliexpress.android.placeorder.ui.g gVar5 = this.n;
            if (gVar5 == null || (pageConfigC = gVar5.c()) == null || (bVar = this.f) == null) {
                return;
            }
            bVar.c(gVar5, pageConfigC);
        } catch (Exception e) {
            e0Var.m(new d80.e.a(e.getMessage()));
            e0<com.alibaba.arch.h> state = getState();
            com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
            state.m(com.alibaba.arch.h.a.a(e.getMessage(), e));
        }
    }

    public final void J1(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2124807863")) {
            iSurgeon.surgeon$dispatch("-2124807863", new Object[]{this, gVar});
        } else {
            this.n = (com.aliexpress.android.placeorder.ui.g) gVar;
        }
    }

    public final void K1(@NotNull l<? super PageConfig.CODInfo, Boolean> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1151315369")) {
            iSurgeon.surgeon$dispatch("1151315369", new Object[]{this, lVar});
        } else {
            this.A.n(lVar);
        }
    }

    public final void L1(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2131773054")) {
            iSurgeon.surgeon$dispatch("2131773054", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.i = z;
        }
    }

    public final void M1(@Nullable com.aliexpress.android.placeorder.usecase.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "55384981")) {
            iSurgeon.surgeon$dispatch("55384981", new Object[]{this, fVar});
        } else {
            this.h = fVar;
        }
    }

    public final void P1(@NotNull Map<String, String> map) {
        AEFrontPaymentEngine aEFrontPaymentEngineU;
        com.aliexpress.android.galaxy.datamodel.imp.a aVar = this.j;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1114534603")) {
            iSurgeon.surgeon$dispatch("-1114534603", new Object[]{this, map});
            return;
        }
        kotlin.jvm.internal.i.f(map, "returnParams");
        String str = map.get("frontComponentDataJsonStr");
        d80.h hVar = this.d;
        hVar.T(str);
        hVar.X(map.get("paymentOption"));
        Map<String, Map<String, Object>> mapB = a80.a.d.a().b();
        if (mapB != null && (aEFrontPaymentEngineU = hVar.u()) != null) {
            aEFrontPaymentEngineU.J(mapB);
        }
        this.L = map.get("lastAction");
        String str2 = map.get("bindCardParams");
        String str3 = InitSecurityBridge.BLANK_STRING;
        String str4 = str2 == null ? InitSecurityBridge.BLANK_STRING : str2;
        String str5 = map.get("paymentOption");
        String str6 = str5 == null ? InitSecurityBridge.BLANK_STRING : str5;
        String str7 = map.get("frontComponentDataJsonStr");
        String str8 = str7 == null ? str4 : str7;
        com.aliexpress.android.placeorder.ui.floors.payment.b bVarB1 = b1();
        try {
            String strA = aVar.k().a(aVar, bVarB1 != null ? bVarB1.getData() : null);
            if (strA != null) {
                str3 = strA;
            }
        } catch (Exception unused) {
        }
        AsyncRefreshParams asyncRefreshParams = new AsyncRefreshParams(str3, str8, str4, str6, null, null, null, this.g, 64, null);
        this.p.m(d80.e.c.a);
        hVar.M(true);
        this.c.a(asyncRefreshParams, new l<Result<? extends com.aliexpress.android.placeorder.repo.j<JSONObject>>, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$handleFillCardPageReturn$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m940invoke(((Result) obj).unbox-impl());
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m940invoke(@NotNull Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-395711273")) {
                    iSurgeon2.surgeon$dispatch("-395711273", new Object[]{this, obj});
                    return;
                }
                this.this$0.u1().M(false);
                PlaceOrderViewModel placeOrderViewModel = this.this$0;
                if (Result.isSuccess-impl(obj)) {
                    PlaceOrderViewModel.V0(placeOrderViewModel, (JSONObject) ((com.aliexpress.android.placeorder.repo.j) obj).a());
                    PlaceOrderViewModel.W0(placeOrderViewModel);
                }
                PlaceOrderViewModel placeOrderViewModel2 = this.this$0;
                Throwable th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    placeOrderViewModel2.H0().m(d80.e.b.a);
                    placeOrderViewModel2.L = null;
                    TLog.loge("placeOrder", "PlaceOrderViewModel", "FP8: adjustOrder failed: " + th.getMessage());
                }
            }
        });
    }

    @NotNull
    public final e0<Map<String, String>> Q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "427234906") ? (e0) iSurgeon.surgeon$dispatch("427234906", new Object[]{this}) : this.A.j();
    }

    public final void Q1(Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1039979508")) {
            iSurgeon.surgeon$dispatch("1039979508", new Object[]{this, th});
            return;
        }
        com.aliexpress.android.placeorder.ui.g gVar = this.n;
        ke.f fVarE = gVar != null ? gVar.e() : null;
        ke.f fVar = fVarE != null ? fVarE : null;
        if (fVar == null) {
            return;
        }
        try {
            ke.i.H(fVar.getPage(), "RenderFailure", "PlaceOrder", E1(kotlin.collections.i0.k(new Pair[]{new Pair(INoCaptchaComponent.errorCode, F1(th)), new Pair("errorMessage", th.getMessage())})));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @NotNull
    public final e0<Boolean> R0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "845242775") ? (e0) iSurgeon.surgeon$dispatch("845242775", new Object[]{this}) : this.A.i();
    }

    public final void R1(Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-731139852")) {
            iSurgeon.surgeon$dispatch("-731139852", new Object[]{this, th});
            return;
        }
        com.aliexpress.android.placeorder.ui.g gVar = this.n;
        ke.f fVarE = gVar != null ? gVar.e() : null;
        ke.f fVar = fVarE != null ? fVarE : null;
        if (fVar == null) {
            return;
        }
        try {
            ke.i.H(fVar.getPage(), "RenderOKButDiffError", "PlaceOrder", E1(kotlin.collections.i0.k(new Pair[]{new Pair(INoCaptchaComponent.errorCode, F1(th)), new Pair("errorMessage", th.getMessage())})));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void S1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "927166856")) {
            iSurgeon.surgeon$dispatch("927166856", new Object[]{this});
            return;
        }
        com.aliexpress.android.placeorder.ui.g gVar = this.n;
        ke.f fVarE = gVar != null ? gVar.e() : null;
        if (fVarE == null) {
            fVarE = null;
        }
        if (fVarE == null) {
            return;
        }
        d80.h hVar = this.d;
        boolean zF = hVar.F();
        if (zF) {
            hVar.c0(false);
        }
        Map<String, String> mapE1 = E1(zF ? com.alibaba.global.payment.cards.d.a("renderFromRetry", "true") : null);
        try {
            ke.i.B(fVarE, false, mapE1);
            ke.i.H(fVarE.getPage(), "RenderSuccess", "PlaceOrder", mapE1);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @NotNull
    public final e0<Object> T1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "907074934") ? (e0) iSurgeon.surgeon$dispatch("907074934", new Object[]{this}) : this.A.g();
    }

    public final void U1(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-836853607")) {
            iSurgeon.surgeon$dispatch("-836853607", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (b80.b.a.a()) {
            com.aliexpress.android.galaxy.datamodel.imp.a aVar = this.j;
            u20.a aVarD = aVar.d();
            if (aVarD == null || aVarD.a != z) {
                aVar.C(z);
            }
        }
    }

    @NotNull
    public final d80.c V1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1785782638") ? (d80.c) iSurgeon.surgeon$dispatch("1785782638", new Object[]{this}) : B(true);
    }

    public final void W1(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1685433342")) {
            iSurgeon.surgeon$dispatch("-1685433342", new Object[]{this, jSONObject});
        } else {
            if (this.d.E()) {
                return;
            }
            a80.a aVarA = a80.a.d.a();
            String jSONString = jSONObject.toJSONString();
            kotlin.jvm.internal.i.e(jSONString, "response.toJSONString()");
            aVarA.g(jSONString, this.o);
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "766008355") ? (e0) iSurgeon.surgeon$dispatch("766008355", new Object[]{this}) : this.H;
    }

    public final com.aliexpress.android.placeorder.ui.floors.payment.b b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-940773091")) {
            return (com.aliexpress.android.placeorder.ui.floors.payment.b) iSurgeon.surgeon$dispatch("-940773091", new Object[]{this});
        }
        List<i> listB = this.k.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (obj instanceof com.aliexpress.android.placeorder.ui.floors.payment.b) {
                arrayList.add(obj);
            }
        }
        return (com.aliexpress.android.placeorder.ui.floors.payment.b) y.I(arrayList);
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "762610186") ? (e0) iSurgeon.surgeon$dispatch("762610186", new Object[]{this}) : this.G;
    }

    @NotNull
    public final e0<List<AHETemplateItem>> c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1981378373") ? (e0) iSurgeon.surgeon$dispatch("1981378373", new Object[]{this}) : this.q;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
    public final e0<List<IAncItemModel>> H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1876548798") ? (e0) iSurgeon.surgeon$dispatch("1876548798", new Object[]{this}) : this.E;
    }

    @Nullable
    public final g e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-309721135") ? (g) iSurgeon.surgeon$dispatch("-309721135", new Object[]{this}) : this.n;
    }

    @NotNull
    public final String f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-910669398") ? (String) iSurgeon.surgeon$dispatch("-910669398", new Object[]{this}) : this.g;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-898602001") ? (e0) iSurgeon.surgeon$dispatch("-898602001", new Object[]{this}) : this.J;
    }

    @Nullable
    public final com.aliexpress.android.placeorder.usecase.b g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "477193386") ? (com.aliexpress.android.placeorder.usecase.b) iSurgeon.surgeon$dispatch("477193386", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1256106187") ? (e0) iSurgeon.surgeon$dispatch("-1256106187", new Object[]{this}) : this.I;
    }

    @NotNull
    public final e0<DialogData> h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-270720182") ? (e0) iSurgeon.surgeon$dispatch("-270720182", new Object[]{this}) : this.s;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "376766651") ? (e0) iSurgeon.surgeon$dispatch("376766651", new Object[]{this}) : this.K;
    }

    @NotNull
    public final e0<String> i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-946883188") ? (e0) iSurgeon.surgeon$dispatch("-946883188", new Object[]{this}) : this.A.h();
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.f
    @NotNull
    public final Map<String, Object> j0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1099794035")) {
            return (Map) iSurgeon.surgeon$dispatch("1099794035", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<i> it = this.k.b().iterator();
        while (it.hasNext()) {
            linkedHashMap.putAll(it.next().N0());
        }
        return linkedHashMap;
    }

    @NotNull
    public final d80.g j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2115835163") ? (d80.g) iSurgeon.surgeon$dispatch("-2115835163", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final void l0(@Nullable ANCContainerView.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "876916200")) {
            iSurgeon.surgeon$dispatch("876916200", new Object[]{this, iVar});
        } else if (iVar != null) {
            iVar.a(true);
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public final e0<List<IAncItemModel>> L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1125608354") ? (e0) iSurgeon.surgeon$dispatch("-1125608354", new Object[]{this}) : this.C;
    }

    @NotNull
    public final e0<IAncItemModel> n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1238087357") ? (e0) iSurgeon.surgeon$dispatch("-1238087357", new Object[]{this}) : this.r;
    }

    @NotNull
    public final e0<d80.b> o1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1925098872") ? (e0) iSurgeon.surgeon$dispatch("1925098872", new Object[]{this}) : this.u;
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "908362899")) {
            iSurgeon.surgeon$dispatch("908362899", new Object[]{this});
            return;
        }
        super.onCleared();
        this.M = false;
        this.N.removeCallbacks(this.O);
        this.k.h();
        this.e.b();
        d80.h hVar = this.d;
        boolean zE = hVar.E();
        hVar.I();
        if (zE) {
            return;
        }
        a80.a.d.a().a();
    }

    @NotNull
    public final e0<b> p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2123419497") ? (e0) iSurgeon.surgeon$dispatch("2123419497", new Object[]{this}) : this.t;
    }

    @NotNull
    public final e0<d80.k> q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "969991448") ? (e0) iSurgeon.surgeon$dispatch("969991448", new Object[]{this}) : this.v;
    }

    @NotNull
    public final e0<PageConfig> r1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1994062971") ? (e0) iSurgeon.surgeon$dispatch("1994062971", new Object[]{this}) : this.y;
    }

    @NotNull
    public final e0<GlobalPopupData> s1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "804747845") ? (e0) iSurgeon.surgeon$dispatch("804747845", new Object[]{this}) : this.w;
    }

    @NotNull
    public final e0<OrderTotalData.PriceReminder> t1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1487816495") ? (e0) iSurgeon.surgeon$dispatch("1487816495", new Object[]{this}) : this.z;
    }

    @NotNull
    public final d80.h u1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1939084625") ? (d80.h) iSurgeon.surgeon$dispatch("-1939084625", new Object[]{this}) : this.d;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: v1, reason: merged with bridge method [inline-methods] */
    public final e0<com.alibaba.arch.h> getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1470891163") ? (e0) iSurgeon.surgeon$dispatch("-1470891163", new Object[]{this}) : this.F;
    }

    @NotNull
    public final e0<DialogData> w1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1191835891") ? (e0) iSurgeon.surgeon$dispatch("-1191835891", new Object[]{this}) : this.x;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: x1, reason: merged with bridge method [inline-methods] */
    public final e0<List<IAncItemModel>> n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "672185906") ? (e0) iSurgeon.surgeon$dispatch("672185906", new Object[]{this}) : this.D;
    }

    @Nullable
    public final com.aliexpress.android.placeorder.usecase.f y1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1100120747") ? (com.aliexpress.android.placeorder.usecase.f) iSurgeon.surgeon$dispatch("1100120747", new Object[]{this}) : this.h;
    }

    public final void z1(int i, @Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-192324537")) {
            iSurgeon.surgeon$dispatch("-192324537", new Object[]{this, Integer.valueOf(i), intent});
        } else {
            this.B.b(i, intent);
        }
    }
}
