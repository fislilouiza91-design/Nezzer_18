package com.taobao.android.tcrash.launch;

import com.taobao.android.tcrash.config.TCrashEnv;
import com.taobao.android.tcrash.log.Logger;
import com.taobao.android.tcrash.storage.UcStorageManager;
import java.io.File;
import rr1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UcOtherFileFilter implements TCrashFilter {
    private static final String TAG = "UcOtherFileFilter";
    private final TCrashEnv mEnv;

    public UcOtherFileFilter(TCrashEnv tCrashEnv) {
        this.mEnv = tCrashEnv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$filter$0(File file) {
        String name = file.getName();
        return (name.endsWith("jni.log") || name.endsWith("anr.log")) ? false : true;
    }

    @Override // com.taobao.android.tcrash.launch.TCrashFilter
    public File[] filter() {
        File fileLogs = new UcStorageManager(this.mEnv.context(), this.mEnv.processName()).logs();
        if (fileLogs.exists()) {
            return fileLogs.listFiles(new e());
        }
        Logger.d(TAG, "uc dir not exist");
        return new File[0];
    }
}
