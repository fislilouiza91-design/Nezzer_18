package com.uc.webview.export.extension;

import android.webkit.ValueCallback;
import com.uc.webview.base.IExtender;
import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class ISoftKeyboardListener implements IExtender {
    public boolean displaySoftKeyboard(String str, int i12, ValueCallback<String> valueCallback) {
        return false;
    }

    public boolean hideSoftKeyboard() {
        return false;
    }

    @Override // com.uc.webview.base.IExtender
    public Object invoke(int i12, Object[] objArr) {
        return null;
    }

    public boolean onFinishComposingText() {
        return false;
    }
}
