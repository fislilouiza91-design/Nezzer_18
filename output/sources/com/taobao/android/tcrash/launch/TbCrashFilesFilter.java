package com.taobao.android.tcrash.launch;

import com.taobao.android.tcrash.config.TCrashEnv;
import com.taobao.android.tcrash.storage.TbFileManager;
import java.io.File;
import rr1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TbCrashFilesFilter implements TCrashFilter {
    private final TCrashEnv mEnv;

    public TbCrashFilesFilter(TCrashEnv tCrashEnv) {
        this.mEnv = tCrashEnv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$filter$0(File file) {
        String name = file.getName();
        return name.endsWith("java.log") || name.endsWith("native.log");
    }

    @Override // com.taobao.android.tcrash.launch.TCrashFilter
    public File[] filter() {
        return new TbFileManager(this.mEnv.context(), this.mEnv.processName()).tombstoneDir().listFiles(new b());
    }
}
