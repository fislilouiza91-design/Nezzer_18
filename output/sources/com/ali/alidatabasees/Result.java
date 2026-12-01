package com.ali.alidatabasees;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class Result extends NativeBridgedObject {
    @Keep
    private native int nativeGetChanges();

    @Keep
    private native long nativeGetLastInsertedRowID();
}
