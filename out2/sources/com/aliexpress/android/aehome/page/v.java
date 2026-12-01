package com.aliexpress.android.aehome.page;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class v implements xt.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ NewHomeFragment a;

    public v(NewHomeFragment newHomeFragment) {
        this.a = newHomeFragment;
    }

    @Override // xt.b
    public final int a(int i, @NotNull View view) {
        lz.e.a aVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1909821635")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1909821635", new Object[]{this, view, Integer.valueOf(i)})).intValue();
        }
        kotlin.jvm.internal.i.f(view, "view");
        NewHomeFragment newHomeFragment = this.a;
        if (!newHomeFragment.o) {
            return i;
        }
        qw.b bVar = newHomeFragment.d;
        if (bVar != null) {
            qw.c cVarA = bVar.a();
            return (cVarA == null || (aVarA = cVarA.a()) == null || !aVarA.d()) ? i : i - com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 42.0f);
        }
        kotlin.jvm.internal.i.o("servicesImpl");
        throw null;
    }
}
