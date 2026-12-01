package com.taobao.android.tcrash.launch;

import com.taobao.android.tcrash.anr.LastAnrStatusManager;
import com.taobao.android.tcrash.config.TCrashEnv;
import com.taobao.android.tcrash.log.Logger;
import com.taobao.android.tcrash.storage.UcStorageManager;
import com.taobao.android.tcrash.utils.FileUtils;
import java.io.File;
import rr1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UcAnrFilesFilter implements TCrashFilter {
    private static final String TAG = "UcAnrFilesFilter";
    private final TCrashEnv mEnv;

    public UcAnrFilesFilter(TCrashEnv tCrashEnv) {
        this.mEnv = tCrashEnv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$filter$0(File file) {
        return file.getName().endsWith("anr.log");
    }

    @Override // com.taobao.android.tcrash.launch.TCrashFilter
    public File[] filter() {
        File fileLogs = new UcStorageManager(this.mEnv.context(), this.mEnv.processName()).logs();
        if (!fileLogs.exists()) {
            Logger.d(TAG, "uc dir not exist");
            return new File[0];
        }
        c cVar = new c();
        LastAnrStatusManager lastAnrStatusManagerCreate = LastAnrStatusManager.create(this.mEnv);
        try {
            File[] fileArrListFiles = fileLogs.listFiles(cVar);
            if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                return new File[0];
            }
            if (!lastAnrStatusManagerCreate.isIdle()) {
                return fileArrListFiles;
            }
            FileUtils.deleteAll(fileArrListFiles);
            return new File[0];
        } finally {
            lastAnrStatusManagerCreate.clearIdle();
        }
    }
}
