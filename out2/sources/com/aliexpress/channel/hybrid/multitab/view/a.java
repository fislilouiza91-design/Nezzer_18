package com.aliexpress.channel.hybrid.multitab.view;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ TabLayoutV2.d a;
    public final /* synthetic */ int b;

    public a(TabLayoutV2.d dVar, int i) {
        this.a = dVar;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112075081")) {
            iSurgeon.surgeon$dispatch("112075081", new Object[]{this, view});
            return;
        }
        TabLayoutV2.c cVarQ = this.a.q();
        if (cVarQ != null) {
            cVarQ.a(this.b);
        }
    }
}
