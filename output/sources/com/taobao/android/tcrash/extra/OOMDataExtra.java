package com.taobao.android.tcrash.extra;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.taobao.android.tcrash.JvmUncaughtCrashListener;
import com.taobao.android.tcrash.utils.FileUtils;
import com.taobao.android.tcrash.utils.ThreadHelperUtils;
import com.taobao.android.tcrash.utils.ThrowableUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class OOMDataExtra implements JvmUncaughtCrashListener {
    private final Context mContext;

    public OOMDataExtra(Context context) {
        this.mContext = context;
    }

    private String getThreadInfo() {
        return ThreadHelperUtils.getThreads2String();
    }

    @Override // com.taobao.android.tcrash.JvmUncaughtCrashListener
    @Nullable
    public Map<String, Object> onJvmUncaughtCrash(Thread thread, Throwable th2) {
        if (!(ThrowableUtils.getCause(th2) instanceof OutOfMemoryError)) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("threads list", getThreadInfo());
        String string = FileUtils.readString(new File(this.mContext.getFilesDir(), "virtual_thread_config.txt"));
        if (!TextUtils.isEmpty(string)) {
            map.put("virtual_thread_config", string);
        }
        return map;
    }
}
