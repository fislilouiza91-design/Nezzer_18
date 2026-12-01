package com.aliexpress.android.placeorder.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.types.SubmitOrderError;
import com.aliexpress.android.placeorder.types.SubmitOrderParams;
import com.aliexpress.android.placeorder.types.SubmitOrderResult;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel;
import com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$1;
import com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$2;
import com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$3;
import com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$4;
import com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$5;
import com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$6;
import com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$7;
import com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$8;
import com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handlePlaceOrder$1;
import com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handlePlaceOrder$2;
import com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handlePlaceOrder$3;
import com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handlePlaceOrder$4;
import com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handlePlaceOrder$5;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.global.payment.front.AEFrontPaymentEngine;
import d80.h;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SubmitOrderUseCase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.placeorder.repo.b a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final SubmitFlowDelegate$handlePlaceOrder$1 a;

        @NotNull
        public final SubmitFlowDelegate$handlePlaceOrder$2 b;

        @NotNull
        public final SubmitFlowDelegate$handlePlaceOrder$3 c;

        @NotNull
        public final SubmitFlowDelegate$handlePlaceOrder$4 d;

        @NotNull
        public final SubmitFlowDelegate$handlePlaceOrder$5 e;

        public a(@NotNull SubmitFlowDelegate$handlePlaceOrder$1 submitFlowDelegate$handlePlaceOrder$1, @NotNull SubmitFlowDelegate$handlePlaceOrder$2 submitFlowDelegate$handlePlaceOrder$2, @NotNull SubmitFlowDelegate$handlePlaceOrder$3 submitFlowDelegate$handlePlaceOrder$3, @NotNull SubmitFlowDelegate$handlePlaceOrder$4 submitFlowDelegate$handlePlaceOrder$4, @NotNull SubmitFlowDelegate$handlePlaceOrder$5 submitFlowDelegate$handlePlaceOrder$5) {
            this.a = submitFlowDelegate$handlePlaceOrder$1;
            this.b = submitFlowDelegate$handlePlaceOrder$2;
            this.c = submitFlowDelegate$handlePlaceOrder$3;
            this.d = submitFlowDelegate$handlePlaceOrder$4;
            this.e = submitFlowDelegate$handlePlaceOrder$5;
        }

        @NotNull
        public final l<String, kotlin.l> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "804927403") ? (l) iSurgeon.surgeon$dispatch("804927403", new Object[]{this}) : this.b;
        }

        @NotNull
        public final l<String, kotlin.l> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "968988240") ? (l) iSurgeon.surgeon$dispatch("968988240", new Object[]{this}) : this.a;
        }

        @NotNull
        public final l<SubmitOrderError, kotlin.l> c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1355294310") ? (l) iSurgeon.surgeon$dispatch("1355294310", new Object[]{this}) : this.e;
        }

        @NotNull
        public final kv1.a<kotlin.l> d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1067163749") ? (kv1.a) iSurgeon.surgeon$dispatch("-1067163749", new Object[]{this}) : this.c;
        }

        @NotNull
        public final l<SubmitOrderResult, kotlin.l> e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-341234719") ? (l) iSurgeon.surgeon$dispatch("-341234719", new Object[]{this}) : this.d;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1977064586")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1977064586", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (equals(aVar.a) && equals(aVar.b) && equals(aVar.c) && equals(aVar.d) && equals(aVar.e)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "816964673") ? ((Integer) iSurgeon.surgeon$dispatch("816964673", new Object[]{this})).intValue() : hashCode() + ((hashCode() + ((hashCode() + ((hashCode() + (hashCode() * 31)) * 31)) * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2023831069")) {
                return (String) iSurgeon.surgeon$dispatch("-2023831069", new Object[]{this});
            }
            return "Callbacks(onComplianceBlock=" + this.a + ", onBlock=" + this.b + ", onLaunchRequest=" + this.c + ", onSuccess=" + this.d + ", onError=" + this.e + ')';
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final SubmitFlowDelegate$handleFillCardSubmit$1 a;

        @NotNull
        public final SubmitFlowDelegate$handleFillCardSubmit$2 b;

        @NotNull
        public final SubmitFlowDelegate$handleFillCardSubmit$3 c;

        @NotNull
        public final SubmitFlowDelegate$handleFillCardSubmit$4 d;

        @NotNull
        public final SubmitFlowDelegate$handleFillCardSubmit$5 e;

        @NotNull
        public final SubmitFlowDelegate$handleFillCardSubmit$6 f;

        @NotNull
        public final SubmitFlowDelegate$handleFillCardSubmit$7 g;

        @NotNull
        public final SubmitFlowDelegate$handleFillCardSubmit$8 h;

        public b(@NotNull SubmitFlowDelegate$handleFillCardSubmit$1 submitFlowDelegate$handleFillCardSubmit$1, @NotNull SubmitFlowDelegate$handleFillCardSubmit$2 submitFlowDelegate$handleFillCardSubmit$2, @NotNull SubmitFlowDelegate$handleFillCardSubmit$3 submitFlowDelegate$handleFillCardSubmit$3, @NotNull SubmitFlowDelegate$handleFillCardSubmit$4 submitFlowDelegate$handleFillCardSubmit$4, @NotNull SubmitFlowDelegate$handleFillCardSubmit$5 submitFlowDelegate$handleFillCardSubmit$5, @NotNull SubmitFlowDelegate$handleFillCardSubmit$6 submitFlowDelegate$handleFillCardSubmit$6, @NotNull SubmitFlowDelegate$handleFillCardSubmit$7 submitFlowDelegate$handleFillCardSubmit$7, @NotNull SubmitFlowDelegate$handleFillCardSubmit$8 submitFlowDelegate$handleFillCardSubmit$8) {
            this.a = submitFlowDelegate$handleFillCardSubmit$1;
            this.b = submitFlowDelegate$handleFillCardSubmit$2;
            this.c = submitFlowDelegate$handleFillCardSubmit$3;
            this.d = submitFlowDelegate$handleFillCardSubmit$4;
            this.e = submitFlowDelegate$handleFillCardSubmit$5;
            this.f = submitFlowDelegate$handleFillCardSubmit$6;
            this.g = submitFlowDelegate$handleFillCardSubmit$7;
            this.h = submitFlowDelegate$handleFillCardSubmit$8;
        }

        @NotNull
        public final kv1.a<Boolean> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2005082591") ? (kv1.a) iSurgeon.surgeon$dispatch("2005082591", new Object[]{this}) : this.g;
        }

        @NotNull
        public final l<String, kotlin.l> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1903244808") ? (l) iSurgeon.surgeon$dispatch("-1903244808", new Object[]{this}) : this.b;
        }

        @NotNull
        public final l<e80.a, kotlin.l> c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-243530628") ? (l) iSurgeon.surgeon$dispatch("-243530628", new Object[]{this}) : this.h;
        }

        @NotNull
        public final l<String, kotlin.l> d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1508807587") ? (l) iSurgeon.surgeon$dispatch("-1508807587", new Object[]{this}) : this.a;
        }

        @NotNull
        public final l<SubmitOrderError, kotlin.l> e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1352877901") ? (l) iSurgeon.surgeon$dispatch("-1352877901", new Object[]{this}) : this.f;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-461270371")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-461270371", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof b) {
                    b bVar = (b) obj;
                    if (equals(bVar.a) && equals(bVar.b) && equals(bVar.c) && equals(bVar.d) && equals(bVar.e) && equals(bVar.f) && equals(bVar.g) && equals(bVar.h)) {
                    }
                }
                return false;
            }
            return true;
        }

        @NotNull
        public final kv1.a<kotlin.l> f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-354659096") ? (kv1.a) iSurgeon.surgeon$dispatch("-354659096", new Object[]{this}) : this.d;
        }

        @NotNull
        public final l<SubmitOrderResult, kotlin.l> g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-144548114") ? (l) iSurgeon.surgeon$dispatch("-144548114", new Object[]{this}) : this.e;
        }

        @NotNull
        public final l<String, kotlin.l> h() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "592726678") ? (l) iSurgeon.surgeon$dispatch("592726678", new Object[]{this}) : this.c;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "658006100") ? ((Integer) iSurgeon.surgeon$dispatch("658006100", new Object[]{this})).intValue() : hashCode() + ((hashCode() + ((hashCode() + ((hashCode() + ((hashCode() + ((hashCode() + ((hashCode() + (hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-302803408")) {
                return (String) iSurgeon.surgeon$dispatch("-302803408", new Object[]{this});
            }
            return "FillCardCallbacks(onComplianceBlock=" + this.a + ", onBlock=" + this.b + ", onValidateBeforeFail=" + this.c + ", onLaunchRequest=" + this.d + ", onSuccess=" + this.e + ", onError=" + this.f + ", onBeforeCreate=" + this.g + ", onBroadcastEvent=" + this.h + ')';
        }
    }

    public SubmitOrderUseCase(@NotNull com.aliexpress.android.placeorder.repo.b bVar) {
        i.f(bVar, "repository");
        this.a = bVar;
    }

    public static final void a(SubmitOrderUseCase submitOrderUseCase, String str, Map map, h hVar, PageConfig pageConfig, String str2, String str3, final b bVar) {
        submitOrderUseCase.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-220495706")) {
            iSurgeon.surgeon$dispatch("-220495706", new Object[]{submitOrderUseCase, str, map, hVar, pageConfig, str2, str3, bVar});
            return;
        }
        bVar.f().invoke();
        String productJsonString = pageConfig.getProductJsonString();
        String str4 = productJsonString == null ? InitSecurityBridge.BLANK_STRING : productJsonString;
        String submitref = pageConfig.getSubmitref();
        submitOrderUseCase.a.b(new SubmitOrderParams(str, map, str2, str3, str4, submitref == null ? InitSecurityBridge.BLANK_STRING : submitref, pageConfig.getAdditionalParams(), null, "{\"checkoutMode\":\"fillCardPage\"}", hVar.d()), new l<Result<? extends SubmitOrderResult>, kotlin.l>() { // from class: com.aliexpress.android.placeorder.usecase.SubmitOrderUseCase$doFillCardSubmit$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m919invoke(((Result) obj).unbox-impl());
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m919invoke(@NotNull Object obj) {
                SubmitOrderError networkError;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1966781394")) {
                    iSurgeon2.surgeon$dispatch("1966781394", new Object[]{this, obj});
                    return;
                }
                SubmitOrderUseCase.b bVar2 = bVar;
                if (Result.isSuccess-impl(obj)) {
                    bVar2.c().invoke(new e80.a.c(true, null));
                    bVar2.g().invoke((SubmitOrderResult) obj);
                }
                SubmitOrderUseCase.b bVar3 = bVar;
                Throwable th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    if (th instanceof SubmitOrderError) {
                        networkError = (SubmitOrderError) th;
                    } else {
                        String message = th.getMessage();
                        if (message == null) {
                            message = InitSecurityBridge.BLANK_STRING;
                        }
                        networkError = new SubmitOrderError.NetworkError(message, null, null, null, 14, null);
                    }
                    l<e80.a, kotlin.l> lVarC = bVar3.c();
                    String message2 = networkError.getMessage();
                    if (message2 == null) {
                        message2 = "unknown";
                    }
                    lVarC.invoke(new e80.a.c(false, message2));
                    bVar3.e().invoke(networkError);
                }
            }
        });
    }

    public final void b(String str, Map<String, ? extends Object> map, h hVar, PageConfig pageConfig, String str2, final a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "425874492")) {
            iSurgeon.surgeon$dispatch("425874492", new Object[]{this, str, map, hVar, pageConfig, str2, aVar});
            return;
        }
        aVar.d().invoke();
        String strJ = hVar.j();
        String strP = hVar.p();
        String productJsonString = pageConfig.getProductJsonString();
        String str3 = productJsonString == null ? InitSecurityBridge.BLANK_STRING : productJsonString;
        String submitref = pageConfig.getSubmitref();
        this.a.b(new SubmitOrderParams(str, map, strJ, strP, str3, submitref == null ? InitSecurityBridge.BLANK_STRING : submitref, pageConfig.getAdditionalParams(), str2, null, hVar.d(), 256, null), new l<Result<? extends SubmitOrderResult>, kotlin.l>() { // from class: com.aliexpress.android.placeorder.usecase.SubmitOrderUseCase$doSubmit$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m920invoke(((Result) obj).unbox-impl());
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m920invoke(@NotNull Object obj) {
                SubmitOrderError networkError;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "748100933")) {
                    iSurgeon2.surgeon$dispatch("748100933", new Object[]{this, obj});
                    return;
                }
                SubmitOrderUseCase.a aVar2 = aVar;
                if (Result.isSuccess-impl(obj)) {
                    aVar2.e().invoke((SubmitOrderResult) obj);
                }
                SubmitOrderUseCase.a aVar3 = aVar;
                Throwable th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    if (th instanceof SubmitOrderError) {
                        networkError = (SubmitOrderError) th;
                    } else {
                        String message = th.getMessage();
                        if (message == null) {
                            message = InitSecurityBridge.BLANK_STRING;
                        }
                        networkError = new SubmitOrderError.NetworkError(message, null, null, null, 14, null);
                    }
                    aVar3.c().invoke(networkError);
                }
            }
        });
    }

    public final void c(@NotNull PlaceOrderViewModel placeOrderViewModel, @NotNull h hVar, @NotNull PageConfig pageConfig, @NotNull String str, @NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1483485137")) {
            iSurgeon.surgeon$dispatch("1483485137", new Object[]{this, placeOrderViewModel, hVar, pageConfig, str, aVar});
            return;
        }
        i.f(placeOrderViewModel, "coordinator");
        i.f(hVar, "sharedStore");
        i.f(pageConfig, "pageConfig");
        d80.c cVarV1 = placeOrderViewModel.V1();
        if (cVarV1 instanceof d80.c.a) {
            String strA = ((d80.c.a) cVarV1).a();
            if (i.a(strA, "USER_NOT_AGREE") || i.a(strA, "USER_NOT_AGREE_DIALOG")) {
                aVar.b().invoke(strA);
                return;
            } else {
                aVar.a().invoke(strA);
                return;
            }
        }
        AEFrontPaymentEngine aEFrontPaymentEngineU = hVar.u();
        if (aEFrontPaymentEngineU == null) {
            aEFrontPaymentEngineU = null;
        }
        AEFrontPaymentEngine aEFrontPaymentEngine = aEFrontPaymentEngineU;
        if (aEFrontPaymentEngine == null || aEFrontPaymentEngine.n()) {
            b(str, placeOrderViewModel.j0(), hVar, pageConfig, null, aVar);
        } else {
            aEFrontPaymentEngine.K(new e(placeOrderViewModel, this, str, hVar, pageConfig, aVar));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.android.placeorder.usecase.SubmitOrderUseCase$fillCardExecute$1] */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.aliexpress.android.placeorder.usecase.SubmitOrderUseCase$fillCardExecute$2] */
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
    public final void d(@NotNull final PlaceOrderViewModel placeOrderViewModel, @NotNull final h hVar, @NotNull final PageConfig pageConfig, @NotNull final String str, @NotNull d80.d dVar, @NotNull final b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "313340272")) {
            iSurgeon.surgeon$dispatch("313340272", new Object[]{this, placeOrderViewModel, hVar, pageConfig, str, dVar, bVar});
            return;
        }
        i.f(placeOrderViewModel, "coordinator");
        i.f(hVar, "sharedStore");
        i.f(pageConfig, "pageConfig");
        dVar.a(new p<String, String, kotlin.l>() { // from class: com.aliexpress.android.placeorder.usecase.SubmitOrderUseCase$fillCardExecute$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public static final class a implements com.aliexpress.module.global.payment.front.f {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public final /* synthetic */ SubmitOrderUseCase a;
                public final /* synthetic */ String b;
                public final /* synthetic */ Map<String, Object> c;
                public final /* synthetic */ h d;
                public final /* synthetic */ PageConfig e;
                public final /* synthetic */ String f;
                public final /* synthetic */ String g;
                public final /* synthetic */ SubmitOrderUseCase.b h;

                public a(SubmitOrderUseCase submitOrderUseCase, String str, Map<String, ? extends Object> map, h hVar, PageConfig pageConfig, String str2, String str3, SubmitOrderUseCase.b bVar) {
                    this.a = submitOrderUseCase;
                    this.b = str;
                    this.c = map;
                    this.d = hVar;
                    this.e = pageConfig;
                    this.f = str2;
                    this.g = str3;
                    this.h = bVar;
                }

                public final void a(@Nullable String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-462952737")) {
                        iSurgeon.surgeon$dispatch("-462952737", new Object[]{this, str});
                    } else {
                        SubmitOrderUseCase.a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
                    }
                }

                public final void b(@NotNull String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "653053426")) {
                        iSurgeon.surgeon$dispatch("653053426", new Object[]{this, str});
                        return;
                    }
                    i.f(str, INoCaptchaComponent.errorCode);
                    l<String, kotlin.l> lVarB = this.h.b();
                    if (str.length() == 0) {
                        str = "unknown";
                    }
                    lVarB.invoke("PAY_INVALID:".concat(str));
                }

                public final void c(@Nullable String str, @Nullable String str2) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-156584215")) {
                        iSurgeon.surgeon$dispatch("-156584215", new Object[]{this, str, str2});
                    } else {
                        com.aliexpress.module.global.payment.front.f.a.a(this, str, str2);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, (String) obj2);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str2, @NotNull String str3) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1326585052")) {
                    iSurgeon2.surgeon$dispatch("-1326585052", new Object[]{this, str2, str3});
                    return;
                }
                i.f(str2, "params");
                i.f(str3, "methodCode");
                hVar.l0(str2);
                hVar.k0(str3);
                if (((Boolean) bVar.a().invoke()).booleanValue()) {
                    return;
                }
                d80.c cVarB = placeOrderViewModel.B(false);
                if (cVarB instanceof d80.c.a) {
                    String strA = ((d80.c.a) cVarB).a();
                    if (i.a(strA, "USER_NOT_AGREE") || i.a(strA, "USER_NOT_AGREE_DIALOG")) {
                        bVar.d().invoke(strA);
                        return;
                    } else {
                        bVar.b().invoke(strA);
                        return;
                    }
                }
                Map<String, Object> mapJ0 = placeOrderViewModel.j0();
                AEFrontPaymentEngine aEFrontPaymentEngineU = hVar.u();
                if (aEFrontPaymentEngineU == null) {
                    aEFrontPaymentEngineU = null;
                }
                if (aEFrontPaymentEngineU == null || aEFrontPaymentEngineU.n()) {
                    SubmitOrderUseCase.a(this, str, mapJ0, hVar, pageConfig, str2, str3, bVar);
                } else {
                    aEFrontPaymentEngineU.K(new a(this, str, mapJ0, hVar, pageConfig, str2, str3, bVar));
                }
            }
        }, new l<String, kotlin.l>() { // from class: com.aliexpress.android.placeorder.usecase.SubmitOrderUseCase$fillCardExecute$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1691816071")) {
                    iSurgeon2.surgeon$dispatch("-1691816071", new Object[]{this, str2});
                    return;
                }
                i.f(str2, INoCaptchaComponent.errorCode);
                l<String, kotlin.l> lVarH = bVar.h();
                if (str2.length() == 0) {
                    str2 = "unknown";
                }
                lVarH.invoke("PAY_INVALID:".concat(str2));
            }
        });
    }
}
