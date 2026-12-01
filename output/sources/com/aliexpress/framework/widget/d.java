package com.aliexpress.framework.widget;

import android.hardware.Camera;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d implements Comparator<Camera.Size> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // java.util.Comparator
    public final int compare(Camera.Size size, Camera.Size size2) {
        Camera.Size size3 = size;
        Camera.Size size4 = size2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-741918648")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-741918648", new Object[]{this, size3, size4})).intValue();
        }
        int i12 = size3.height * size3.width;
        int i13 = size4.height * size4.width;
        if (i13 < i12) {
            return -1;
        }
        return i13 > i12 ? 1 : 0;
    }
}
