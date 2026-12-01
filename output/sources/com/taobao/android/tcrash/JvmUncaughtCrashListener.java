package com.taobao.android.tcrash;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface JvmUncaughtCrashListener {
    @Nullable
    Map<String, Object> onJvmUncaughtCrash(Thread thread, Throwable th2);
}
