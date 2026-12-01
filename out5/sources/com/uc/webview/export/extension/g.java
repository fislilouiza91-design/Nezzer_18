package com.uc.webview.export.extension;

import android.webkit.ValueCallback;
import com.uc.webview.base.UCKnownException;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g extends UCPlayer.UpdaterClient {
    public final /* synthetic */ Callable a;
    public final /* synthetic */ Map b;

    public g(Callable callable, Map map) {
        this.a = callable;
        this.b = map;
    }

    @Override // com.uc.webview.export.extension.UCPlayer.UpdaterClient
    public final boolean onDownloadStart(String str, U4Engine.IDownloadHandle iDownloadHandle) {
        try {
            Callable callable = this.a;
            if (callable != null) {
                return ((Boolean) callable.call()).booleanValue();
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.uc.webview.export.extension.UCPlayer.UpdaterClient
    public final void onFailed(UCKnownException uCKnownException) {
        Map map = this.b;
        ValueCallback valueCallback = map == null ? null : (ValueCallback) map.get("exception");
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
    }

    @Override // com.uc.webview.export.extension.UCPlayer.UpdaterClient
    public final void onSuccess(String str) {
        Map map = this.b;
        ValueCallback valueCallback = map == null ? null : (ValueCallback) map.get("success");
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
    }
}
