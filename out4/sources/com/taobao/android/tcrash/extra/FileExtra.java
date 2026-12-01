package com.taobao.android.tcrash.extra;

import com.taobao.android.tcrash.config.TCrashEnv;
import com.taobao.android.tcrash.utils.Md5Utils;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FileExtra {
    protected final TCrashEnv mEnv;

    public FileExtra(TCrashEnv tCrashEnv) {
        this.mEnv = tCrashEnv;
    }

    public Map<String, Object> makeFileMd5(File file) throws Throwable {
        HashMap map = new HashMap();
        if (!file.isDirectory()) {
            map.put(file.getAbsolutePath(), Md5Utils.md5(file));
            return map;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                map.putAll(makeFileMd5(file2));
            }
        }
        return map;
    }
}
