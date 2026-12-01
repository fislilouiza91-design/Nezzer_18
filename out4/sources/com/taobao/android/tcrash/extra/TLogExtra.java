package com.taobao.android.tcrash.extra;

import androidx.annotation.Nullable;
import com.taobao.android.tcrash.AnrUncaughtListener;
import com.taobao.android.tcrash.JvmUncaughtCrashListener;
import com.taobao.android.tcrash.annotation.FileType;
import com.taobao.android.tcrash.core.NativeUncaughtCrashListener;
import com.taobao.android.tcrash.tlog.TLogAdapter;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TLogExtra implements JvmUncaughtCrashListener, NativeUncaughtCrashListener, AnrUncaughtListener {
    private static final String TAG = "CatcherManager";

    @Override // com.taobao.android.tcrash.AnrUncaughtListener
    @Nullable
    public Map<String, Object> onAnrUncaught() {
        TLogAdapter.log(TAG, FileType.ANR);
        return null;
    }

    @Override // com.taobao.android.tcrash.JvmUncaughtCrashListener
    @Nullable
    public Map<String, Object> onJvmUncaughtCrash(Thread thread, Throwable th) {
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb.append("\tat " + stackTraceElement);
        }
        TLogAdapter.log(TAG, thread.getName(), sb.toString());
        return null;
    }

    @Override // com.taobao.android.tcrash.core.NativeUncaughtCrashListener
    @Nullable
    public Map<String, Object> onNativeUncaughtCrash() {
        TLogAdapter.log(TAG, "native crash");
        return null;
    }
}
