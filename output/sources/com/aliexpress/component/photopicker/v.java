package com.aliexpress.component.photopicker;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class v implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TakePhotoPreviewFragment f26655a;

    public v(TakePhotoPreviewFragment takePhotoPreviewFragment) {
        this.f26655a = takePhotoPreviewFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-107799763")) {
            iSurgeon.surgeon$dispatch("-107799763", new Object[]{this, view});
            return;
        }
        TakePhotoPreviewFragment takePhotoPreviewFragment = this.f26655a;
        takePhotoPreviewFragment.I2();
        TakePhotoPreviewFragment.a aVar = takePhotoPreviewFragment.f26503j;
        if (aVar != null) {
            aVar.retakePhoto();
        }
        TakePhotoPreviewFragment.E2(takePhotoPreviewFragment, "retakephoto");
    }
}
