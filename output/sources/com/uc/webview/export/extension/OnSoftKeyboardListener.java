package com.uc.webview.export.extension;

import android.webkit.ValueCallback;
import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public interface OnSoftKeyboardListener {
    boolean displaySoftKeyboard(String str, int i12, ValueCallback<String> valueCallback);

    boolean hideSoftKeyboard();

    boolean onFinishComposingText();
}
