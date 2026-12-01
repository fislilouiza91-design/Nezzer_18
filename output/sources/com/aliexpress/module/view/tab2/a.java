package com.aliexpress.module.view.tab2;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UITabLayout.e f39013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39014b;

    public a(UITabLayout.e eVar, int i12) {
        this.f39013a = eVar;
        this.f39014b = i12;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-60876923")) {
            iSurgeon.surgeon$dispatch("-60876923", new Object[]{this, view});
            return;
        }
        UITabLayout.d dVarQ = this.f39013a.q();
        if (dVarQ != null) {
            dVarQ.a(this.f39014b);
        }
    }
}
