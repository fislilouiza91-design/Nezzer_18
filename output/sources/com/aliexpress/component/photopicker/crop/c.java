package com.aliexpress.component.photopicker.crop;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CropActivity f26606a;

    public c(CropActivity cropActivity) {
        this.f26606a = cropActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "618119960")) {
            iSurgeon.surgeon$dispatch("618119960", new Object[]{this, view});
        } else {
            CropActivity.access$000(this.f26606a);
        }
    }
}
