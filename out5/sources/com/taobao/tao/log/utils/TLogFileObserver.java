package com.taobao.tao.log.utils;

import android.os.FileObserver;
import androidx.annotation.Nullable;
import com.taobao.tao.log.TLog;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TLogFileObserver extends FileObserver {
    private static final String TAG = "TLogFileObserver";
    private final String logFileDir;

    public TLogFileObserver(String str) {
        super(str, 3904);
        this.logFileDir = str;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i, @Nullable String str) {
        if (str != null) {
            try {
                if (str.contains(File.separator) || !str.endsWith(TLogFileManager.LOG_SUFFIX_TLOG) || !str.contains(TLogFileManager.LOG_SUFFIX_TLOG)) {
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (i == 64) {
            TLog.loge(TAG, "", "The file had been moved: " + this.logFileDir + File.separator + str);
            return;
        }
        if (i == 256) {
            TLog.loge(TAG, "", "The file had been created: " + this.logFileDir + File.separator + str);
            return;
        }
        if (i == 512) {
            TLog.loge(TAG, "", "The file had been deleted: " + this.logFileDir + File.separator + str);
            return;
        }
        if (i == 1024) {
            TLog.loge(TAG, "", "The log dir had been deleted: " + this.logFileDir);
        } else {
            if (i != 2048) {
                return;
            }
            TLog.loge(TAG, "", "The log dir had been moved: " + this.logFileDir);
        }
    }
}
