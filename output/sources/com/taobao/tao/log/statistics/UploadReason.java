package com.taobao.tao.log.statistics;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum UploadReason {
    UNKNOWN(0),
    SERVER_PULL(1),
    LOCAL_PUSH(2);

    private int value;

    UploadReason(int i12) {
        this.value = i12;
    }

    public String getValue() {
        return String.valueOf(this.value);
    }
}
