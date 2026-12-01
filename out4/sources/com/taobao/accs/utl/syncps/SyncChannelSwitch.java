package com.taobao.accs.utl.syncps;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import com.taobao.aranger.ARanger;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SyncChannelSwitch {
    public static final String FILE_CONN_SERVICES = "conn_services.lock";
    public static final String FILE_SCS = "scs.lock";
    private static final String TAG = "SyncChannelSwitch";
    private static Context mContext;

    private static void checkContext(Context context) {
        if (mContext != null) {
            return;
        }
        if (context == null && (context = ARanger.getContext()) == null) {
            throw new NullPointerException("context is NULL");
        }
        mContext = context.getApplicationContext();
    }

    public static String getOrSetValueInProcessLock(Context context, String str, String str2) {
        RandomAccessFile randomAccessFile;
        FileLock fileLock = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            randomAccessFile = new RandomAccessFile(new File(context.getDir("accs", 0), str), "rw");
            try {
                FileLock fileLockLock = randomAccessFile.getChannel().lock();
                if (UtilityImpl.isMainProcessAlive(context) && UtilityImpl.isChannelProcessAlive(context)) {
                    String str3 = read(context, randomAccessFile);
                    ALog.e(TAG, "read from", MonitorCacheEvent.CACHE_FILE, str, "val", str3);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused2) {
                    }
                    return str3;
                }
                if (!UtilityImpl.isMainProcess(context) && !UtilityImpl.isChannelProcess(context)) {
                    String str4 = read(context, randomAccessFile);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused3) {
                        }
                    }
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused4) {
                    }
                    return str4;
                }
                ALog.e(TAG, "write to", MonitorCacheEvent.CACHE_FILE, str, "val", str2);
                write(context, randomAccessFile, str2);
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (IOException unused5) {
                    }
                }
                return str2;
            } catch (Throwable th) {
                th = th;
                try {
                    ALog.e(TAG, "getChannelEnabledImpl", th, new Object[0]);
                    return str2;
                } finally {
                    if (0 != 0) {
                        try {
                            fileLock.release();
                        } catch (IOException unused6) {
                        }
                    }
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException unused7) {
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }

    private static String read(Context context, RandomAccessFile randomAccessFile) {
        checkContext(context);
        return readFromFile(randomAccessFile);
    }

    private static String readFromFile(RandomAccessFile randomAccessFile) {
        try {
            String line = randomAccessFile.readLine();
            ALog.i(TAG, "readFromFile", "line", line);
            return line;
        } catch (Throwable th) {
            ALog.e(TAG, "readFromFile", th, new Object[0]);
            return null;
        }
    }

    private static void saveToFile(RandomAccessFile randomAccessFile, String str) {
        try {
            randomAccessFile.setLength(0L);
            randomAccessFile.seek(0L);
            randomAccessFile.write(str.getBytes());
            ALog.i(TAG, "saveToFile success", new Object[0]);
        } catch (Throwable th) {
            ALog.e(TAG, "saveToFile", th, new Object[0]);
        }
    }

    private static void write(Context context, RandomAccessFile randomAccessFile, String str) {
        checkContext(context);
        saveToFile(randomAccessFile, str);
    }
}
