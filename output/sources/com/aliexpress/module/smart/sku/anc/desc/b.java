package com.aliexpress.module.smart.sku.anc.desc;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d21.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h.a f37518a;

    public b(h.a aVar) {
        this.f37518a = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1251954598")) {
            iSurgeon.surgeon$dispatch("-1251954598", new Object[]{this, view});
        } else {
            this.f37518a.V0();
        }
    }
}
