package com.alibaba.wireless.security.open.middletier.fc;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface IFCActionCallback {
    void onAction(long j, FCAction.FCMainAction fCMainAction, long j2, HashMap map);

    void onPreAction(long j, boolean z);
}
