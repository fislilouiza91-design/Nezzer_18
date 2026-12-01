package com.uc.webview.export.extension;

import android.os.Bundle;
import android.webkit.ValueCallback;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.tao.messagekit.base.network.MtopConnection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements ValueCallback {
    public final /* synthetic */ ExtImageDecoder.ImageDecoderListener a;

    public b(ExtImageDecoder.ImageDecoderListener imageDecoderListener) {
        this.a = imageDecoderListener;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString(ANetBridge.KEY_URL);
        String string2 = bundle.getString("format");
        int i = bundle.getInt(MtopConnection.KEY_RESULT);
        ExtImageDecoder.ImageDecoderListener imageDecoderListener = this.a;
        if (imageDecoderListener != null) {
            imageDecoderListener.onDecode(string, string2, i);
        }
    }
}
