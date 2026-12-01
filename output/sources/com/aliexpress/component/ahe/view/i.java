package com.aliexpress.component.ahe.view;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends te.d<Bitmap> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f25613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AHESaleTextProgressBar f25614c;

    public i(AHESaleTextProgressBar aHESaleTextProgressBar, String str) {
        this.f25614c = aHESaleTextProgressBar;
        this.f25613b = str;
    }

    @Override // qe.e
    public final void c(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-924837154")) {
            iSurgeon.surgeon$dispatch("-924837154", new Object[]{this, bitmap});
            return;
        }
        AHESaleTextProgressBar aHESaleTextProgressBar = this.f25614c;
        if (TextUtils.equals(this.f25613b, aHESaleTextProgressBar.f25497y)) {
            aHESaleTextProgressBar.f25498z = bitmap;
            aHESaleTextProgressBar.invalidate();
        }
    }
}
