package com.aliexpress.w.library.page.home.rep;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.alibaba.arch.c;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.global.verifysdk.card.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.bean.WalletDTO;
import com.aliexpress.w.library.page.home.source.WalletHomeDataSource;
import java.util.Map;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class WalletHomeRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final WalletHomeDataSource a;

    public WalletHomeRepository(@NotNull WalletHomeDataSource walletHomeDataSource) {
        this.a = walletHomeDataSource;
    }

    public static void a(WalletHomeRepository$requestWalletStatus$1$1 walletHomeRepository$requestWalletStatus$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-804856565")) {
            iSurgeon.surgeon$dispatch("-804856565", new Object[]{walletHomeRepository$requestWalletStatus$1$1, obj});
        } else {
            walletHomeRepository$requestWalletStatus$1$1.invoke(obj);
        }
    }

    @NotNull
    public final LiveData<i<WalletDTO>> b(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-189685427")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-189685427", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        final d0 d0Var = new d0();
        d0Var.m(new i(h.e, (Object) null));
        d0Var.n(this.a.i(map), new e(new l<c<WalletDTO>, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.rep.WalletHomeRepository$requestWalletStatus$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((c<WalletDTO>) obj);
                return kotlin.l.a;
            }

            public final void invoke(c<WalletDTO> cVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1508793836")) {
                    iSurgeon2.surgeon$dispatch("1508793836", new Object[]{this, cVar});
                } else {
                    d0Var.m(cVar.a());
                }
            }
        }, 3));
        return d0Var;
    }
}
