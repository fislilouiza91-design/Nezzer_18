package com.taobao.android.tcrash.launch;

import com.taobao.android.tcrash.config.TCrashEnv;
import com.taobao.android.tcrash.storage.TbFileManager;
import java.io.File;
import rr1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TbAnrFilesFilter implements TCrashFilter {
    private final TCrashEnv mEnv;

    public TbAnrFilesFilter(TCrashEnv tCrashEnv) {
        this.mEnv = tCrashEnv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$filter$0(File file) {
        return file.getName().endsWith("anr.log");
    }

    @Override // com.taobao.android.tcrash.launch.TCrashFilter
    public File[] filter() {
        return new TbFileManager(this.mEnv.context(), this.mEnv.processName()).tombstoneDir().listFiles(new a());
    }
}
