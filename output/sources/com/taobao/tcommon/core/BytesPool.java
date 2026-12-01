package com.taobao.tcommon.core;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface BytesPool {
    public static final int COMMON_BUFFER_SIZE = 32768;
    public static final int SHORT_BUFFER_SIZE = 8192;

    void clear();

    byte[] offer(int i12);

    byte[] offerMaxAvailable();

    void release(byte[] bArr);

    void resize(int i12);
}
