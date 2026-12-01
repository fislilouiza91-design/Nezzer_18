package com.uc.webview.internal.interfaces;

import com.uc.webview.base.annotations.Interface;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
public interface IImageInfoListener {
    void onFocusImageUpdated(String str);

    void onImageAdded(String str, String str2, int i12, int i13, int i14);

    void onImageDeleted(String str);

    void onImageUpdated(String str, int i12);
}
