package com.uc.webview.export.extension;

import android.webkit.ValueCallback;
import com.uc.webview.base.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements ValueCallback {
    public final /* synthetic */ ExtImageDecoder.ImageDecoderListener a;

    public a(ExtImageDecoder.ImageDecoderListener imageDecoderListener) {
        this.a = imageDecoderListener;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        Integer num = (Integer) obj;
        Log.i(ExtImageDecoder.TAG, "onInit, result=" + num);
        ExtImageDecoder.ImageDecoderListener imageDecoderListener = this.a;
        if (imageDecoderListener != null) {
            imageDecoderListener.onInit(num.intValue());
        }
    }
}
