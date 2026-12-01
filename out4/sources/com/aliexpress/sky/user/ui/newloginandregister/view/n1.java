package com.aliexpress.sky.user.ui.newloginandregister.view;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n1 implements xi1.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // xi1.d
    public final void onFailure(@NonNull Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1950926814")) {
            iSurgeon.surgeon$dispatch("1950926814", new Object[]{this, exc});
        }
    }
}
