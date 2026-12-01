package com.taobao.android.tcrash.extra;

import androidx.annotation.Nullable;
import com.taobao.android.tcrash.JvmUncaughtCrashListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ClassLoaderExtra implements JvmUncaughtCrashListener {
    @Override // com.taobao.android.tcrash.JvmUncaughtCrashListener
    @Nullable
    public Map<String, Object> onJvmUncaughtCrash(Thread thread, Throwable th2) {
        HashMap map = new HashMap();
        ClassLoader contextClassLoader = thread.getContextClassLoader();
        if (contextClassLoader != null) {
            map.put("context_class_loader", contextClassLoader.toString());
        }
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader != contextClassLoader && classLoader != null) {
            map.put("class_loader", classLoader.toString());
        }
        return map;
    }
}
