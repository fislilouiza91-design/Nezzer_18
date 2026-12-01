package com.taobao.android.tcrash.core;

import android.os.Bundle;
import android.webkit.ValueCallback;
import com.taobao.android.tcrash.UncaughtCrashHeader;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface NativeCrashCore {
    void disable();

    void enable();

    int getLastExitType();

    UncaughtCrashHeader getUncaughtCrashHeader();

    void registerCallback(ValueCallback<Bundle> valueCallback);

    void registerInfoCallback(Callable<String> callable);
}
