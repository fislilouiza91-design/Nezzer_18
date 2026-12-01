package com.uc.webview.export.extension;

import android.webkit.ValueCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i extends ISoftKeyboardListener {
    public final /* synthetic */ OnSoftKeyboardListener a;

    public i(OnSoftKeyboardListener onSoftKeyboardListener) {
        this.a = onSoftKeyboardListener;
    }

    @Override // com.uc.webview.export.extension.ISoftKeyboardListener
    public final boolean displaySoftKeyboard(String str, int i, ValueCallback valueCallback) {
        return this.a.displaySoftKeyboard(str, i, valueCallback);
    }

    @Override // com.uc.webview.export.extension.ISoftKeyboardListener
    public final boolean hideSoftKeyboard() {
        return this.a.hideSoftKeyboard();
    }

    @Override // com.uc.webview.export.extension.ISoftKeyboardListener
    public final boolean onFinishComposingText() {
        return this.a.onFinishComposingText();
    }
}
