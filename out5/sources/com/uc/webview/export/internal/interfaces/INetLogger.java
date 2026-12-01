package com.uc.webview.export.internal.interfaces;

import com.uc.webview.base.annotations.Interface;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
@Deprecated
public interface INetLogger {
    void d(String str, String str2);

    void e(String str, String str2);

    boolean getEnable();

    int getLogLevel();

    void i(String str, String str2);

    void setEnable(boolean z);

    void setLogLevel(int i);

    void w(String str, String str2);
}
