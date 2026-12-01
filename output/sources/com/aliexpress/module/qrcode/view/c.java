package com.aliexpress.module.qrcode.view;

import com.aliexpress.module.qrcode.view.qr.UIHandler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface c {
    px0.c getCameraManager();

    UIHandler getHandler();

    void processDecodeSucceed(com.google.zxing.g gVar);

    void restartPreviewAfterDelay(long j12);
}
