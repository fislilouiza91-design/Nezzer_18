package com.aliexpress.component.ahe.view;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends te.d<Bitmap> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String b;
    public final /* synthetic */ AHESaleTextProgressBar c;

    public i(AHESaleTextProgressBar aHESaleTextProgressBar, String str) {
        this.c = aHESaleTextProgressBar;
        this.b = str;
    }

    public final void c(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-924837154")) {
            iSurgeon.surgeon$dispatch("-924837154", new Object[]{this, bitmap});
            return;
        }
        AHESaleTextProgressBar aHESaleTextProgressBar = this.c;
        if (TextUtils.equals(this.b, aHESaleTextProgressBar.y)) {
            aHESaleTextProgressBar.z = bitmap;
            aHESaleTextProgressBar.invalidate();
        }
    }
}
