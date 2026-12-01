package com.aliexpress.module.qrcode.view;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class n implements XSLayoutV2.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QRCodeImageSearchActivity f34972a;

    public n(QRCodeImageSearchActivity qRCodeImageSearchActivity) {
        this.f34972a = qRCodeImageSearchActivity;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1459223321")) {
            iSurgeon.surgeon$dispatch("1459223321", new Object[]{this});
        } else {
            QRCodeImageSearchActivity.access$1100(this.f34972a);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1998078572")) {
            iSurgeon.surgeon$dispatch("-1998078572", new Object[]{this});
        } else {
            this.f34972a.w();
        }
    }
}
