package com.aliexpress.channel.hybrid.multitab.view;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TabLayoutV2.d f25261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25262b;

    public a(TabLayoutV2.d dVar, int i12) {
        this.f25261a = dVar;
        this.f25262b = i12;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112075081")) {
            iSurgeon.surgeon$dispatch("112075081", new Object[]{this, view});
            return;
        }
        TabLayoutV2.c cVarQ = this.f25261a.q();
        if (cVarQ != null) {
            cVarQ.a(this.f25262b);
        }
    }
}
