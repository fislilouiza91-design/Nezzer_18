package com.taobao.android.tcrash.core;

import com.taobao.android.tcrash.JvmUncaughtCrashListener;
import com.taobao.android.tcrash.UncaughtCrashHeader;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class JvmUncaughtCrashHeader implements UncaughtCrashHeader, JvmUncaughtCrashListener {
    private final Map<String, Object> mData = new HashMap();

    @Override // com.taobao.android.tcrash.UncaughtCrashHeader
    public void addHeaderInfo(String str, String str2) {
        synchronized (this.mData) {
            try {
                if (str2 == null) {
                    this.mData.remove(str);
                } else {
                    this.mData.put(str, str2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.taobao.android.tcrash.JvmUncaughtCrashListener
    public Map<String, Object> onJvmUncaughtCrash(Thread thread, Throwable th2) {
        HashMap map;
        synchronized (this.mData) {
            map = new HashMap(this.mData);
        }
        return map;
    }
}
