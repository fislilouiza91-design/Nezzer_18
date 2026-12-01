package org.android.netutil;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public enum NetListenerType {
    NL_NULL(-1),
    NL_NEW_IP_ADDRESS(0),
    NL_INTERFACE_ON_OFF(1);

    private long value;

    NetListenerType(long j12) {
        this.value = j12;
    }

    public long getValue() {
        return this.value;
    }
}
