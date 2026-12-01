package com.aliexpress.component.photopicker;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ TakePhotoPreviewFragment a;

    public x(TakePhotoPreviewFragment takePhotoPreviewFragment) {
        this.a = takePhotoPreviewFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "166959851")) {
            iSurgeon.surgeon$dispatch("166959851", new Object[]{this, view});
            return;
        }
        TakePhotoPreviewFragment takePhotoPreviewFragment = this.a;
        Bitmap bitmap = takePhotoPreviewFragment.h;
        if (bitmap != null) {
            takePhotoPreviewFragment.b++;
            Bitmap bitmapH2 = TakePhotoPreviewFragment.H2(takePhotoPreviewFragment, bitmap);
            Bitmap bitmap2 = takePhotoPreviewFragment.h;
            if (bitmap2 != null) {
                bitmap2.recycle();
                takePhotoPreviewFragment.h = null;
            }
            takePhotoPreviewFragment.h = bitmapH2;
            takePhotoPreviewFragment.d.setImageBitmap(bitmapH2);
            takePhotoPreviewFragment.d.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        TakePhotoPreviewFragment.E2(takePhotoPreviewFragment, "rotatephoto");
    }
}
