package com.aliexpress.component.photopicker.crop;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CropActivity f26607a;

    public d(CropActivity cropActivity) {
        this.f26607a = cropActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1391983881")) {
            iSurgeon.surgeon$dispatch("-1391983881", new Object[]{this, view});
        } else {
            CropActivity.access$100(this.f26607a);
        }
    }
}
