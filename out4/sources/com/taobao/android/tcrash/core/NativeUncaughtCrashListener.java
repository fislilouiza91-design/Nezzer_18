package com.taobao.android.tcrash.core;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface NativeUncaughtCrashListener {
    @Nullable
    Map<String, Object> onNativeUncaughtCrash();
}
