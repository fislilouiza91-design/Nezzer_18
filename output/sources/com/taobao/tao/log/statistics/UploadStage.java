package com.taobao.tao.log.statistics;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum UploadStage {
    UNKNOWN(0),
    STAGE_REQ(1),
    STAGE_REQ_TOKEN(2),
    STAGE_RES_TOKEN(3),
    STAGE_UPLOAD(4),
    STAGE_DONE(5);

    private int value;

    UploadStage(int i12) {
        this.value = i12;
    }

    public String getValue() {
        return String.valueOf(this.value);
    }
}
