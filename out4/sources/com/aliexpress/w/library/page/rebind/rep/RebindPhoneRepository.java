package com.aliexpress.w.library.page.rebind.rep;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.rep.OpenWalletBindPhoneRepository;
import java.util.Map;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class RebindPhoneRepository extends OpenWalletBindPhoneRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RebindPhoneRepository$ds4SMSCode$1 b;

    public RebindPhoneRepository(@NotNull RebindPhoneDataSource rebindPhoneDataSource) {
        super(rebindPhoneDataSource);
        this.b = new RebindPhoneRepository$ds4SMSCode$1();
    }

    public static void c(RebindPhoneRepository$getSMSCode$1$1 rebindPhoneRepository$getSMSCode$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1929750008")) {
            iSurgeon.surgeon$dispatch("1929750008", new Object[]{rebindPhoneRepository$getSMSCode$1$1, obj});
        } else {
            rebindPhoneRepository$getSMSCode$1$1.invoke(obj);
        }
    }

    @NotNull
    public final LiveData<i<OpenWalletData>> d(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-12128320")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-12128320", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        final d0 d0Var = new d0();
        d0Var.m(new i(h.e, (Object) null));
        d0Var.n(this.b.i(map), new com.aliexpress.anc.core.container.i(new l<com.alibaba.arch.c<OpenWalletData>, kotlin.l>() { // from class: com.aliexpress.w.library.page.rebind.rep.RebindPhoneRepository$getSMSCode$1$1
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
                if (InstrumentAPI.support(iSurgeon2, "130116585")) {
                    iSurgeon2.surgeon$dispatch("130116585", new Object[]{this, cVar});
                } else {
                    d0Var.m(cVar.a());
                }
            }
        }, 4));
        return d0Var;
    }
}
