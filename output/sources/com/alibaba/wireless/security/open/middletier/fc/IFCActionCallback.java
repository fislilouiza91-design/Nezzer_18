package com.alibaba.wireless.security.open.middletier.fc;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface IFCActionCallback {
    void onAction(long j12, FCAction.FCMainAction fCMainAction, long j13, HashMap map);

    void onPreAction(long j12, boolean z12);
}
