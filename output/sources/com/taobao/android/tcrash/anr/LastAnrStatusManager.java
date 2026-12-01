package com.taobao.android.tcrash.anr;

import com.taobao.android.tcrash.config.TCrashEnv;
import com.taobao.android.tcrash.log.Logger;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class LastAnrStatusManager {
    private static final String IDLE_FILE = "anr.idle";
    private File idleFile;

    private LastAnrStatusManager(File file) {
        File file2;
        if (file != null) {
            try {
                file2 = new File(file, IDLE_FILE);
            } catch (Exception e12) {
                Logger.printThrowable(e12);
                return;
            }
        } else {
            file2 = null;
        }
        this.idleFile = file2;
    }

    public static LastAnrStatusManager create(TCrashEnv tCrashEnv) {
        String strProcessName = tCrashEnv.processName();
        try {
            File dir = tCrashEnv.context().getDir("anr_" + strProcessName, 0);
            if (!dir.exists()) {
                dir.mkdir();
            }
            return new LastAnrStatusManager(dir);
        } catch (Exception e12) {
            Logger.printThrowable(e12);
            return new LastAnrStatusManager(null);
        }
    }

    public void clearIdle() {
        try {
            File file = this.idleFile;
            if (file == null || !file.exists()) {
                return;
            }
            this.idleFile.delete();
        } catch (Exception e12) {
            Logger.printThrowable(e12);
        }
    }

    public boolean isIdle() {
        try {
            File file = this.idleFile;
            if (file != null) {
                return file.exists();
            }
            return false;
        } catch (Exception e12) {
            Logger.printThrowable(e12);
            return false;
        }
    }

    public void makeIdle() {
        try {
            File file = this.idleFile;
            if (file == null || file.exists()) {
                return;
            }
            this.idleFile.createNewFile();
        } catch (Exception e12) {
            Logger.printThrowable(e12);
        }
    }
}
