package com.taobao.aranger.intf;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public interface ProcessStateListener {
    void onProcessStart(String str);

    void onProcessStop(String str);
}
