package com.taobao.android.tcrash.storage;

import android.content.Context;
import com.taobao.android.tcrash.config.Consts;
import com.taobao.android.tcrash.monitor.TCrashMonitor;
import com.taobao.android.tcrash.utils.FileUtils;
import java.io.File;
import java.util.Arrays;
import sr1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TbFileManager {
    private static File sTombstoneDir;

    public TbFileManager(Context context, String str) {
        if (sTombstoneDir == null) {
            File file = new File(context.getDir("tombstone", 0), str);
            sTombstoneDir = file;
            FileUtils.ensureDirExist(file);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$clearOldestFiles$0(File file, File file2) {
        long jLastModified = file.lastModified() - file2.lastModified();
        if (jLastModified > 0) {
            return -1;
        }
        return jLastModified == 0 ? 0 : 1;
    }

    public int clearOldestFiles(int i12) {
        File[] fileArrListFiles = sTombstoneDir.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length < i12) {
            return 0;
        }
        Arrays.sort(fileArrListFiles, new a());
        for (int i13 = i12; i13 < fileArrListFiles.length; i13++) {
            String absolutePath = fileArrListFiles[i13].getAbsolutePath();
            if (absolutePath.endsWith("anr.log")) {
                TCrashMonitor.instance().commit(Consts.STAGE_ANR_FILE_LAUNCH_DELETED, "TCrash", "anr");
            } else if (absolutePath.endsWith("java.log")) {
                TCrashMonitor.instance().commit(Consts.STAGE_ANR_FILE_LAUNCH_DELETED, "TCrash", "java");
            } else if (absolutePath.endsWith("jni.log") || absolutePath.endsWith("native.log")) {
                TCrashMonitor.instance().commit(Consts.STAGE_ANR_FILE_LAUNCH_DELETED, "TCrash", "native");
            }
            FileUtils.tryDelete(fileArrListFiles[i13]);
        }
        return fileArrListFiles.length - i12;
    }

    public boolean isInMineTombstone(File file) {
        return sTombstoneDir.equals(file.getParentFile());
    }

    public File tombstoneDir() {
        return sTombstoneDir;
    }
}
