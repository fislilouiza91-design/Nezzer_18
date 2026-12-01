package com.aliexpress.w.library.page.rebind.rep;

import androidx.p004lifecycle.LiveData;
import androidx.p004lifecycle.d0;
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

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final RebindPhoneRepository$ds4SMSCode$1 f40871b;

    public RebindPhoneRepository(@NotNull RebindPhoneDataSource rebindPhoneDataSource) {
        super(rebindPhoneDataSource);
        this.f40871b = new RebindPhoneRepository$ds4SMSCode$1();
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
    public final LiveData<i<OpenWalletData>> d(@NotNull Map<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-12128320")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-12128320", new Object[]{this, params});
        }
        kotlin.jvm.internal.i.f(params, "params");
        final d0 d0Var = new d0();
        d0Var.m(new i(h.f11432e, null));
        d0Var.n(this.f40871b.i(params), new com.aliexpress.anc.core.container.i(new l<com.alibaba.arch.c<OpenWalletData>, kotlin.l>() { // from class: com.aliexpress.w.library.page.rebind.rep.RebindPhoneRepository$getSMSCode$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(com.alibaba.arch.c<OpenWalletData> cVar) {
                invoke2(cVar);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(com.alibaba.arch.c<OpenWalletData> cVar) {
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
