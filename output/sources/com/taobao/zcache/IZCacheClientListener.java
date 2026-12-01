package com.taobao.zcache;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public interface IZCacheClientListener {
    void clientActivated();

    @Deprecated
    void clientActived();

    void clientDeactivated();

    @Deprecated
    void clientDeactived();
}
