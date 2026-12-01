package com.taobao.android.tcrash.utils;

import androidx.annotation.Nullable;
import com.taobao.android.tcrash.config.TCrashEnv;
import com.taobao.android.tcrash.log.Logger;
import com.taobao.android.tcrash.report.TCrashReport;
import com.taobao.android.tcrash.storage.TbFileManager;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Uc2TbUtils {
    private static final String TAG = "Uc2TbUtils";

    @Nullable
    public static File toTbFile(TCrashEnv tCrashEnv, String str, String str2) {
        return toTbFile(tCrashEnv, new File(str), str2);
    }

    @Nullable
    public static File toTbFile(TCrashEnv tCrashEnv, File file, String str) {
        String strBuildReportName = TCrashReport.Helper.buildReportName(tCrashEnv, str, "scan");
        File file2 = new File(new TbFileManager(tCrashEnv.context(), tCrashEnv.processName()).tombstoneDir(), strBuildReportName);
        if (file.renameTo(file2)) {
            return file2;
        }
        Logger.e(TAG, "move file failed", file, strBuildReportName);
        return null;
    }
}
