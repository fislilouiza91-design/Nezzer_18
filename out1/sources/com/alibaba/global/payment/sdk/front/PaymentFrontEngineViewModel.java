package com.alibaba.global.payment.sdk.front;

import android.content.Context;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.f0;
import androidx.p002lifecycle.u0;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.model.e;
import com.alibaba.global.payment.sdk.util.Transformations;
import com.alibaba.global.payment.sdk.viewmodel.base.page.BasePageViewModel;
import com.alibaba.global.payment.sdk.viewmodel.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.front.AEFrontPaymentEngine;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.collections.v;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/global/payment/sdk/front/PaymentFrontEngineViewModel;", "Lcom/alibaba/global/payment/sdk/front/BaseFrontListViewModel;", "<init>", "()V", "global-payment-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentFrontEngineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentFrontEngineViewModel.kt\ncom/alibaba/global/payment/sdk/front/PaymentFrontEngineViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"})
public class PaymentFrontEngineViewModel extends BaseFrontListViewModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public String f11097r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<c>> f11098s = new C0250e0<>();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<c>> f11099t = new C0250e0<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> f11100u = new C0250e0<>();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> f11101v = new C0250e0<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final d0<b> f11102w = new d0<>();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<l<Map<String, ? extends Object>, kotlin.l>>> f11103x = new C0250e0<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f11104y = new LinkedHashMap();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public final LiveData<List<hk.a>> f11105z = Transformations.a(X0(), new l<e, List<hk.a>>() { // from class: com.alibaba.global.payment.sdk.front.PaymentFrontEngineViewModel$sdkList$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final List<hk.a> invoke(@Nullable e eVar) {
            List<hk.a> listM;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "557479918")) {
                return (List) iSurgeon.surgeon$dispatch("557479918", new Object[]{this, eVar});
            }
            return (eVar == null || (listM = eVar.m()) == null) ? EmptyList.INSTANCE : listM;
        }
    });

    @NotNull
    public final LiveData<List<hk.a>> A = Transformations.a(X0(), new l<e, List<hk.a>>() { // from class: com.alibaba.global.payment.sdk.front.PaymentFrontEngineViewModel$inlineFloors$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final List<hk.a> invoke(@Nullable e eVar) {
            List<hk.a> listI;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2073453702")) {
                return (List) iSurgeon.surgeon$dispatch("-2073453702", new Object[]{this, eVar});
            }
            return (eVar == null || (listI = eVar.i()) == null) ? EmptyList.INSTANCE : listI;
        }
    });

    @NotNull
    public final d0 B = u0.d(X0(), new l<e, LiveData<com.alibaba.arch.lifecycle.b<hk.a>>>() { // from class: com.alibaba.global.payment.sdk.front.PaymentFrontEngineViewModel$ddcEvent$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> invoke(e eVar) {
            List<hk.a> listC;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1043893690")) {
                return (LiveData) iSurgeon.surgeon$dispatch("-1043893690", new Object[]{this, eVar});
            }
            if (eVar == null || (listC = eVar.c()) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listC) {
                if (obj instanceof com.alibaba.global.payment.sdk.viewmodel.c) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(s.m(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((com.alibaba.global.payment.sdk.viewmodel.c) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).W());
            }
            int size = arrayList2.size();
            if (size == 0) {
                return null;
            }
            if (size == 1) {
                return (LiveData) arrayList2.get(0);
            }
            final d0 d0Var = new d0();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends hk.a>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.front.PaymentFrontEngineViewModel$ddcEvent$1$invoke$$inlined$mergeEvent$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((com.alibaba.arch.lifecycle.b<? extends hk.a>) obj2);
                        return kotlin.l.a;
                    }

                    public final void invoke(com.alibaba.arch.lifecycle.b<? extends hk.a> bVar) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1648041648")) {
                            iSurgeon2.surgeon$dispatch("1648041648", new Object[]{this, bVar});
                        } else {
                            d0Var.m(bVar);
                        }
                    }
                }));
            }
            return d0Var;
        }
    });

    public static final /* synthetic */ class a implements f0, f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PaymentFrontEngineViewModel$renderData$1$1 f11106a;

        public a(PaymentFrontEngineViewModel$renderData$1$1 paymentFrontEngineViewModel$renderData$1$1) {
            this.f11106a = paymentFrontEngineViewModel$renderData$1$1;
        }

        @NotNull
        public final kotlin.c<?> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "983279700") ? (kotlin.c) iSurgeon.surgeon$dispatch("983279700", new Object[]{this}) : this.f11106a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "344891663")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("344891663", new Object[]{this, obj})).booleanValue();
            }
            if ((obj instanceof f0) && (obj instanceof f)) {
                return i.a(b(), ((f) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-700149050") ? ((Integer) iSurgeon.surgeon$dispatch("-700149050", new Object[]{this})).intValue() : b().hashCode();
        }

        @Override // androidx.p002lifecycle.f0
        public final /* synthetic */ void onChanged(Object obj) {
            invoke(obj);
        }
    }

    public static final void c1(PaymentFrontEngineViewModel paymentFrontEngineViewModel, PaymentFrontEngineViewModel$submitValidateResult$1.AnonymousClass1 anonymousClass1, l lVar) {
        Object it;
        paymentFrontEngineViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1304053968")) {
            iSurgeon.surgeon$dispatch("-1304053968", new Object[]{paymentFrontEngineViewModel, anonymousClass1, lVar});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<hk.a> listD = paymentFrontEngineViewModel.f11105z.d();
        if (listD == null || (it = listD.iterator()) == null) {
            return;
        }
        BasePageViewModel.f11180a.a(it, linkedHashMap, anonymousClass1, lVar);
    }

    public final void A1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2086765959")) {
            iSurgeon.surgeon$dispatch("-2086765959", new Object[]{this, str});
            return;
        }
        C0250e0<com.alibaba.arch.lifecycle.b<c>> c0250e0 = this.f11098s;
        if (str == null) {
            c0250e0.j(new com.alibaba.arch.lifecycle.b<>(null));
        } else {
            c0250e0.j(new com.alibaba.arch.lifecycle.b<>(new c(str, null)));
        }
    }

    public final void B1(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-925964948")) {
            iSurgeon.surgeon$dispatch("-925964948", new Object[]{this, str, str2});
        } else {
            this.f11098s.j(new com.alibaba.arch.lifecycle.b<>(new c(str, str2)));
        }
    }

    public final void C1(@NotNull final b bVar, @NotNull final AEFrontPaymentEngine.collectValidateSdkResult.successAction.1 r10, @NotNull final AEFrontPaymentEngine.collectValidateSdkResult.errorAction.1 r11) {
        List<hk.a> listO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1021295176")) {
            iSurgeon.surgeon$dispatch("-1021295176", new Object[]{this, bVar, r10, r11});
            return;
        }
        i.f(r11, "errorAction");
        l<Map<String, ? extends Object>, kotlin.l> lVar = new l<Map<String, ? extends Object>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.front.PaymentFrontEngineViewModel$submitValidateResult$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends Object>) obj);
                return kotlin.l.a;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.alibaba.global.payment.sdk.front.PaymentFrontEngineViewModel$submitValidateResult$1$1] */
            public final void invoke(@NotNull Map<String, ? extends Object> map) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1979560925")) {
                    iSurgeon2.surgeon$dispatch("-1979560925", new Object[]{this, map});
                    return;
                }
                i.f(map, "validateCollectData");
                final PaymentFrontEngineViewModel paymentFrontEngineViewModel = this.this$0;
                final hk.a aVar = bVar;
                final l<String, kotlin.l> lVar2 = r10;
                PaymentFrontEngineViewModel.c1(paymentFrontEngineViewModel, new l<Map<String, ? extends Object>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.front.PaymentFrontEngineViewModel$submitValidateResult$1.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Map<String, ? extends Object>) obj);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull Map<String, ? extends Object> map2) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1443966992")) {
                            iSurgeon3.surgeon$dispatch("-1443966992", new Object[]{this, map2});
                            return;
                        }
                        i.f(map2, "sdkCollectData");
                        com.alibaba.global.payment.sdk.front.repo.b bVarV0 = paymentFrontEngineViewModel.V0();
                        String strG = bVarV0 != null ? bVarV0.g(aVar) : null;
                        paymentFrontEngineViewModel.n1().j(new com.alibaba.arch.lifecycle.b<>(strG));
                        lVar2.invoke(strG);
                    }
                }, r11);
            }
        };
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-367181063")) {
            iSurgeon2.surgeon$dispatch("-367181063", new Object[]{this, lVar});
            return;
        }
        e eVarD = X0().d();
        if (eVarD == null || (listO = eVarD.o()) == null || !(!listO.isEmpty())) {
            lVar.invoke(new LinkedHashMap());
        } else {
            this.f11103x.j(new com.alibaba.arch.lifecycle.b<>(lVar));
        }
    }

    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> W() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "661939483") ? (LiveData) iSurgeon.surgeon$dispatch("661939483", new Object[]{this}) : this.B;
    }

    @Nullable
    public final LiveData<com.alibaba.arch.i<Pair<e, byte[]>>> d1(@Nullable Context context, @Nullable String str) {
        com.alibaba.global.payment.sdk.front.repo.b bVarV0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "284116693")) {
            return (LiveData) iSurgeon.surgeon$dispatch("284116693", new Object[]{this, context, str});
        }
        d0<b> d0Var = this.f11102w;
        b bVarD = d0Var.d();
        f0(context, bVarD != null ? bVarD.e1() : null);
        b bVarD2 = d0Var.d();
        if (bVarD2 == null || (bVarV0 = V0()) == null) {
            return null;
        }
        IDMComponent iDMComponentC1 = bVarD2.c1();
        if (iDMComponentC1 != null) {
            iDMComponentC1.writeFields("isSubmit", Boolean.TRUE);
        }
        IDMComponent iDMComponentC2 = bVarD2.c1();
        if (iDMComponentC2 != null) {
            iDMComponentC2.writeFields("cashierOrderToken", str);
        }
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("ultronVersion", "3.0")});
        linkedHashMapK.putAll(i1());
        return bVarV0.f(bVarD2, linkedHashMapK);
    }

    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2140731018") ? (C0250e0) iSurgeon.surgeon$dispatch("2140731018", new Object[]{this}) : this.f11100u;
    }

    @NotNull
    public final d0<b> f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1512289356") ? (d0) iSurgeon.surgeon$dispatch("-1512289356", new Object[]{this}) : this.f11102w;
    }

    @NotNull
    public final LiveData<List<hk.a>> g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1924683794") ? (LiveData) iSurgeon.surgeon$dispatch("1924683794", new Object[]{this}) : this.A;
    }

    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<c>> h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2108550442") ? (C0250e0) iSurgeon.surgeon$dispatch("-2108550442", new Object[]{this}) : this.f11099t;
    }

    @NotNull
    public final Map<String, String> i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "345889168") ? (Map) iSurgeon.surgeon$dispatch("345889168", new Object[]{this}) : this.f11104y;
    }

    @NotNull
    public final LiveData<List<hk.a>> j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1173592576") ? (LiveData) iSurgeon.surgeon$dispatch("-1173592576", new Object[]{this}) : this.f11105z;
    }

    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<c>> m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "824537064") ? (C0250e0) iSurgeon.surgeon$dispatch("824537064", new Object[]{this}) : this.f11098s;
    }

    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1884066171") ? (C0250e0) iSurgeon.surgeon$dispatch("1884066171", new Object[]{this}) : this.f11101v;
    }

    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<l<Map<String, ? extends Object>, kotlin.l>>> o1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1688055622") ? (C0250e0) iSurgeon.surgeon$dispatch("-1688055622", new Object[]{this}) : this.f11103x;
    }

    public final boolean p1() {
        List<hk.a> listM;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-780453706")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-780453706", new Object[]{this})).booleanValue();
        }
        e eVarY0 = Y0();
        return (eVarY0 == null || (listM = eVarY0.m()) == null || !(listM.isEmpty() ^ true)) ? false : true;
    }

    public final boolean q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "381953092")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("381953092", new Object[]{this})).booleanValue();
        }
        d0<b> d0Var = this.f11102w;
        if (d0Var.d() != null) {
            b bVarD = d0Var.d();
            String strI1 = bVarD != null ? bVarD.i1() : null;
            if (strI1 != null && !w.E(strI1)) {
                return true;
            }
        }
        return false;
    }

    public final boolean r1() {
        List<hk.a> listO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1020321460")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1020321460", new Object[]{this})).booleanValue();
        }
        e eVarY0 = Y0();
        return (eVarY0 == null || (listO = eVarY0.o()) == null || !(listO.isEmpty() ^ true)) ? false : true;
    }

    public final boolean s1() {
        IDMComponent iDMComponentL;
        JSONObject fields;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "317848141")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("317848141", new Object[]{this})).booleanValue();
        }
        e eVarY0 = Y0();
        return i.a((eVarY0 == null || (iDMComponentL = eVarY0.l()) == null || (fields = iDMComponentL.getFields()) == null) ? null : fields.getString("cashierPageMode"), "halfScreen");
    }

    public final boolean t1() {
        IDMComponent iDMComponentL;
        JSONObject fields;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-186338949")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-186338949", new Object[]{this})).booleanValue();
        }
        e eVarY0 = Y0();
        return i.a((eVarY0 == null || (iDMComponentL = eVarY0.l()) == null || (fields = iDMComponentL.getFields()) == null) ? null : fields.getString("checkoutThenPayV2"), "true");
    }

    public final void u1() {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379627781")) {
            iSurgeon.surgeon$dispatch("-1379627781", new Object[]{this});
            return;
        }
        try {
            String str = this.f11097r;
            if (str != null) {
                y1(str);
                lVar = kotlin.l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    public final void v1(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1253809942")) {
            iSurgeon.surgeon$dispatch("1253809942", new Object[]{this, str, str2});
        } else {
            this.f11099t.j(new com.alibaba.arch.lifecycle.b<>(new c(str, str2)));
        }
    }

    public final void x1(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1659798845")) {
            iSurgeon.surgeon$dispatch("-1659798845", new Object[]{this, map});
            return;
        }
        LinkedHashMap linkedHashMap = this.f11104y;
        if (map == null) {
            linkedHashMap.clear();
        } else {
            linkedHashMap.putAll(map);
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.alibaba.global.payment.sdk.front.PaymentFrontEngineViewModel$renderData$1$1] */
    public final void y1(@Nullable final String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1468772444")) {
            iSurgeon.surgeon$dispatch("1468772444", new Object[]{this, str});
            return;
        }
        JSONObject object = JSON.parseObject(str);
        try {
            String str2 = i1().get("syncParse");
            obj = Result.constructor-impl(str2 != null ? Boolean.valueOf(Boolean.parseBoolean(str2)) : null);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Boolean bool = (Boolean) (Result.isFailure-impl(obj) ? null : obj);
        final com.alibaba.global.payment.sdk.front.repo.b bVarV0 = V0();
        if (bVarV0 != null) {
            final l<com.alibaba.arch.i<? extends e>, kotlin.l> lVar = new l<com.alibaba.arch.i<? extends e>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.front.PaymentFrontEngineViewModel$renderData$1$onRenderData$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((com.alibaba.arch.i<e>) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable com.alibaba.arch.i<e> iVar) {
                    e eVar;
                    List<hk.a> listI;
                    e eVar2;
                    List<hk.a> listI2;
                    Object obj2;
                    JSONObject fields;
                    e eVar3;
                    JSONObject jSONObjectJ;
                    String string;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "819111392")) {
                        iSurgeon2.surgeon$dispatch("819111392", new Object[]{this, iVar});
                        return;
                    }
                    if (iVar != null && (eVar3 = iVar.f9330b) != null && (jSONObjectJ = eVar3.j()) != null && (string = jSONObjectJ.getString("x-ali-ab")) != null) {
                        vf0.c.d().c(string);
                    }
                    if (iVar != null && (eVar2 = iVar.f9330b) != null && (listI2 = eVar2.i()) != null) {
                        ArrayList<b> arrayListT = v.t(listI2, b.class);
                        PaymentFrontEngineViewModel paymentFrontEngineViewModel = this;
                        for (b bVar : arrayListT) {
                            IDMComponent iDMComponentC1 = bVar.c1();
                            String string2 = (iDMComponentC1 == null || (fields = iDMComponentC1.getFields()) == null) ? null : fields.getString("selectedMethodType");
                            String strZ0 = bVar.Z0();
                            if (strZ0 != null && "link".equals(string2)) {
                                bVar.s1(paymentFrontEngineViewModel.P0(strZ0));
                            }
                            try {
                                String str3 = paymentFrontEngineViewModel.i1().get("semiDisplay");
                                obj2 = Result.constructor-impl(str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : null);
                            } catch (Throwable th3) {
                                obj2 = Result.constructor-impl(g.a(th3));
                            }
                            if (Result.isFailure-impl(obj2)) {
                                obj2 = null;
                            }
                            Boolean bool2 = (Boolean) obj2;
                            bVar.t1(bool2 != null ? bool2.booleanValue() : false);
                        }
                    }
                    b bVar2 = (iVar == null || (eVar = iVar.f9330b) == null || (listI = eVar.i()) == null) ? null : (b) y.I(v.t(listI, b.class));
                    if (bVar2 != null) {
                        this.e1().j(new com.alibaba.arch.lifecycle.b<>(bVarV0.g(bVar2)));
                    }
                    PaymentFrontEngineViewModel paymentFrontEngineViewModel2 = this;
                    paymentFrontEngineViewModel2.f11097r = str;
                    paymentFrontEngineViewModel2.X0().m(iVar != null ? iVar.f9330b : null);
                    this.f1().m(bVar2);
                }
            };
            if (i.a(bool, Boolean.TRUE)) {
                i.e(object, AHEScrollableLayout.MSG_PROPERTY_data);
                lVar.invoke(bVarV0.k(object));
            } else {
                d0<b> d0Var = this.f11102w;
                i.e(object, AHEScrollableLayout.MSG_PROPERTY_data);
                d0Var.n(bVarV0.j(object), new a(new l<com.alibaba.arch.i<? extends e>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.front.PaymentFrontEngineViewModel$renderData$1$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((com.alibaba.arch.i<e>) obj2);
                        return kotlin.l.a;
                    }

                    public final void invoke(com.alibaba.arch.i<e> iVar) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "422689275")) {
                            iSurgeon2.surgeon$dispatch("422689275", new Object[]{this, iVar});
                        } else {
                            lVar.invoke(iVar);
                        }
                    }
                }));
            }
        }
    }

    @Nullable
    public final String z1() {
        JSONObject jSONObjectJ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "283005204")) {
            return (String) iSurgeon.surgeon$dispatch("283005204", new Object[]{this});
        }
        e eVarY0 = Y0();
        if (eVarY0 == null || (jSONObjectJ = eVarY0.j()) == null) {
            return null;
        }
        return jSONObjectJ.getString("skipIfNoPayMethod");
    }
}
