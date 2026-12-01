package com.uc.webview.export.extension;

import android.os.Bundle;
import android.webkit.ValueCallback;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.export.WebView;
import com.uc.webview.internal.interfaces.ISdk2Core;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public final class Sdk2CoreHost {
    private static String TAG = "Sdk2CoreHost";
    private static Sdk2CoreHost sInstance;
    private ISdk2Core mSdk2CoreHostImpl;

    private Sdk2CoreHost() {
        com.uc.webview.internal.h.a();
        if (WebView.getCoreType() != 3 || com.uc.webview.internal.c.a() == null) {
            ErrorCode.U4_INIT_FAILED.report();
        }
        this.mSdk2CoreHostImpl = (WebView.getCoreType() != 3 || com.uc.webview.internal.c.a() == null) ? null : com.uc.webview.internal.c.a().getSdk2CoreHost();
    }

    public static ISdk2Core impl() {
        return instance().mSdk2CoreHostImpl;
    }

    public static Sdk2CoreHost instance() {
        if (sInstance == null) {
            synchronized (Sdk2CoreHost.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new Sdk2CoreHost();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    public void setGpuContextEventCallback(ValueCallback<Bundle> valueCallback) {
        this.mSdk2CoreHostImpl.setGpuContextEventCallback(valueCallback);
    }

    public void setMultiProcessStatusCallback(IMultiProcessStatus iMultiProcessStatus) {
        this.mSdk2CoreHostImpl.setMultiProcessStatusCallback(iMultiProcessStatus);
    }

    public void setThreadNotRespondingCallback(ValueCallback<Map<String, Object>> valueCallback) {
        this.mSdk2CoreHostImpl.setThreadNotRespondingCallback(valueCallback);
    }
}
