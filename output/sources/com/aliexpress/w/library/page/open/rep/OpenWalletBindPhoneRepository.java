package com.aliexpress.w.library.page.open.rep;

import androidx.p004lifecycle.LiveData;
import androidx.p004lifecycle.d0;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.v0;
import com.aliexpress.w.library.page.base.BaseDataSource;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import java.util.Map;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class OpenWalletBindPhoneRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final BaseDataSource f40749a;

    /* JADX WARN: Multi-variable type inference failed */
    public OpenWalletBindPhoneRepository(@NotNull com.aliexpress.w.library.page.open.source.a aVar) {
        this.f40749a = (BaseDataSource) aVar;
    }

    public static void a(OpenWalletBindPhoneRepository$bindPhone$1$1 openWalletBindPhoneRepository$bindPhone$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2049561471")) {
            iSurgeon.surgeon$dispatch("-2049561471", new Object[]{openWalletBindPhoneRepository$bindPhone$1$1, obj});
        } else {
            openWalletBindPhoneRepository$bindPhone$1$1.invoke(obj);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.aliexpress.w.library.page.base.BaseDataSource, com.aliexpress.w.library.page.open.source.a] */
    @NotNull
    public final LiveData<i<OpenWalletData>> b(@NotNull Map<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-188233449")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-188233449", new Object[]{this, params});
        }
        kotlin.jvm.internal.i.f(params, "params");
        final d0 d0Var = new d0();
        d0Var.m(new i(h.f11432e, null));
        d0Var.n(this.f40749a.d(params), new v0(new l<com.alibaba.arch.c<OpenWalletData>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.rep.OpenWalletBindPhoneRepository$bindPhone$1$1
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
                if (InstrumentAPI.support(iSurgeon2, "-398039320")) {
                    iSurgeon2.surgeon$dispatch("-398039320", new Object[]{this, cVar});
                } else {
                    d0Var.m(cVar.a());
                }
            }
        }, 3));
        return d0Var;
    }
}
