package com.taobao.android.tcrash.launch;

import com.taobao.android.tcrash.config.TCrashEnv;
import com.taobao.android.tcrash.log.Logger;
import com.taobao.android.tcrash.storage.UcStorageManager;
import java.io.File;
import rr1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UcCrashFilesFilter implements TCrashFilter {
    private static final String TAG = "UcCrashFilesFilter";
    private final TCrashEnv mEnv;

    public UcCrashFilesFilter(TCrashEnv tCrashEnv) {
        this.mEnv = tCrashEnv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$filter$0(File file) {
        return file.getName().endsWith("jni.log");
    }

    @Override // com.taobao.android.tcrash.launch.TCrashFilter
    public File[] filter() {
        File fileLogs = new UcStorageManager(this.mEnv.context(), this.mEnv.processName()).logs();
        if (fileLogs.exists()) {
            File[] fileArrListFiles = fileLogs.listFiles(new d());
            return (fileArrListFiles == null || fileArrListFiles.length <= 0) ? new File[0] : fileArrListFiles;
        }
        Logger.d(TAG, "uc dir not exist");
        return new File[0];
    }
}
