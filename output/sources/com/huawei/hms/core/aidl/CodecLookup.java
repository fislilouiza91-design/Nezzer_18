package com.huawei.hms.core.aidl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class CodecLookup {
    private CodecLookup() {
    }

    public static MessageCodec find(int i12) {
        return i12 == 2 ? new a() : new MessageCodec();
    }
}
