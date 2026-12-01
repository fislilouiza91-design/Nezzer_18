package com.ut.mini.behavior;

import com.alibaba.wireless.security.SecExceptionCode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public enum UTEventId {
    PAGE(2001),
    EXPOSURE(SecExceptionCode.SEC_ERROR_LBSRISK_INVALID_PARAM),
    CLICK(SecExceptionCode.SEC_ERROR_LBSRISK_INVALID_PARAM),
    SCROLL(2601),
    SCENE(2701);

    private int eventId;

    UTEventId(int i12) {
        this.eventId = i12;
    }

    public int getEventId() {
        return this.eventId;
    }
}
