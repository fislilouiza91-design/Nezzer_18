package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.global.payment.front.AEFrontPaymentEngine;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a c = new a();

    @NotNull
    public final IGalaxyComponent a;

    @NotNull
    public final com.aliexpress.android.placeorder.viewmodel.g b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final e80.c.e a(@Nullable Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "63326406")) {
                return (e80.c.e) iSurgeon.surgeon$dispatch("63326406", new Object[]{this, map});
            }
            String str = map != null ? map.get("addressInfo") : null;
            if (str == null || str.length() == 0) {
                return null;
            }
            return new e80.c.e(str, map.get("fastPaymentData"), map.get("paymentSdkSubmitData"));
        }
    }

    public e(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
        this.a = iGalaxyComponent;
        this.b = gVar;
    }

    public final void a(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "841945474")) {
            iSurgeon.surgeon$dispatch("841945474", new Object[]{this, map});
            return;
        }
        e80.c.e eVarA = c.a(map);
        if (eVarA == null) {
            return;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVar = this.b;
        d80.h hVarA = gVar.a();
        hVarA.R(eVarA.b());
        hVarA.Y(eVarA.c());
        gVar.b().d(eVarA);
    }

    public final void b(@NotNull AEFrontPaymentEngine aEFrontPaymentEngine) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1752597943")) {
            iSurgeon.surgeon$dispatch("1752597943", new Object[]{this, aEFrontPaymentEngine});
            return;
        }
        kotlin.jvm.internal.i.f(aEFrontPaymentEngine, "engine");
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1294840072");
        com.aliexpress.android.placeorder.viewmodel.g gVar = this.b;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("1294840072", new Object[]{this, aEFrontPaymentEngine});
        } else {
            d80.h hVarA = gVar.a();
            hVarA.T(aEFrontPaymentEngine.t());
            com.alibaba.global.payment.sdk.front.b bVarO = aEFrontPaymentEngine.o();
            hVarA.X(bVarO != null ? bVarO.i1() : null);
        }
        gVar.b().d(e80.c.g.a);
    }

    public final void c(@NotNull AEFrontPaymentEngine aEFrontPaymentEngine, @Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2006569687")) {
            iSurgeon.surgeon$dispatch("2006569687", new Object[]{this, aEFrontPaymentEngine, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(aEFrontPaymentEngine, "engine");
        com.aliexpress.android.placeorder.viewmodel.g gVar = this.b;
        d80.h hVarA = gVar.a();
        hVarA.T(str);
        com.alibaba.global.payment.sdk.front.b bVarO = aEFrontPaymentEngine.o();
        hVarA.X(bVarO != null ? bVarO.i1() : null);
        gVar.b().a(e80.a.g.a);
        IGalaxyComponent iGalaxyComponent = this.a;
        iGalaxyComponent.record();
        iGalaxyComponent.writeFields("methodCode", str2);
        gVar.b().d(new e80.c.a(new f90.a(iGalaxyComponent, "payment.selected")));
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1251044846")) {
            iSurgeon.surgeon$dispatch("-1251044846", new Object[]{this, InitSecurityBridge.BLANK_STRING});
        } else {
            this.b.b().d(new e80.c.h());
        }
    }
}
