package com.huawei.hms.adapter.sysobs;

import android.content.Intent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface SystemObserver {
    boolean onNoticeResult(int i12);

    boolean onSolutionResult(Intent intent, String str);

    boolean onUpdateResult(int i12);
}
