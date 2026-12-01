package com.aliexpress.w.library.page.open.rep;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.base.BaseDataSource;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import java.util.Map;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class OpenWalletStartRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final BaseDataSource a;

    /* JADX WARN: Multi-variable type inference failed */
    public OpenWalletStartRepository(@NotNull com.aliexpress.w.library.page.open.source.c cVar) {
        this.a = (BaseDataSource) cVar;
    }

    public static void a(OpenWalletStartRepository$getRenderData$1$1 openWalletStartRepository$getRenderData$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-968163091")) {
            iSurgeon.surgeon$dispatch("-968163091", new Object[]{openWalletStartRepository$getRenderData$1$1, obj});
        } else {
            openWalletStartRepository$getRenderData$1$1.invoke(obj);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.aliexpress.w.library.page.base.BaseDataSource, com.aliexpress.w.library.page.open.source.c] */
    @NotNull
    public final LiveData<i<OpenWalletData>> b(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1330164523")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1330164523", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        final d0 d0Var = new d0();
        d0Var.m(new i(h.e, (Object) null));
        d0Var.n(this.a.c(map), new com.alibaba.global.payment.ui.fragments.c(new l<com.alibaba.arch.c<OpenWalletData>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.rep.OpenWalletStartRepository$getRenderData$1$1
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
                if (InstrumentAPI.support(iSurgeon2, "-1078482734")) {
                    iSurgeon2.surgeon$dispatch("-1078482734", new Object[]{this, cVar});
                } else {
                    d0Var.m(cVar.a());
                }
            }
        }, 3));
        return d0Var;
    }
}
