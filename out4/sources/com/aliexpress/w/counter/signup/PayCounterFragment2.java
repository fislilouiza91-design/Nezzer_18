package com.aliexpress.w.counter.signup;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.e0;
import com.alibaba.global.payment.sdk.repo.PaymentRepository;
import com.alibaba.global.payment.sdk.util.p;
import com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel;
import com.alibaba.global.payment.ui.fragments.PaymentContainerFragment;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.module.global.payment.AEPaymentBaseFragment2;
import com.aliexpress.module.global.payment.AEPaymentValidateFragment2;
import com.aliexpress.module.global.payment.second.AEPaymentSecondFragment2;
import com.aliexpress.w.counter.CounterActivity;
import com.aliexpress.w.counter.signup.components2.purchaseModeSelector.PurchaseModeSelectorVH;
import com.aliexpress.w.counter.signup.components2.submitBtmButton.SubmitButtonWithCheckVH;
import com.aliexpress.w.counter.signup.model.AsyncRequestEvent;
import com.aliexpress.w.counter.signup.model.SubmitEvent;
import com.taobao.analysis.v3.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.v;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0003\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/aliexpress/w/counter/signup/PayCounterFragment2;", "Lcom/aliexpress/module/global/payment/second/AEPaymentSecondFragment2;", "Lcom/aliexpress/w/library/page/base/d;", "Leg0/e;", "<init>", "()V", "a", "b", "c", "module_counter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPayCounterFragment2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PayCounterFragment2.kt\ncom/aliexpress/w/counter/signup/PayCounterFragment2\n+ 2 KTX.kt\ncom/alibaba/kotlin/utils/KTXKt\n+ 3 FragmentKtx.kt\ncom/aliexpress/android/ktx/arch/FragmentKtxKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,282:1\n28#2:283\n22#3,2:284\n1855#4,2:286\n*S KotlinDebug\n*F\n+ 1 PayCounterFragment2.kt\ncom/aliexpress/w/counter/signup/PayCounterFragment2\n*L\n69#1:283\n163#1:284,2\n203#1:286,2\n*E\n"})
public final class PayCounterFragment2 extends AEPaymentSecondFragment2 implements com.aliexpress.w.library.page.base.d, eg0.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a F = new a();

    @NotNull
    public final LinkedHashMap C = i0.k(new Pair[]{new Pair(CounterActivity.KEY_PURCHASE_MODE, CounterActivity.MODE_PAY)});

    @NotNull
    public final String D = getPage();

    @NotNull
    public final com.aliexpress.w.library.page.base.c E = new com.aliexpress.w.library.page.base.c();

    @SourceDebugExtension({"SMAP\nPayCounterFragment2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PayCounterFragment2.kt\ncom/aliexpress/w/counter/signup/PayCounterFragment2$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,282:1\n1#2:283\n*E\n"})
    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final Fragment a(@NotNull HashMap<String, String> map, @Nullable byte[] bArr, @Nullable Map<String, String> map2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "920596840")) {
                return (Fragment) iSurgeon.surgeon$dispatch("920596840", new Object[]{this, map, bArr, map2});
            }
            i.f(map, "params");
            PayCounterFragment2 payCounterFragment2 = new PayCounterFragment2();
            Bundle bundle = new Bundle();
            bundle.putSerializable("pay_params", map);
            AEPaymentSecondFragment2.a aVar = AEPaymentSecondFragment2.z;
            String strC = aVar.c();
            if (strC != null) {
                bundle.putString("showStepMode", strC);
            }
            String strB = aVar.b();
            if (strB != null) {
                bundle.putString("actionBarTitle", strB);
            }
            payCounterFragment2.setArguments(bundle);
            if (bArr != null) {
                payCounterFragment2.O3(bArr, map2);
            }
            return payCounterFragment2;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/w/counter/signup/PayCounterFragment2$b;", "Lcom/aliexpress/module/global/payment/AEPaymentValidateFragment2;", "Leg0/e;", "<init>", "()V", "a", "module_counter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b extends AEPaymentValidateFragment2 implements eg0.e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final a h = new a();

        @NotNull
        public final com.aliexpress.w.library.page.base.c g = new com.aliexpress.w.library.page.base.c();

        public static final class a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final b a(@Nullable com.alibaba.global.payment.sdk.floorcontainer.e eVar, @Nullable PayCounterFragment2$checkValidateComponent$1$1$fragment$1 payCounterFragment2$checkValidateComponent$1$1$fragment$1) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "197492079")) {
                    return (b) iSurgeon.surgeon$dispatch("197492079", new Object[]{this, eVar, payCounterFragment2$checkValidateComponent$1$1$fragment$1});
                }
                p.e(fk.a.a.x(), (Map) null);
                b bVar = new b();
                bVar.K2(eVar);
                bVar.I2(payCounterFragment2$checkValidateComponent$1$1$fragment$1);
                bVar.setArguments(new Bundle());
                return bVar;
            }
        }

        public final boolean dispatch(@NotNull eg0.a<?> aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1081395644")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1081395644", new Object[]{this, aVar})).booleanValue();
            }
            i.f(aVar, "event");
            if (this.g.dispatch(aVar)) {
                return true;
            }
            return handleEvent(aVar);
        }

        public final boolean handleEvent(@NotNull eg0.a<?> aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1150065282")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1150065282", new Object[]{this, aVar})).booleanValue();
            }
            i.f(aVar, "event");
            if (!(aVar instanceof SubmitEvent)) {
                return this.g.handleEvent(aVar);
            }
            Object obj = ((eg0.a) ((SubmitEvent) aVar)).object;
            i.e(obj, "event.`object`");
            L2((hk.a) obj);
            return true;
        }

        public final void setDispatchHandler(@NotNull eg0.e eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1154520703")) {
                iSurgeon.surgeon$dispatch("1154520703", new Object[]{this, eVar});
            } else {
                this.g.setDispatchHandler(eVar);
            }
        }
    }

    @SourceDebugExtension({"SMAP\nPayCounterFragment2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PayCounterFragment2.kt\ncom/aliexpress/w/counter/signup/PayCounterFragment2$PayCounterViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,282:1\n1855#2,2:283\n*S KotlinDebug\n*F\n+ 1 PayCounterFragment2.kt\ncom/aliexpress/w/counter/signup/PayCounterFragment2$PayCounterViewModel\n*L\n232#1:283,2\n*E\n"})
    public static final class c extends AEPaymentSecondFragment2.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final PayCounterFragment2 C0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull PayCounterFragment2 payCounterFragment2, @Nullable String str, @NotNull e0<Map<String, String>> e0Var, @NotNull PaymentRepository paymentRepository) {
            super(str, e0Var, paymentRepository);
            i.f(payCounterFragment2, "pFrag");
            this.C0 = payCounterFragment2;
        }

        public final void Z0(@Nullable com.alibaba.global.payment.sdk.floorcontainer.e eVar, @Nullable com.alibaba.global.payment.sdk.floorcontainer.e eVar2) {
            List listC;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "937932151")) {
                iSurgeon.surgeon$dispatch("937932151", new Object[]{this, eVar, eVar2});
                return;
            }
            super.Z0(eVar, eVar2);
            if (eVar2 == null || (listC = eVar2.c()) == null) {
                return;
            }
            for (zd1.a aVar : v.t(listC, zd1.a.class)) {
                PayCounterFragment2 payCounterFragment2 = this.C0;
                aVar.setDispatchHandler(payCounterFragment2);
                aVar.S0(payCounterFragment2);
            }
        }
    }

    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AEPaymentSecondFragment2.PageFrom.values().length];
            try {
                iArr[AEPaymentSecondFragment2.PageFrom.SUBPAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AEPaymentSecondFragment2.PageFrom.COMPAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AEPaymentSecondFragment2.PageFrom.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public final void C3(@NotNull ANCAdapterHelper aNCAdapterHelper) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "422994322")) {
            iSurgeon.surgeon$dispatch("422994322", new Object[]{this, aNCAdapterHelper});
            return;
        }
        i.f(aNCAdapterHelper, "vhFactory");
        super/*com.aliexpress.module.global.payment.AEPaymentBaseFragment2*/.C3(aNCAdapterHelper);
        aNCAdapterHelper.n(new PurchaseModeSelectorVH.a(this), P3("purchase_mode_selector"));
        aNCAdapterHelper.n(new SubmitButtonWithCheckVH.a(this, true), P3("submit_btm_button"));
    }

    public final String P3(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "668420904") ? (String) iSurgeon.surgeon$dispatch("668420904", new Object[]{this, "native", str, ""}) : android.taobao.windvane.extra.uc.i.b("native:", str, Constants.Symbol.COLON);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.aliexpress.w.counter.signup.PayCounterFragment2$checkValidateComponent$1$1$fragment$1] */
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
    public final void S2(@NotNull final l<? super Map<String, ? extends Object>, kotlin.l> lVar) {
        FragmentManager supportFragmentManager;
        List listC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-328324133")) {
            iSurgeon.surgeon$dispatch("-328324133", new Object[]{this, lVar});
            return;
        }
        try {
            FragmentActivity context = getContext();
            kotlin.l lVar2 = null;
            FragmentActivity fragmentActivity = context instanceof FragmentActivity ? context : null;
            if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                z3();
                a3();
                b bVarA = b.h.a((com.alibaba.global.payment.sdk.floorcontainer.e) X2().S0().d(), new AEPaymentValidateFragment2.b() { // from class: com.aliexpress.w.counter.signup.PayCounterFragment2$checkValidateComponent$1$1$fragment$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public final void a(@NotNull hk.a aVar, @NotNull Map<String, ? extends Object> map) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1145471448")) {
                            iSurgeon2.surgeon$dispatch("-1145471448", new Object[]{this, aVar, map});
                            return;
                        }
                        i.f(aVar, com.taobao.accs.common.Constants.KEY_MODEL);
                        i.f(map, "collectData");
                        lVar.invoke(map);
                    }

                    public final void onDestroyView() {
                        List listC2;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1164210726")) {
                            iSurgeon2.surgeon$dispatch("-1164210726", new Object[]{this});
                            return;
                        }
                        final PayCounterFragment2 payCounterFragment2 = this;
                        payCounterFragment2.X2().s1().f(payCounterFragment2, new com.alibaba.arch.lifecycle.c(new l<hk.a, kotlin.l>() { // from class: com.aliexpress.w.counter.signup.PayCounterFragment2$checkValidateComponent$1$1$fragment$1$onDestroyView$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((hk.a) obj);
                                return kotlin.l.a;
                            }

                            public final void invoke(@NotNull hk.a aVar) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-296377644")) {
                                    iSurgeon3.surgeon$dispatch("-296377644", new Object[]{this, aVar});
                                } else {
                                    i.f(aVar, "it");
                                    payCounterFragment2.m3(aVar);
                                }
                            }
                        }));
                        com.alibaba.global.payment.sdk.floorcontainer.e eVar = (com.alibaba.global.payment.sdk.floorcontainer.e) payCounterFragment2.X2().S0().d();
                        if (eVar == null || (listC2 = eVar.c()) == null) {
                            return;
                        }
                        Iterator it = v.t(listC2, zd1.a.class).iterator();
                        while (it.hasNext()) {
                            ((zd1.a) it.next()).setDispatchHandler(payCounterFragment2);
                        }
                    }
                });
                X2().s1().l(this);
                com.alibaba.global.payment.sdk.floorcontainer.e eVar = (com.alibaba.global.payment.sdk.floorcontainer.e) X2().S0().d();
                if (eVar != null && (listC = eVar.c()) != null) {
                    Iterator it = v.t(listC, zd1.a.class).iterator();
                    while (it.hasNext()) {
                        ((zd1.a) it.next()).setDispatchHandler(bVarA);
                    }
                }
                bVarA.H2(new SubmitButtonWithCheckVH.a(this, false));
                PaymentContainerFragment paymentContainerFragmentA = PaymentContainerFragment.k.a(bVarA, PaymentContainerFragment.HeightScale.FIX_HEIGHT);
                paymentContainerFragmentA.L2(0.6d);
                paymentContainerFragmentA.show(supportFragmentManager, "AEPaymentValidateFragment");
                lVar2 = kotlin.l.a;
            }
            Result.constructor-impl(lVar2);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @NotNull
    public final String U2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2098514662") ? (String) iSurgeon.surgeon$dispatch("-2098514662", new Object[]{this}) : this.D;
    }

    @Override // com.aliexpress.w.library.page.base.d
    public final f b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "287639610") ? (PayCounterFragment2) iSurgeon.surgeon$dispatch("287639610", new Object[]{this}) : this;
    }

    @Override // com.aliexpress.w.library.page.base.d
    @NotNull
    public final Map<String, Object> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1346021324") ? (Map) iSurgeon.surgeon$dispatch("-1346021324", new Object[]{this}) : this.C;
    }

    public final void d3(@NotNull String str, @Nullable byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1932316468")) {
            iSurgeon.surgeon$dispatch("1932316468", new Object[]{this, bArr, str});
            return;
        }
        i.f(str, "methodCode");
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null && fragmentManager.B("AEPaymentSecondFragment_SubPage") == null) {
            Fragment fragmentA = F.a(V2(), bArr, i0.i(new Pair[]{new Pair("methodCode", str), new Pair("bizScene", "payment")}));
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(fragmentManager);
            bVar.k(2130772118, 2130772119, 2130772117, 2130772120);
            bVar.h(this);
            bVar.g(2131362901, fragmentA, "AEPaymentSecondFragment_SubPage", 1);
            bVar.d("AEPaymentSecondFragment_SubPage");
            bVar.o(false);
        }
    }

    public final boolean dispatch(@NotNull eg0.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "801375994")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("801375994", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "event");
        if (this.E.dispatch(aVar)) {
            return true;
        }
        return handleEvent(aVar);
    }

    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1442037906")) {
            return (Map) iSurgeon.surgeon$dispatch("-1442037906", new Object[]{this});
        }
        Map<String, String> kvMap = super/*com.aliexpress.module.global.payment.AEPaymentBaseFragment2*/.getKvMap();
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("source") : null;
        if (string == null) {
            string = "";
        }
        kvMap.put("source", string);
        return kvMap;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1637418001") ? (String) iSurgeon.surgeon$dispatch("-1637418001", new Object[]{this}) : "prime_cashier";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-68275895") ? (String) iSurgeon.surgeon$dispatch("-68275895", new Object[]{this}) : getPage();
    }

    public final void h3() {
        com.alibaba.global.payment.sdk.floorcontainer.c cVar = com.alibaba.global.payment.sdk.floorcontainer.c.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1372247958")) {
            iSurgeon.surgeon$dispatch("1372247958", new Object[]{this, cVar});
            return;
        }
        super/*com.aliexpress.module.global.payment.AEPaymentBaseFragment2*/.h3();
        com.aliexpress.w.counter.signup.components2.purchaseModeSelector.a.C0012a c0012a = new com.aliexpress.w.counter.signup.components2.purchaseModeSelector.a.C0012a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        cVar.c("purchase_mode_selector", InstrumentAPI.support(iSurgeon2, "-1168819335") ? (com.aliexpress.w.counter.signup.a) iSurgeon2.surgeon$dispatch("-1168819335", new Object[]{this, c0012a}) : new com.aliexpress.w.counter.signup.a(c0012a));
        com.aliexpress.w.counter.signup.components2.submitBtmButton.c.a aVar = new com.aliexpress.w.counter.signup.components2.submitBtmButton.c.a();
        ISurgeon iSurgeon3 = $surgeonFlag;
        cVar.c("submit_btm_button", InstrumentAPI.support(iSurgeon3, "-1168819335") ? (com.aliexpress.w.counter.signup.a) iSurgeon3.surgeon$dispatch("-1168819335", new Object[]{this, aVar}) : new com.aliexpress.w.counter.signup.a(aVar));
    }

    public final boolean handleEvent(@NotNull eg0.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-88839036")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-88839036", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "event");
        if (aVar instanceof SubmitEvent) {
            Object obj = ((eg0.a) ((SubmitEvent) aVar)).object;
            i.e(obj, "event.`object`");
            m3((hk.a) obj);
            return true;
        }
        if (!(aVar instanceof AsyncRequestEvent)) {
            return this.E.handleEvent(aVar);
        }
        Object obj2 = ((eg0.a) ((AsyncRequestEvent) aVar)).object;
        i.e(obj2, "event.`object`");
        P2((hk.a) obj2);
        return true;
    }

    public final void setDispatchHandler(@NotNull eg0.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1356035457")) {
            iSurgeon.surgeon$dispatch("1356035457", new Object[]{this, eVar});
        } else {
            this.E.setDispatchHandler(eVar);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final PaymentPageViewModel w3() throws NoWhenBranchMatchedException {
        PaymentRepository aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "186377303")) {
            return (PaymentPageViewModel) iSurgeon.surgeon$dispatch("186377303", new Object[]{this});
        }
        int i = d.a[L3().ordinal()];
        if (i == 1) {
            aVar = new com.alibaba.global.payment.sdk.repo.a(getContext(), new AEPaymentBaseFragment2.a(), M3(), N3());
        } else if (i == 2) {
            aVar = new com.alibaba.global.payment.sdk.repo.a(getContext(), new AEPaymentBaseFragment2.a(), M3(), (Map) null);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            aVar = new PaymentRepository(getContext(), new AEPaymentBaseFragment2.a(), (Map) null);
        }
        String strC = AEPaymentSecondFragment2.z.c();
        HashMap mapV2 = V2();
        e0 e0Var = new e0();
        if (mapV2 != null) {
            e0Var.m(mapV2);
        }
        return new c(this, strC, e0Var, aVar);
    }
}
