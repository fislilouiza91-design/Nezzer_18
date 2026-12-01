package com.lazada.msg.ui.model;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface ContentDiffer {
    public static final Object EMPTY_PAYLOAD = new Object();

    boolean contentEquals(@Nullable Object obj);

    @Nullable
    Object getChangePayload(@Nullable Object obj);
}
