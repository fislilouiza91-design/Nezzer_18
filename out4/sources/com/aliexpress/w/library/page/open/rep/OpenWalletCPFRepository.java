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
public final class OpenWalletCPFRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final BaseDataSource a;

    /* JADX WARN: Multi-variable type inference failed */
    public OpenWalletCPFRepository(@NotNull com.aliexpress.w.library.page.open.source.b bVar) {
        this.a = (BaseDataSource) bVar;
    }

    public static void a(OpenWalletCPFRepository$verifyCPF$1$1 openWalletCPFRepository$verifyCPF$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1281423526")) {
            iSurgeon.surgeon$dispatch("-1281423526", new Object[]{openWalletCPFRepository$verifyCPF$1$1, obj});
        } else {
            openWalletCPFRepository$verifyCPF$1$1.invoke(obj);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.aliexpress.w.library.page.base.BaseDataSource, com.aliexpress.w.library.page.open.source.b] */
    @NotNull
    public final LiveData<i<OpenWalletData>> b(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1226478622")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1226478622", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        final d0 d0Var = new d0();
        d0Var.m(new i(h.e, (Object) null));
        d0Var.n(this.a.a(map), new com.alibaba.global.payment.ui.fragments.a(new l<com.alibaba.arch.c<OpenWalletData>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.rep.OpenWalletCPFRepository$verifyCPF$1$1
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
                if (InstrumentAPI.support(iSurgeon2, "66913329")) {
                    iSurgeon2.surgeon$dispatch("66913329", new Object[]{this, cVar});
                } else {
                    d0Var.m(cVar.a());
                }
            }
        }, 4));
        return d0Var;
    }
}
