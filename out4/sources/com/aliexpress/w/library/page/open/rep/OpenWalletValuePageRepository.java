package com.aliexpress.w.library.page.open.rep;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.source.OpenWalletValuePageDataSource;
import java.util.Map;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class OpenWalletValuePageRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final OpenWalletValuePageDataSource a;

    public OpenWalletValuePageRepository(@NotNull OpenWalletValuePageDataSource openWalletValuePageDataSource) {
        this.a = openWalletValuePageDataSource;
    }

    public static void a(OpenWalletValuePageRepository$requestPage$1$1 openWalletValuePageRepository$requestPage$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1018799875")) {
            iSurgeon.surgeon$dispatch("1018799875", new Object[]{openWalletValuePageRepository$requestPage$1$1, obj});
        } else {
            openWalletValuePageRepository$requestPage$1$1.invoke(obj);
        }
    }

    @NotNull
    public final LiveData<i<OpenWalletData>> b(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1776046165")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1776046165", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        final d0 d0Var = new d0();
        d0Var.m(new i(h.e, (Object) null));
        d0Var.n(this.a.i(map), new com.alibaba.global.payment.ui.fragments.d(new l<com.alibaba.arch.c<OpenWalletData>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.rep.OpenWalletValuePageRepository$requestPage$1$1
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
                if (InstrumentAPI.support(iSurgeon2, "-1956263956")) {
                    iSurgeon2.surgeon$dispatch("-1956263956", new Object[]{this, cVar});
                } else {
                    d0Var.m(cVar.a());
                }
            }
        }, 2));
        return d0Var;
    }
}
