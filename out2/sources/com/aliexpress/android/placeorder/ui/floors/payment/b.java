package com.aliexpress.android.placeorder.ui.floors.payment;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.payment.PaymentFloorData;
import com.aliexpress.android.placeorder.types.payment.PaymentUtParams;
import com.aliexpress.android.placeorder.usecase.SubmitOrderUseCase$fillCardExecute$1;
import com.aliexpress.android.placeorder.usecase.SubmitOrderUseCase$fillCardExecute$2;
import com.aliexpress.android.placeorder.usecase.floors.e;
import com.aliexpress.android.placeorder.viewmodel.i;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.global.payment.front.AECardFormPaymentEngine;
import com.aliexpress.module.global.payment.front.AEFrontPaymentEngine;
import com.taobao.tao.log.TLog;
import d80.h;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.f;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a h = new a();

    @NotNull
    public final kv1.a<Boolean> d;

    @NotNull
    public final PaymentFloorData e;

    @Nullable
    public AEFrontPaymentEngine f;

    @Nullable
    public e g;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Map<String, String> a(@Nullable h hVar, @Nullable Map<String, ? extends Object> map, @NotNull kv1.a<Boolean> aVar) {
            String string;
            String string2;
            Map<String, Object> mapT;
            Object obj;
            Object obj2;
            Map<String, Object> mapT2;
            Object obj3;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-71393708")) {
                return (Map) iSurgeon.surgeon$dispatch("-71393708", new Object[]{this, hVar, map, aVar});
            }
            kotlin.jvm.internal.i.f(aVar, "syncParseEnabled");
            Object obj4 = InitSecurityBridge.BLANK_STRING;
            if (hVar == null || (mapT2 = hVar.t()) == null || (obj3 = mapT2.get("siteType")) == null || (string = obj3.toString()) == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            Pair pair = new Pair("siteType", string);
            if (map != null && (obj2 = map.get("is_choice_checkout")) != null) {
                obj4 = obj2;
            }
            Map mapI = i0.i(new Pair[]{pair, new Pair("is_choice_checkout", obj4)});
            boolean zV = hVar != null ? hVar.v() : false;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("semiDisplay", String.valueOf(zV));
            linkedHashMap.put("syncParse", String.valueOf(zV && ((Boolean) aVar.invoke()).booleanValue()));
            linkedHashMap.put("showConcealRemind", "false");
            if (hVar == null || (mapT = hVar.t()) == null || (obj = mapT.get("saasRegion")) == null || (string2 = obj.toString()) == null) {
                string2 = "aeg";
            }
            linkedHashMap.put("_forceSaas", string2);
            String jSONString = JSON.toJSONString(mapI);
            kotlin.jvm.internal.i.e(jSONString, "toJSONString(trackParams)");
            linkedHashMap.put("utParams", jSONString);
            return linkedHashMap;
        }

        public final void b(@Nullable String str, @Nullable String str2, @Nullable h hVar, @NotNull a80.a aVar, @NotNull PaymentFloorViewModel$createCallback$1$onOpenAddCardPage$1 paymentFloorViewModel$createCallback$1$onOpenAddCardPage$1) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-964096275")) {
                iSurgeon.surgeon$dispatch("-964096275", new Object[]{this, str, str2, hVar, aVar, paymentFloorViewModel$createCallback$1$onOpenAddCardPage$1});
                return;
            }
            kotlin.jvm.internal.i.f(aVar, "cacheManager");
            String strB = hVar != null ? hVar.b() : null;
            if (strB == null) {
                try {
                    TLog.loge("placeOrder", "PaymentFloorViewModel", "onOpenAddCardPage: asyncCacheId is null, skip dispatch");
                    Result.constructor-impl(l.a);
                    return;
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                    return;
                }
            }
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            aVar.h(str, strB);
            if (str2 == null) {
                str2 = InitSecurityBridge.BLANK_STRING;
            }
            paymentFloorViewModel$createCallback$1$onOpenAddCardPage$1.invoke(new e80.c.b(strB, str2));
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.placeorder.ui.floors.payment.b$b, reason: collision with other inner class name */
    public static final class C0076b implements d80.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AECardFormPaymentEngine a;
        public final /* synthetic */ Activity b;

        public C0076b(AECardFormPaymentEngine aECardFormPaymentEngine, Activity activity) {
            this.a = aECardFormPaymentEngine;
            this.b = activity;
        }

        @Override // d80.d
        public final void a(@NotNull SubmitOrderUseCase$fillCardExecute$1 submitOrderUseCase$fillCardExecute$1, @NotNull SubmitOrderUseCase$fillCardExecute$2 submitOrderUseCase$fillCardExecute$2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1301700917")) {
                iSurgeon.surgeon$dispatch("1301700917", new Object[]{this, submitOrderUseCase$fillCardExecute$1, submitOrderUseCase$fillCardExecute$2});
            } else {
                this.a.N(this.b, new c(submitOrderUseCase$fillCardExecute$1, submitOrderUseCase$fillCardExecute$2));
            }
        }
    }

    public b() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(IGalaxyComponent iGalaxyComponent) {
        Object obj;
        super(iGalaxyComponent);
        PaymentFloorViewModel$1 paymentFloorViewModel$1 = new kv1.a<Boolean>() { // from class: com.aliexpress.android.placeorder.ui.floors.payment.PaymentFloorViewModel$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m880invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "35243628") ? (Boolean) iSurgeon.surgeon$dispatch("35243628", new Object[]{this}) : Boolean.valueOf(b80.c.a.d());
            }
        };
        kotlin.jvm.internal.i.f(paymentFloorViewModel$1, "syncParseEnabled");
        this.d = paymentFloorViewModel$1;
        try {
            obj = Result.constructor-impl((PaymentFloorData) JSON.toJavaObject(getData().getFields(), PaymentFloorData.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        PaymentFloorData paymentFloorData = (PaymentFloorData) (Result.isFailure-impl(obj) ? null : obj);
        this.e = paymentFloorData == null ? new PaymentFloorData() : paymentFloorData;
    }

    public static final void a1(b bVar, String str) {
        PaymentUtParams paymentUtParams;
        String str2;
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1328015463")) {
            iSurgeon.surgeon$dispatch("1328015463", new Object[]{bVar, str});
            return;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = bVar.T0();
        f fVarE = gVarT0 != null ? gVarT0.e() : null;
        f fVar = fVarE != null ? fVarE : null;
        if (fVar == null || (paymentUtParams = bVar.e.utParams) == null || (str2 = paymentUtParams.clickName) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = paymentUtParams.args;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (str != null) {
            linkedHashMap.put("current_pay_mtd", str);
        }
        try {
            ke.i.F(fVar.getPage(), str2, linkedHashMap);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i, e80.b
    public final boolean G0(@NotNull e80.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1287626564")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1287626564", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if (aVar instanceof e80.a.C0106a) {
            e80.a.C0106a c0106a = (e80.a.C0106a) aVar;
            Object objA = c0106a.a();
            Intent intent = objA instanceof Intent ? (Intent) objA : null;
            AEFrontPaymentEngine aEFrontPaymentEngine = this.f;
            if (aEFrontPaymentEngine != null) {
                aEFrontPaymentEngine.D(c0106a.b(), c0106a.c(), intent);
            }
        }
        return false;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        final AEFrontPaymentEngine aEFrontPaymentEngine;
        Map<String, String> mapA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1346640947")) {
            iSurgeon.surgeon$dispatch("-1346640947", new Object[]{this, gVar});
            return;
        }
        this.g = new e(getData(), gVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "156770758")) {
            aEFrontPaymentEngine = (AEFrontPaymentEngine) iSurgeon2.surgeon$dispatch("156770758", new Object[]{this});
        } else {
            h hVarU0 = U0();
            AEFrontPaymentEngine aEFrontPaymentEngineU = this.f;
            if (aEFrontPaymentEngineU == null) {
                aEFrontPaymentEngineU = hVarU0 != null ? hVarU0.u() : null;
                if (aEFrontPaymentEngineU == null) {
                    aEFrontPaymentEngineU = null;
                }
                if (aEFrontPaymentEngineU == null) {
                    if (hVarU0 == null || !hVarU0.E()) {
                        aEFrontPaymentEngineU = new AEFrontPaymentEngine();
                        if (hVarU0 != null) {
                            hVarU0.b0(aEFrontPaymentEngineU);
                        }
                    } else {
                        aEFrontPaymentEngineU = new AECardFormPaymentEngine();
                        hVarU0.b0(aEFrontPaymentEngineU);
                    }
                }
            }
            aEFrontPaymentEngine = aEFrontPaymentEngineU;
            this.f = aEFrontPaymentEngine;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1642753097")) {
            iSurgeon3.surgeon$dispatch("1642753097", new Object[]{this});
        } else {
            com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
            f fVarE = gVarT0 != null ? gVarT0.e() : null;
            if (fVarE == null) {
                fVarE = null;
            }
            if (fVarE != null) {
                try {
                    ke.i.D(fVarE.getPage(), "paymentInitWithData");
                    Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
        }
        FragmentActivity activity = gVar.getActivity();
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? activity : null;
        if (fragmentActivity == null) {
            return;
        }
        String str = this.e.paymentInfo;
        if (str == null || w.E(str)) {
            TLog.logw("placeOrder", "Payment", "paymentInfo empty, skip engine init");
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        com.aliexpress.module.global.payment.front.d dVar = InstrumentAPI.support(iSurgeon4, "1367819298") ? (com.aliexpress.module.global.payment.front.d) iSurgeon4.surgeon$dispatch("1367819298", new Object[]{this, aEFrontPaymentEngine}) : new com.aliexpress.module.global.payment.front.d() { // from class: com.aliexpress.android.placeorder.ui.floors.payment.PaymentFloorViewModel$createCallback$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final void E(@Nullable String str2, @Nullable String str3) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-305478463")) {
                    iSurgeon5.surgeon$dispatch("-305478463", new Object[]{this, str2, str3});
                    return;
                }
                b bVar = this.a;
                e eVar = bVar.g;
                if (eVar != null) {
                    eVar.c(aEFrontPaymentEngine, str2, str3);
                }
                b.a1(bVar, str3);
            }

            public final void N(@Nullable String str2) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-1677248558")) {
                    iSurgeon5.surgeon$dispatch("-1677248558", new Object[]{this, str2});
                    return;
                }
                e eVar = this.a.g;
                if (eVar != null) {
                    eVar.b(aEFrontPaymentEngine);
                }
            }

            public final void a0(@Nullable Map<String, String> map) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-1712850668")) {
                    iSurgeon5.surgeon$dispatch("-1712850668", new Object[]{this, map});
                    return;
                }
                e eVar = this.a.g;
                if (eVar != null) {
                    eVar.a(map);
                }
            }

            public final void b0(@Nullable String str2) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "1231475647")) {
                    iSurgeon5.surgeon$dispatch("1231475647", new Object[]{this, str2});
                }
            }

            public final void e0() {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-1851218727")) {
                    iSurgeon5.surgeon$dispatch("-1851218727", new Object[]{this, InitSecurityBridge.BLANK_STRING});
                    return;
                }
                e eVar = this.a.g;
                if (eVar != null) {
                    eVar.d();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v0, types: [com.aliexpress.android.placeorder.ui.floors.payment.PaymentFloorViewModel$createCallback$1$onOpenAddCardPage$1] */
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
            public final void u0(@Nullable String str2, @Nullable String str3) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "1269705509")) {
                    iSurgeon5.surgeon$dispatch("1269705509", new Object[]{this, str2, str3});
                    return;
                }
                b.a aVar = b.h;
                final b bVar = this.a;
                aVar.b(str2, str3, bVar.U0(), a80.a.d.a(), new kv1.l<e80.c, l>() { // from class: com.aliexpress.android.placeorder.ui.floors.payment.PaymentFloorViewModel$createCallback$1$onOpenAddCardPage$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((e80.c) obj);
                        return l.a;
                    }

                    public final void invoke(@NotNull e80.c cVar) {
                        d80.g gVarB;
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "-1610240446")) {
                            iSurgeon6.surgeon$dispatch("-1610240446", new Object[]{this, cVar});
                            return;
                        }
                        kotlin.jvm.internal.i.f(cVar, "event");
                        com.aliexpress.android.placeorder.viewmodel.g gVarT1 = bVar.T0();
                        if (gVarT1 == null || (gVarB = gVarT1.b()) == null) {
                            return;
                        }
                        gVarB.d(cVar);
                    }
                });
            }
        };
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "492505447")) {
            mapA = (Map) iSurgeon5.surgeon$dispatch("492505447", new Object[]{this});
        } else {
            h hVarU1 = U0();
            com.aliexpress.android.placeorder.viewmodel.g gVarT1 = T0();
            mapA = h.a(hVarU1, gVarT1 != null ? gVarT1.d() : null, this.d);
        }
        aEFrontPaymentEngine.y(fragmentActivity, str, dVar, mapA);
    }

    @NotNull
    public final d80.d b1() {
        Activity activity;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "6387131")) {
            return (d80.d) iSurgeon.surgeon$dispatch("6387131", new Object[]{this});
        }
        AECardFormPaymentEngine aECardFormPaymentEngine = this.f;
        AECardFormPaymentEngine aECardFormPaymentEngine2 = aECardFormPaymentEngine instanceof AECardFormPaymentEngine ? aECardFormPaymentEngine : null;
        if (aECardFormPaymentEngine2 == null) {
            return new d80.l();
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
        return (gVarT0 == null || (activity = gVarT0.getActivity()) == null) ? new d80.l() : new C0076b(aECardFormPaymentEngine2, activity);
    }

    @Nullable
    public final AEFrontPaymentEngine c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1452589765") ? (AEFrontPaymentEngine) iSurgeon.surgeon$dispatch("1452589765", new Object[]{this}) : this.f;
    }
}
