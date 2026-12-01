package com.aliexpress.sky.user.ui.fragments;

import android.content.DialogInterface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import dm.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyBusinessFragment.b a;

    public b(SkyBusinessFragment.b bVar) {
        this.a = bVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1519079964")) {
            iSurgeon.surgeon$dispatch("1519079964", new Object[]{this, dialogInterface, Integer.valueOf(i)});
            return;
        }
        try {
            this.a.b();
        } catch (Exception e) {
            j.a("SkyBusinessFragment_setNegativeButton_error", e);
        }
        dialogInterface.dismiss();
    }
}
