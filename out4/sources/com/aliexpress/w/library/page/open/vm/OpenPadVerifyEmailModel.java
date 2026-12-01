package com.aliexpress.w.library.page.open.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.bean.SmsResp;
import com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class OpenPadVerifyEmailModel extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final OpenWalletVerifyEmailRepository a;

    @NotNull
    public final e0<Map<String, String>> b;

    @NotNull
    public final e0<Map<String, String>> c;

    @NotNull
    public final d0 d;

    @NotNull
    public final d0 e;

    @NotNull
    public final d0 f;

    public OpenPadVerifyEmailModel(@NotNull OpenWalletVerifyEmailRepository openWalletVerifyEmailRepository) {
        this.a = openWalletVerifyEmailRepository;
        e0<Map<String, String>> e0Var = new e0<>();
        this.b = e0Var;
        e0<Map<String, String>> e0Var2 = new e0<>();
        this.c = e0Var2;
        d0 d0VarC = u0.c(e0Var2, new h1.a() { // from class: com.aliexpress.w.library.page.open.vm.f
            public final Object apply(Object obj) {
                return OpenPadVerifyEmailModel.N0(this.a, (Map) obj);
            }
        });
        this.d = d0VarC;
        d0 d0VarC2 = u0.c(e0Var, new h1.a() { // from class: com.aliexpress.w.library.page.open.vm.g
            public final Object apply(Object obj) {
                return OpenPadVerifyEmailModel.S0(this.a, (Map) obj);
            }
        });
        this.e = d0VarC2;
        final d0 d0Var = new d0();
        d0Var.n(d0VarC2, new com.aliexpress.adc.ui.impl.page.a(new kv1.l<com.alibaba.arch.i<? extends OpenWalletData>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.vm.OpenPadVerifyEmailModel$loadingState$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((com.alibaba.arch.i<OpenWalletData>) obj);
                return kotlin.l.a;
            }

            public final void invoke(com.alibaba.arch.i<OpenWalletData> iVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-667004052")) {
                    iSurgeon.surgeon$dispatch("-667004052", new Object[]{this, iVar});
                } else {
                    d0Var.m(iVar.a);
                }
            }
        }, 3));
        d0Var.n(d0VarC, new com.aliexpress.android.placeorder.ui.b(new kv1.l<com.alibaba.arch.i<? extends SmsResp>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.vm.OpenPadVerifyEmailModel$loadingState$1$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((com.alibaba.arch.i<SmsResp>) obj);
                return kotlin.l.a;
            }

            public final void invoke(com.alibaba.arch.i<SmsResp> iVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1589687635")) {
                    iSurgeon.surgeon$dispatch("-1589687635", new Object[]{this, iVar});
                } else {
                    d0Var.m(iVar.a);
                }
            }
        }, 3));
        this.f = d0Var;
    }

    public static LiveData N0(OpenPadVerifyEmailModel openPadVerifyEmailModel, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "350616295")) {
            return (LiveData) iSurgeon.surgeon$dispatch("350616295", new Object[]{openPadVerifyEmailModel, map});
        }
        kotlin.jvm.internal.i.f(openPadVerifyEmailModel, "this$0");
        kotlin.jvm.internal.i.e(map, "it");
        return openPadVerifyEmailModel.a.i(map);
    }

    public static void O0(OpenPadVerifyEmailModel$loadingState$1$2 openPadVerifyEmailModel$loadingState$1$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1018426852")) {
            iSurgeon.surgeon$dispatch("-1018426852", new Object[]{openPadVerifyEmailModel$loadingState$1$2, obj});
        } else {
            openPadVerifyEmailModel$loadingState$1$2.invoke(obj);
        }
    }

    public static void P0(OpenPadVerifyEmailModel$loadingState$1$1 openPadVerifyEmailModel$loadingState$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1456436355")) {
            iSurgeon.surgeon$dispatch("-1456436355", new Object[]{openPadVerifyEmailModel$loadingState$1$1, obj});
        } else {
            openPadVerifyEmailModel$loadingState$1$1.invoke(obj);
        }
    }

    public static LiveData S0(OpenPadVerifyEmailModel openPadVerifyEmailModel, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-766418015")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-766418015", new Object[]{openPadVerifyEmailModel, map});
        }
        kotlin.jvm.internal.i.f(openPadVerifyEmailModel, "this$0");
        kotlin.jvm.internal.i.e(map, "it");
        return openPadVerifyEmailModel.a.k(map);
    }

    @NotNull
    public final LiveData<com.alibaba.arch.h> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1321873343") ? (LiveData) iSurgeon.surgeon$dispatch("-1321873343", new Object[]{this}) : this.f;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<SmsResp>> U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "155806495") ? (LiveData) iSurgeon.surgeon$dispatch("155806495", new Object[]{this}) : this.d;
    }

    @NotNull
    public final e0<Map<String, String>> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1425715538") ? (e0) iSurgeon.surgeon$dispatch("1425715538", new Object[]{this}) : this.c;
    }

    @NotNull
    public final e0<Map<String, String>> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-537226642") ? (e0) iSurgeon.surgeon$dispatch("-537226642", new Object[]{this}) : this.b;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<OpenWalletData>> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1402028684") ? (LiveData) iSurgeon.surgeon$dispatch("-1402028684", new Object[]{this}) : this.e;
    }
}
