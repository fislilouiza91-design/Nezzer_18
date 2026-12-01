package com.aliexpress.component.photopickerv2.activity;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PhotoPickerHomeFragment a;

    public c(PhotoPickerHomeFragment photoPickerHomeFragment) {
        this.a = photoPickerHomeFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-770944502")) {
            iSurgeon.surgeon$dispatch("-770944502", new Object[]{this, view});
        } else {
            this.a.F2();
        }
    }
}
