package com.aliexpress.component.photopicker;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ TakePhotoPreviewFragment a;

    public w(TakePhotoPreviewFragment takePhotoPreviewFragment) {
        this.a = takePhotoPreviewFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String strG2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2117903604")) {
            iSurgeon.surgeon$dispatch("-2117903604", new Object[]{this, view});
            return;
        }
        TakePhotoPreviewFragment takePhotoPreviewFragment = this.a;
        if (takePhotoPreviewFragment.j != null) {
            if (TakePhotoPreviewFragment.F2(takePhotoPreviewFragment, takePhotoPreviewFragment.b) != CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                strG2 = TakePhotoPreviewFragment.G2(takePhotoPreviewFragment, takePhotoPreviewFragment.h);
                if (com.aliexpress.service.utils.x.c(strG2)) {
                    strG2 = takePhotoPreviewFragment.a;
                }
            } else {
                strG2 = takePhotoPreviewFragment.a;
            }
            takePhotoPreviewFragment.j.takePhotoPreviewDone(strG2);
        }
        takePhotoPreviewFragment.I2();
        TakePhotoPreviewFragment.E2(takePhotoPreviewFragment, "done");
    }
}
