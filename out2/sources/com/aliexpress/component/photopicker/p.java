package com.aliexpress.component.photopicker;

import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.widget.CameraView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p implements CameraView.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ TakePhotoFragment a;

    public p(TakePhotoFragment takePhotoFragment) {
        this.a = takePhotoFragment;
    }

    public final void a(String str) {
        TakePhotoFragment.e eVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "963163519")) {
            iSurgeon.surgeon$dispatch("963163519", new Object[]{this, str});
            return;
        }
        TakePhotoFragment takePhotoFragment = this.a;
        if (takePhotoFragment.isAlive()) {
            takePhotoFragment.D = false;
            if (ug0.m.f(str) || takePhotoFragment.b.size() >= 5 || takePhotoFragment.b.contains(str)) {
                return;
            }
            if (takePhotoFragment.K) {
                takePhotoFragment.b.clear();
            }
            if (takePhotoFragment.O && (eVar = takePhotoFragment.d) != null) {
                eVar.doTakePhotoPreview(str);
                return;
            }
            takePhotoFragment.b.add(str);
            if (takePhotoFragment.K && !takePhotoFragment.L) {
                if (takePhotoFragment.N) {
                    takePhotoFragment.I.setVisibility(8);
                    j jVar = takePhotoFragment.c;
                    if (jVar != null) {
                        jVar.onSavePhoto(takePhotoFragment.A, takePhotoFragment.b);
                        return;
                    }
                    return;
                }
                takePhotoFragment.J.setImageBitmap(BitmapFactory.decodeFile(str));
                takePhotoFragment.J.setScaleType(ImageView.ScaleType.CENTER_CROP);
                takePhotoFragment.J.setVisibility(0);
                takePhotoFragment.L = true;
            }
            takePhotoFragment.I2();
        }
    }
}
