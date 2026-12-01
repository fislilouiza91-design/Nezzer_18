package com.alibaba.global.payment.sdk.viewmodel.base.page2;

import androidx.p002lifecycle.d0;
import com.alibaba.arch.i;
import com.alibaba.global.payment.sdk.model.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kv1.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class UltronFloorListVM$data$1 extends d0<e> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ UltronFloorListVM<Param> f11210m;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.alibaba.global.payment.sdk.viewmodel.base.page2.UltronFloorListVM$data$1$1] */
    public UltronFloorListVM$data$1(UltronFloorListVM<Param> ultronFloorListVM) {
        this.f11210m = ultronFloorListVM;
        n(ultronFloorListVM.f11187b, new UltronFloorListVM.a(new l<i<? extends e>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.UltronFloorListVM$data$1.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((i<e>) obj);
                return kotlin.l.a;
            }

            public final void invoke(i<e> iVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1511194432")) {
                    iSurgeon.surgeon$dispatch("-1511194432", new Object[]{this, iVar});
                } else {
                    UltronFloorListVM$data$1.this.m(iVar != null ? iVar.f9330b : null);
                }
            }
        }));
    }

    @Override // androidx.p002lifecycle.LiveData
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void m(@Nullable e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1477132401")) {
            iSurgeon.surgeon$dispatch("1477132401", new Object[]{this, eVar});
            return;
        }
        e eVarD = d();
        super.m(eVar);
        this.f11210m.Z0(eVarD, eVar);
    }
}
