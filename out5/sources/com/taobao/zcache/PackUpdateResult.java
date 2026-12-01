package com.taobao.zcache;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PackUpdateResult {
    public Error error;
    public boolean isFromNetwork;
    public String name;

    public PackUpdateResult(@Nullable String str, boolean z, @Nullable Error error) {
        this.name = str;
        this.isFromNetwork = z;
        this.error = error;
    }
}
