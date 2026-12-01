package com.aliexpress.module.navigation.dispatchers;

import android.content.DialogInterface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AEAccountAutoLogin.a.C0285a f33098a;

    public a(AEAccountAutoLogin.a.C0285a c0285a) {
        this.f33098a = c0285a;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2063966395")) {
            iSurgeon.surgeon$dispatch("2063966395", new Object[]{this, dialogInterface, Integer.valueOf(i12)});
            return;
        }
        AEAccountAutoLogin.a.C0285a c0285a = this.f33098a;
        if (AEAccountAutoLogin.a.this.f33041a.isFinishing()) {
            return;
        }
        AEAccountAutoLogin.a.this.f33041a.finish();
    }
}
