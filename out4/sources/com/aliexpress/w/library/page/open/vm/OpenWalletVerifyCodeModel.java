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
import com.aliexpress.w.library.page.open.rep.OpenWalletVerifyCodeRepository;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class OpenWalletVerifyCodeModel extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final OpenWalletVerifyCodeRepository a;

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

    public OpenWalletVerifyCodeModel(@NotNull OpenWalletVerifyCodeRepository openWalletVerifyCodeRepository) {
        this.a = openWalletVerifyCodeRepository;
        e0<Map<String, String>> e0Var = new e0<>();
        this.b = e0Var;
        e0<Map<String, String>> e0Var2 = new e0<>();
        this.c = e0Var2;
        d0 d0VarC = u0.c(e0Var2, new h1.a() { // from class: com.aliexpress.w.library.page.open.vm.s
            public final Object apply(Object obj) {
                return OpenWalletVerifyCodeModel.N0(this.a, (Map) obj);
            }
        });
        this.d = d0VarC;
        d0 d0VarC2 = u0.c(e0Var, new h1.a() { // from class: com.aliexpress.w.library.page.open.vm.t
            public final Object apply(Object obj) {
                return OpenWalletVerifyCodeModel.O0(this.a, (Map) obj);
            }
        });
        this.e = d0VarC2;
        final d0 d0Var = new d0();
        d0Var.n(d0VarC, new com.alibaba.global.payment.ui.viewholder2.s(new kv1.l<com.alibaba.arch.i<? extends SmsResp>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.vm.OpenWalletVerifyCodeModel$loadingState$1$1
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
                if (InstrumentAPI.support(iSurgeon, "908186875")) {
                    iSurgeon.surgeon$dispatch("908186875", new Object[]{this, iVar});
                } else {
                    d0Var.m(iVar.a);
                }
            }
        }, 3));
        d0Var.n(d0VarC2, new com.alibaba.global.payment.ui.viewholder2.t(new kv1.l<com.alibaba.arch.i<? extends OpenWalletData>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.vm.OpenWalletVerifyCodeModel$loadingState$1$2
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
                if (InstrumentAPI.support(iSurgeon, "-14496708")) {
                    iSurgeon.surgeon$dispatch("-14496708", new Object[]{this, iVar});
                } else {
                    d0Var.m(iVar.a);
                }
            }
        }, 3));
        this.f = d0Var;
    }

    public static LiveData N0(OpenWalletVerifyCodeModel openWalletVerifyCodeModel, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-223598951")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-223598951", new Object[]{openWalletVerifyCodeModel, map});
        }
        kotlin.jvm.internal.i.f(openWalletVerifyCodeModel, "this$0");
        kotlin.jvm.internal.i.e(map, "it");
        return openWalletVerifyCodeModel.a.c(map);
    }

    public static LiveData O0(OpenWalletVerifyCodeModel openWalletVerifyCodeModel, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-564324846")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-564324846", new Object[]{openWalletVerifyCodeModel, map});
        }
        kotlin.jvm.internal.i.f(openWalletVerifyCodeModel, "this$0");
        kotlin.jvm.internal.i.e(map, "it");
        return openWalletVerifyCodeModel.a.d(map);
    }

    public static void P0(OpenWalletVerifyCodeModel$loadingState$1$1 openWalletVerifyCodeModel$loadingState$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-758896436")) {
            iSurgeon.surgeon$dispatch("-758896436", new Object[]{openWalletVerifyCodeModel$loadingState$1$1, obj});
        } else {
            openWalletVerifyCodeModel$loadingState$1$1.invoke(obj);
        }
    }

    public static void S0(OpenWalletVerifyCodeModel$loadingState$1$2 openWalletVerifyCodeModel$loadingState$1$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-320886933")) {
            iSurgeon.surgeon$dispatch("-320886933", new Object[]{openWalletVerifyCodeModel$loadingState$1$2, obj});
        } else {
            openWalletVerifyCodeModel$loadingState$1$2.invoke(obj);
        }
    }

    @NotNull
    public final LiveData<com.alibaba.arch.h> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-918789742") ? (LiveData) iSurgeon.surgeon$dispatch("-918789742", new Object[]{this}) : this.f;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<SmsResp>> U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-516423636") ? (LiveData) iSurgeon.surgeon$dispatch("-516423636", new Object[]{this}) : this.d;
    }

    @NotNull
    public final e0<Map<String, String>> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "219450273") ? (e0) iSurgeon.surgeon$dispatch("219450273", new Object[]{this}) : this.c;
    }

    @NotNull
    public final e0<Map<String, String>> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-853233089") ? (e0) iSurgeon.surgeon$dispatch("-853233089", new Object[]{this}) : this.b;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<OpenWalletData>> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-674326010") ? (LiveData) iSurgeon.surgeon$dispatch("-674326010", new Object[]{this}) : this.e;
    }

    public final void Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1626736139")) {
            iSurgeon.surgeon$dispatch("-1626736139", new Object[]{this});
            return;
        }
        e0<Map<String, String>> e0Var = this.c;
        Map map = (Map) e0Var.d();
        if (map != null) {
            e0Var.m(map);
        }
    }
}
