package com.taobao.android.riverlogger;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface RVLLogInterface {
    void log(@NonNull RVLInfo rVLInfo);

    RVLLevel logLevel();
}
