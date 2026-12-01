package com.uc.webview.export.extension;

import android.os.Bundle;
import android.webkit.ValueCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExtImageDecoder.ImageDecoderListener f49300a;

    public b(ExtImageDecoder.ImageDecoderListener imageDecoderListener) {
        this.f49300a = imageDecoderListener;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("url");
        String string2 = bundle.getString("format");
        int i12 = bundle.getInt("result");
        ExtImageDecoder.ImageDecoderListener imageDecoderListener = this.f49300a;
        if (imageDecoderListener != null) {
            imageDecoderListener.onDecode(string, string2, i12);
        }
    }
}
