package com.taobao.android.riverlogger.internal;

import androidx.annotation.RestrictTo;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class SoLoader {
    private static final AtomicBoolean soLoaded = new AtomicBoolean(false);

    public static void loadSO() {
        AtomicBoolean atomicBoolean = soLoaded;
        if (atomicBoolean.get()) {
            return;
        }
        try {
            System.loadLibrary("riverlogger");
            atomicBoolean.set(true);
        } catch (Throwable th) {
            RVLLog.build(RVLLevel.Error, RVLUtils.RVLModuleName).event("loadSO").error(101, th.getMessage()).done();
        }
    }
}
