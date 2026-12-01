package com.aliexpress.w.library.page.open.rep;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.alibaba.aliexpresshd.home.ui.t;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.global.payment.ui.fragments.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.base.BaseDataSource;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.bean.SmsResp;
import java.util.Map;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class OpenWalletVerifyCodeRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final BaseDataSource a;

    /* JADX WARN: Multi-variable type inference failed */
    public OpenWalletVerifyCodeRepository(@NotNull com.aliexpress.w.library.page.open.source.d dVar) {
        this.a = (BaseDataSource) dVar;
    }

    public static void a(OpenWalletVerifyCodeRepository$verifySmsCode$1$1 openWalletVerifyCodeRepository$verifySmsCode$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1370658882")) {
            iSurgeon.surgeon$dispatch("-1370658882", new Object[]{openWalletVerifyCodeRepository$verifySmsCode$1$1, obj});
        } else {
            openWalletVerifyCodeRepository$verifySmsCode$1$1.invoke(obj);
        }
    }

    public static void b(OpenWalletVerifyCodeRepository$requestSmsCode$1$1 openWalletVerifyCodeRepository$requestSmsCode$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2116464590")) {
            iSurgeon.surgeon$dispatch("2116464590", new Object[]{openWalletVerifyCodeRepository$requestSmsCode$1$1, obj});
        } else {
            openWalletVerifyCodeRepository$requestSmsCode$1$1.invoke(obj);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.aliexpress.w.library.page.base.BaseDataSource, com.aliexpress.w.library.page.open.source.d] */
    @NotNull
    public final LiveData<i<SmsResp>> c(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-993693398")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-993693398", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        final d0 d0Var = new d0();
        d0Var.m(new i(h.e, (Object) null));
        d0Var.n(this.a.e(map), new t(new l<com.alibaba.arch.c<SmsResp>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.rep.OpenWalletVerifyCodeRepository$requestSmsCode$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((com.alibaba.arch.c<SmsResp>) obj);
                return kotlin.l.a;
            }

            public final void invoke(com.alibaba.arch.c<SmsResp> cVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "356832997")) {
                    iSurgeon2.surgeon$dispatch("356832997", new Object[]{this, cVar});
                } else {
                    d0Var.m(cVar.a());
                }
            }
        }, 4));
        return d0Var;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.aliexpress.w.library.page.base.BaseDataSource, com.aliexpress.w.library.page.open.source.d] */
    @NotNull
    public final LiveData<i<OpenWalletData>> d(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1924409594")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1924409594", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        final d0 d0Var = new d0();
        d0Var.m(new i(h.e, (Object) null));
        d0Var.n(this.a.b(map), new e(new l<com.alibaba.arch.c<OpenWalletData>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.rep.OpenWalletVerifyCodeRepository$verifySmsCode$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((com.alibaba.arch.c<OpenWalletData>) obj);
                return kotlin.l.a;
            }

            public final void invoke(com.alibaba.arch.c<OpenWalletData> cVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2119901843")) {
                    iSurgeon2.surgeon$dispatch("2119901843", new Object[]{this, cVar});
                } else {
                    d0Var.m(cVar.a());
                }
            }
        }, 4));
        return d0Var;
    }
}
