package com.taobao.android.tcrash.extra;

import androidx.annotation.Nullable;
import com.taobao.android.tcrash.JvmUncaughtCrashListener;
import com.taobao.android.tcrash.config.TCrashEnv;
import com.taobao.android.tcrash.log.Logger;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FlexaSoExtra extends FileExtra implements JvmUncaughtCrashListener {
    public FlexaSoExtra(TCrashEnv tCrashEnv) {
        super(tCrashEnv);
    }

    @Override // com.taobao.android.tcrash.JvmUncaughtCrashListener
    @Nullable
    public Map<String, Object> onJvmUncaughtCrash(Thread thread, Throwable th2) {
        try {
            HashMap map = new HashMap();
            File file = new File(this.mEnv.context().getFilesDir(), "splitcompat");
            if (!file.exists()) {
                return map;
            }
            map.put("flexa_info", makeFileMd5(file).toString());
            return map;
        } catch (Throwable th3) {
            Logger.printThrowable(th3);
            return null;
        }
    }
}
