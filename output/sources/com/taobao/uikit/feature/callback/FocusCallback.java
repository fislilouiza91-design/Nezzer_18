package com.taobao.uikit.feature.callback;

import android.graphics.Rect;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface FocusCallback {
    void afterOnFocusChanged(boolean z12, int i12, Rect rect);

    void afterOnWindowFocusChanged(boolean z12);

    void beforeOnFocusChanged(boolean z12, int i12, Rect rect);

    void beforeOnWindowFocusChanged(boolean z12);
}
