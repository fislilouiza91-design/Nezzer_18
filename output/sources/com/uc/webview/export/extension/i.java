package com.uc.webview.export.extension;

import android.webkit.ValueCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i extends ISoftKeyboardListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OnSoftKeyboardListener f49308a;

    public i(OnSoftKeyboardListener onSoftKeyboardListener) {
        this.f49308a = onSoftKeyboardListener;
    }

    @Override // com.uc.webview.export.extension.ISoftKeyboardListener
    public final boolean displaySoftKeyboard(String str, int i12, ValueCallback valueCallback) {
        return this.f49308a.displaySoftKeyboard(str, i12, valueCallback);
    }

    @Override // com.uc.webview.export.extension.ISoftKeyboardListener
    public final boolean hideSoftKeyboard() {
        return this.f49308a.hideSoftKeyboard();
    }

    @Override // com.uc.webview.export.extension.ISoftKeyboardListener
    public final boolean onFinishComposingText() {
        return this.f49308a.onFinishComposingText();
    }
}
