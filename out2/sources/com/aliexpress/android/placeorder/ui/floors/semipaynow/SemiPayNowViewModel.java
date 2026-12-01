package com.aliexpress.android.placeorder.ui.floors.semipaynow;

import androidx.lifecycle.e0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.types.ordertotal.DialogData;
import com.aliexpress.android.placeorder.usecase.floors.n;
import com.aliexpress.android.placeorder.viewmodel.i;
import com.aliexpress.module.global.payment.front.AEFrontPaymentEngine;
import d80.h;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SemiPayNowViewModel extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final f80.b d;

    @NotNull
    public final SemiPayNowViewModel$selectedMethodProvider$1 e;

    @NotNull
    public final SemiPayNowViewModel$checkoutThenPayProvider$1 f;
    public boolean g;
    public boolean h;

    @NotNull
    public final e0<a> i;

    /* JADX WARN: Type inference failed for: r2v2, types: [com.aliexpress.android.placeorder.ui.floors.semipaynow.SemiPayNowViewModel$selectedMethodProvider$1] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.aliexpress.android.placeorder.ui.floors.semipaynow.SemiPayNowViewModel$checkoutThenPayProvider$1] */
    public SemiPayNowViewModel(@NotNull IGalaxyComponent iGalaxyComponent) {
        super(iGalaxyComponent);
        this.d = f80.b.e.a(iGalaxyComponent);
        this.e = new kv1.a<String>() { // from class: com.aliexpress.android.placeorder.ui.floors.semipaynow.SemiPayNowViewModel$selectedMethodProvider$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            public final String invoke() {
                Object obj;
                AEFrontPaymentEngine aEFrontPaymentEngineU;
                com.alibaba.global.payment.sdk.front.b bVarO;
                String strI1;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1269367446")) {
                    return (String) iSurgeon.surgeon$dispatch("1269367446", new Object[]{this});
                }
                try {
                    h hVarU0 = this.this$0.U0();
                    obj = Result.constructor-impl((hVarU0 == null || (aEFrontPaymentEngineU = hVarU0.u()) == null || (bVarO = aEFrontPaymentEngineU.o()) == null || (strI1 = bVarO.i1()) == null) ? null : strI1.toString());
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
                return (String) (Result.isFailure-impl(obj) ? null : obj);
            }
        };
        this.f = new kv1.a<Boolean>() { // from class: com.aliexpress.android.placeorder.ui.floors.semipaynow.SemiPayNowViewModel$checkoutThenPayProvider$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m886invoke() {
                Object obj;
                AEFrontPaymentEngine aEFrontPaymentEngineU;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-53291602")) {
                    return (Boolean) iSurgeon.surgeon$dispatch("-53291602", new Object[]{this});
                }
                try {
                    h hVarU0 = this.this$0.U0();
                    obj = Result.constructor-impl((hVarU0 == null || (aEFrontPaymentEngineU = hVarU0.u()) == null) ? null : Boolean.valueOf(aEFrontPaymentEngineU.n()));
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
                Boolean bool = (Boolean) (Result.isFailure-impl(obj) ? null : obj);
                return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
            }
        };
        this.i = new e0<>(d1());
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i, e80.b
    public final boolean G0(@NotNull e80.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "501804840")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("501804840", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        boolean z = aVar instanceof e80.a.h ? true : aVar instanceof e80.a.g;
        e0<a> e0Var = this.i;
        if (z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1454245956")) {
                iSurgeon2.surgeon$dispatch("1454245956", new Object[]{this});
            } else {
                e0Var.j(d1());
            }
        } else if (aVar instanceof e80.a.d) {
            this.g = true;
        } else if (aVar instanceof e80.a.n) {
            this.h = ((e80.a.n) aVar).a();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1454245956")) {
                iSurgeon3.surgeon$dispatch("1454245956", new Object[]{this});
            } else {
                e0Var.j(d1());
            }
        }
        return false;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final Map<String, Object> N0() {
        String strP;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-948768221")) {
            return (Map) iSurgeon.surgeon$dispatch("-948768221", new Object[]{this});
        }
        h hVarU0 = U0();
        return (hVarU0 == null || (strP = hVarU0.p()) == null) ? i0.e() : com.alibaba.global.payment.cards.d.a("paymentOption", strP);
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "628827361")) {
            iSurgeon.surgeon$dispatch("628827361", new Object[]{this, gVar});
        } else {
            this.h = gVar.a().H();
            this.i.m(d1());
        }
    }

    @Nullable
    public final DialogData a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1755444718")) {
            return (DialogData) iSurgeon.surgeon$dispatch("-1755444718", new Object[]{this});
        }
        h hVarU0 = U0();
        if (hVarU0 == null) {
            return null;
        }
        DialogData dialogDataR = hVarU0.r();
        hVarU0.Z(null);
        return dialogDataR;
    }

    @NotNull
    public final e0<a> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1080594101") ? (e0) iSurgeon.surgeon$dispatch("1080594101", new Object[]{this}) : this.i;
    }

    public final void c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2059878207")) {
            iSurgeon.surgeon$dispatch("-2059878207", new Object[]{this});
        } else {
            if (this.g) {
                return;
            }
            a aVar = (a) this.i.d();
            if (aVar != null ? aVar.a() : false) {
                O0(new e80.c.i(getData()));
            }
        }
    }

    public final a d1() {
        PageConfig pageConfigC;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1753152678")) {
            return (a) iSurgeon.surgeon$dispatch("-1753152678", new Object[]{this});
        }
        n nVar = n.a;
        String str = (String) invoke();
        boolean zBooleanValue = ((Boolean) invoke()).booleanValue();
        f80.b bVar = this.d;
        String strB = nVar.b(str, bVar.b(), bVar.c(), zBooleanValue);
        if (bVar.a() && !this.h) {
            z = true;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
        return new a(strB, z, nVar.a((gVarT0 == null || (pageConfigC = gVarT0.c()) == null) ? null : pageConfigC.getCustomType()));
    }
}
