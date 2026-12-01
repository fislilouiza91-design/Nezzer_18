package com.uc.webview.export.extension;

import android.webkit.ValueCallback;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements com.uc.webview.internal.setup.b {
    public final /* synthetic */ ValueCallback a;

    public f(ValueCallback valueCallback) {
        this.a = valueCallback;
    }

    public final void a(File[] fileArr) {
        this.a.onReceiveValue(fileArr);
    }
}
