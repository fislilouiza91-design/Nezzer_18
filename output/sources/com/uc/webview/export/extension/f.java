package com.uc.webview.export.extension;

import android.webkit.ValueCallback;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements com.uc.webview.internal.setup.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f49304a;

    public f(ValueCallback valueCallback) {
        this.f49304a = valueCallback;
    }

    public final void a(File[] fileArr) {
        this.f49304a.onReceiveValue(fileArr);
    }
}
