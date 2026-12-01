package com.aliexpress.component.photopicker;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TakePhotoPreviewFragment f26656a;

    public w(TakePhotoPreviewFragment takePhotoPreviewFragment) {
        this.f26656a = takePhotoPreviewFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String strG2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2117903604")) {
            iSurgeon.surgeon$dispatch("-2117903604", new Object[]{this, view});
            return;
        }
        TakePhotoPreviewFragment takePhotoPreviewFragment = this.f26656a;
        if (takePhotoPreviewFragment.f26503j != null) {
            if (TakePhotoPreviewFragment.F2(takePhotoPreviewFragment, takePhotoPreviewFragment.f26495b) != 0.0f) {
                strG2 = TakePhotoPreviewFragment.G2(takePhotoPreviewFragment, takePhotoPreviewFragment.f26501h);
                if (com.aliexpress.service.utils.x.c(strG2)) {
                    strG2 = takePhotoPreviewFragment.f26494a;
                }
            } else {
                strG2 = takePhotoPreviewFragment.f26494a;
            }
            takePhotoPreviewFragment.f26503j.takePhotoPreviewDone(strG2);
        }
        takePhotoPreviewFragment.I2();
        TakePhotoPreviewFragment.E2(takePhotoPreviewFragment, "done");
    }
}
