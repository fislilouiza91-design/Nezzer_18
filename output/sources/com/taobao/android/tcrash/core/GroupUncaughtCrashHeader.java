package com.taobao.android.tcrash.core;

import com.taobao.android.tcrash.UncaughtCrashHeader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class GroupUncaughtCrashHeader implements UncaughtCrashHeader {
    private final UncaughtCrashHeader[] mHeaders;

    public GroupUncaughtCrashHeader(UncaughtCrashHeader... uncaughtCrashHeaderArr) {
        this.mHeaders = uncaughtCrashHeaderArr;
    }

    @Override // com.taobao.android.tcrash.UncaughtCrashHeader
    public void addHeaderInfo(String str, String str2) {
        UncaughtCrashHeader[] uncaughtCrashHeaderArr = this.mHeaders;
        if (uncaughtCrashHeaderArr == null) {
            return;
        }
        for (UncaughtCrashHeader uncaughtCrashHeader : uncaughtCrashHeaderArr) {
            if (uncaughtCrashHeader != null) {
                uncaughtCrashHeader.addHeaderInfo(str, str2);
            }
        }
    }
}
