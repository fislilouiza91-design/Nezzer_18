package com.aliexpress.w.library.page.open.rep;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.source.OpenWalletResultDataSource;
import java.util.Map;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class OpenWalletResultRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final OpenWalletResultDataSource a;

    public OpenWalletResultRepository(@NotNull OpenWalletResultDataSource openWalletResultDataSource) {
        this.a = openWalletResultDataSource;
    }

    public static void a(OpenWalletResultRepository$tryAgain$1$1 openWalletResultRepository$tryAgain$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "497896265")) {
            iSurgeon.surgeon$dispatch("497896265", new Object[]{openWalletResultRepository$tryAgain$1$1, obj});
        } else {
            openWalletResultRepository$tryAgain$1$1.invoke(obj);
        }
    }

    @NotNull
    public final LiveData<i<OpenWalletData>> b(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "156031311")) {
            return (LiveData) iSurgeon.surgeon$dispatch("156031311", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        final d0 d0Var = new d0();
        d0Var.m(new i(h.e, (Object) null));
        d0Var.n(this.a.i(map), new com.alibaba.global.payment.ui.fragments.b(new l<com.alibaba.arch.c<OpenWalletData>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.rep.OpenWalletResultRepository$tryAgain$1$1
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
                if (InstrumentAPI.support(iSurgeon2, "394940974")) {
                    iSurgeon2.surgeon$dispatch("394940974", new Object[]{this, cVar});
                } else {
                    d0Var.m(cVar.a());
                }
            }
        }, 5));
        return d0Var;
    }
}
