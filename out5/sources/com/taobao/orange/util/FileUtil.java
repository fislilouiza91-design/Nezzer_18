package com.taobao.orange.util;

import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.model.CheckDO;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FileUtil {
    public static final String ORANGE_DIR = "orange_config";
    private static final String TAG = "FileUtil";
    private static File targetDir = getTargetDir();
    public static AtomicInteger persistCount = new AtomicInteger(0);
    public static AtomicInteger restoreCount = new AtomicInteger(0);
    public static AtomicLong persistTime = new AtomicLong(0);
    public static AtomicLong restoreTime = new AtomicLong(0);
    public static AtomicLong ioTime = new AtomicLong(0);

    private static void cleanDir(File file) {
        if (file != null && file.exists() && file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    file2.delete();
                } else if (file2.isDirectory()) {
                    cleanDir(file2);
                }
            }
        }
    }

    public static void clearCacheFile() {
        OLog.i(TAG, "clearCacheFile", new Object[0]);
        cleanDir(targetDir);
    }

    public static void deleteConfigFile(String str) {
        File file = new File(targetDir, str);
        if (file.exists()) {
            boolean zDelete = file.delete();
            if (OLog.isPrintLog(1)) {
                OLog.d(TAG, "deleteConfigFile", "filename", str, MtopConnection.KEY_RESULT, Boolean.valueOf(zDelete));
            }
        }
    }

    public static File getOrangeConfigDir() {
        return targetDir;
    }

    private static File getTargetDir() {
        File file = null;
        try {
            File file2 = new File(new File(GlobalOrange.context.getFilesDir(), ORANGE_DIR), GlobalOrange.env.getDes());
            try {
                if (file2.exists() && file2.isFile() && !file2.delete()) {
                    OLog.w(TAG, "getTargetDir target dir delete fail", new Object[0]);
                }
                if (!file2.exists() && !file2.mkdirs()) {
                    OLog.w(TAG, "getTargetDir mkdirs fail", new Object[0]);
                    OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, OConstant.POINT_EXCEPTION, "getTargetDir", OConstant.CODE_POINT_EXP_GET_TARGET_DIR, "getTargetDir mkdirs fail");
                }
                OLog.d(TAG, "getTargetDir", file2.getAbsolutePath());
                return file2;
            } catch (Throwable th) {
                th = th;
                file = file2;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                th.printStackTrace(new PrintStream(byteArrayOutputStream));
                OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, OConstant.POINT_EXCEPTION, "0", OConstant.CODE_POINT_EXP_GET_TARGET_DIR, byteArrayOutputStream.toString());
                return file;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void persistObject(Object obj, String str) {
        ObjectOutputStream objectOutputStream;
        File fileCreateTempFile;
        if (GlobalOrange.processIsolated) {
            persistObjectLocked(obj, str);
            return;
        }
        if (OLog.isPrintLog(1)) {
            OLog.d(TAG, "persistObject", "filename", str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                fileCreateTempFile = File.createTempFile(str, ".tmp", targetDir);
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(fileCreateTempFile);
                    try {
                        objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(fileOutputStream2));
                        try {
                            objectOutputStream.writeObject(obj);
                            objectOutputStream.flush();
                            try {
                                if (!fileCreateTempFile.renameTo(new File(targetDir, str))) {
                                    OLog.w(TAG, "persistObject rename fail", str);
                                    OrangeUtils.close(objectOutputStream);
                                    OrangeUtils.close(fileOutputStream2);
                                    try {
                                        if (fileCreateTempFile.exists() && !fileCreateTempFile.delete()) {
                                            OLog.w(TAG, "persistObject temp file delete fail", new Object[0]);
                                        }
                                    } catch (Throwable th) {
                                        OLog.e(TAG, "persistObject temp file delete cause exception", th, new Object[0]);
                                    }
                                    OrangeMonitor.commitCount(OConstant.MONITOR_PRIVATE_MODULE, OConstant.POINT_PERSIST_FAIL_COUNTS, str, 1.0d);
                                    OrangeMonitor.commitFileStatMonitor(str, false, false, 1, System.currentTimeMillis() - jCurrentTimeMillis);
                                }
                                if (!OrangeMonitor.mPerformanceInfoRecordDone) {
                                    persistCount.incrementAndGet();
                                    persistTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
                                    ioTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
                                }
                                try {
                                    OrangeMonitor.commitFileStatMonitor(str, true, false, 1, System.currentTimeMillis() - jCurrentTimeMillis);
                                    OrangeUtils.close(objectOutputStream);
                                    OrangeUtils.close(fileOutputStream2);
                                    try {
                                        if (!fileCreateTempFile.exists() || fileCreateTempFile.delete()) {
                                            return;
                                        }
                                        OLog.w(TAG, "persistObject temp file delete fail", new Object[0]);
                                        return;
                                    } catch (Throwable th2) {
                                        OLog.e(TAG, "persistObject temp file delete cause exception", th2, new Object[0]);
                                        return;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    fileOutputStream = fileOutputStream2;
                                    objectOutputStream = objectOutputStream;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                fileOutputStream = fileOutputStream2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        objectOutputStream = null;
                    }
                    fileOutputStream = fileOutputStream2;
                } catch (Throwable th7) {
                    th = th7;
                    objectOutputStream = null;
                }
            } catch (Throwable th8) {
                th = th8;
                objectOutputStream = null;
                fileCreateTempFile = null;
            }
            OLog.e(TAG, "persistObject", th, new Object[0]);
            OrangeUtils.close(objectOutputStream);
            OrangeUtils.close(fileOutputStream);
            if (fileCreateTempFile != null) {
                try {
                    if (fileCreateTempFile.exists() && !fileCreateTempFile.delete()) {
                        OLog.w(TAG, "persistObject temp file delete fail", new Object[0]);
                    }
                } catch (Throwable th9) {
                    OLog.e(TAG, "persistObject temp file delete cause exception", th9, new Object[0]);
                }
            }
            OrangeMonitor.commitCount(OConstant.MONITOR_PRIVATE_MODULE, OConstant.POINT_PERSIST_FAIL_COUNTS, str, 1.0d);
            OrangeMonitor.commitFileStatMonitor(str, false, false, 1, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Throwable th10) {
            OrangeUtils.close(objectOutputStream);
            OrangeUtils.close(fileOutputStream);
            if (fileCreateTempFile == null) {
                throw th10;
            }
            try {
                if (!fileCreateTempFile.exists() || fileCreateTempFile.delete()) {
                    throw th10;
                }
                OLog.w(TAG, "persistObject temp file delete fail", new Object[0]);
                throw th10;
            } catch (Throwable th11) {
                OLog.e(TAG, "persistObject temp file delete cause exception", th11, new Object[0]);
                throw th10;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0182 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x01a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x01a8 A[Catch: all -> 0x01b5, TryCatch #15 {all -> 0x01b5, blocks: (B:87:0x01a2, B:89:0x01a8, B:91:0x01ae), top: B:145:0x01a2 }] */
    public static void persistObjectLocked(Object obj, String str) {
        ObjectOutputStream objectOutputStream;
        File fileCreateTempFile;
        FileOutputStream fileOutputStream;
        FileChannel channel;
        Closeable closeable;
        String str2;
        char c;
        String str3 = "persistObject temp file delete cause exception";
        if (OLog.isPrintLog(1)) {
            OLog.d(TAG, "persistObjectLocked", "filename", str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        FileLock fileLock = null;
        try {
            File file = new File(targetDir, str);
            fileOutputStream = new FileOutputStream(file);
            try {
                channel = fileOutputStream.getChannel();
                try {
                    FileLock fileLockLock = channel.lock();
                    try {
                        try {
                            fileCreateTempFile = File.createTempFile(str, ".tmp", targetDir);
                            try {
                                FileOutputStream fileOutputStream2 = new FileOutputStream(fileCreateTempFile);
                                try {
                                    ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(new BufferedOutputStream(fileOutputStream2));
                                    try {
                                        objectOutputStream2.writeObject(obj);
                                        objectOutputStream2.flush();
                                        if (!fileCreateTempFile.renameTo(file)) {
                                            try {
                                                OLog.w(TAG, "persistObject rename fail", str);
                                                if (fileLockLock != null) {
                                                    try {
                                                        fileLockLock.release();
                                                    } catch (Throwable th) {
                                                        OLog.e(TAG, "persistObjectLocked release lock failed", th.toString());
                                                    }
                                                }
                                                OrangeUtils.close(fileOutputStream);
                                                OrangeUtils.close(channel);
                                                OrangeUtils.close(objectOutputStream2);
                                                OrangeUtils.close(fileOutputStream2);
                                                try {
                                                    if (fileCreateTempFile.exists() && !fileCreateTempFile.delete()) {
                                                        OLog.w(TAG, "persistObject temp file delete fail", new Object[0]);
                                                    }
                                                } catch (Throwable th2) {
                                                    OLog.e(TAG, "persistObject temp file delete cause exception", th2, new Object[0]);
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                str3 = "persistObject temp file delete cause exception";
                                                closeable = fileOutputStream2;
                                                objectOutputStream = objectOutputStream2;
                                                fileLock = fileLockLock;
                                                OLog.e(TAG, "persistObject", th, new Object[0]);
                                                if (fileLock != null) {
                                                    try {
                                                        fileLock.release();
                                                    } catch (Throwable th4) {
                                                        OLog.e(TAG, "persistObjectLocked release lock failed", th4.toString());
                                                    }
                                                }
                                                OrangeUtils.close(fileOutputStream);
                                                OrangeUtils.close(channel);
                                                OrangeUtils.close(objectOutputStream);
                                                OrangeUtils.close(closeable);
                                                if (fileCreateTempFile != null) {
                                                    try {
                                                        if (fileCreateTempFile.exists()) {
                                                            OLog.w(TAG, "persistObject temp file delete fail", new Object[0]);
                                                        }
                                                    } catch (Throwable th5) {
                                                        OLog.e(TAG, str3, th5, new Object[0]);
                                                    }
                                                }
                                            }
                                            OrangeMonitor.commitCount(OConstant.MONITOR_PRIVATE_MODULE, OConstant.POINT_PERSIST_FAIL_COUNTS, str, 1.0d);
                                            OrangeMonitor.commitFileStatMonitor(str, false, true, 1, System.currentTimeMillis() - jCurrentTimeMillis);
                                            return;
                                        }
                                        if (OrangeMonitor.mPerformanceInfoRecordDone) {
                                            closeable = fileOutputStream2;
                                            objectOutputStream = objectOutputStream2;
                                            str2 = "persistObject temp file delete cause exception";
                                            c = 0;
                                            fileCreateTempFile = fileCreateTempFile;
                                        } else {
                                            try {
                                                persistCount.incrementAndGet();
                                                str2 = "persistObject temp file delete cause exception";
                                                c = 0;
                                                try {
                                                    persistTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
                                                    ioTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
                                                    fileCreateTempFile = fileCreateTempFile;
                                                    closeable = fileOutputStream2;
                                                    objectOutputStream = objectOutputStream2;
                                                    try {
                                                        OrangeMonitor.commitFileStatMonitor(str, true, true, 1, System.currentTimeMillis() - jCurrentTimeMillis);
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        fileLock = fileLockLock;
                                                        str3 = str2;
                                                        OLog.e(TAG, "persistObject", th, new Object[0]);
                                                        if (fileLock != null) {
                                                            fileLock.release();
                                                        }
                                                        OrangeUtils.close(fileOutputStream);
                                                        OrangeUtils.close(channel);
                                                        OrangeUtils.close(objectOutputStream);
                                                        OrangeUtils.close(closeable);
                                                        if (fileCreateTempFile != null) {
                                                            if (fileCreateTempFile.exists()) {
                                                                OLog.w(TAG, "persistObject temp file delete fail", new Object[0]);
                                                            }
                                                        }
                                                        OrangeMonitor.commitCount(OConstant.MONITOR_PRIVATE_MODULE, OConstant.POINT_PERSIST_FAIL_COUNTS, str, 1.0d);
                                                        OrangeMonitor.commitFileStatMonitor(str, false, true, 1, System.currentTimeMillis() - jCurrentTimeMillis);
                                                        return;
                                                    }
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    fileCreateTempFile = fileCreateTempFile;
                                                    closeable = fileOutputStream2;
                                                    objectOutputStream = objectOutputStream2;
                                                }
                                            } catch (Throwable th8) {
                                                th = th8;
                                                closeable = fileOutputStream2;
                                                objectOutputStream = objectOutputStream2;
                                                str2 = "persistObject temp file delete cause exception";
                                                fileCreateTempFile = fileCreateTempFile;
                                            }
                                        }
                                        if (fileLockLock != null) {
                                            try {
                                                fileLockLock.release();
                                            } catch (Throwable th9) {
                                                Object[] objArr = new Object[1];
                                                objArr[c] = th9.toString();
                                                OLog.e(TAG, "persistObjectLocked release lock failed", objArr);
                                            }
                                        }
                                        OrangeUtils.close(fileOutputStream);
                                        OrangeUtils.close(channel);
                                        OrangeUtils.close(objectOutputStream);
                                        OrangeUtils.close(closeable);
                                        try {
                                            if (!fileCreateTempFile.exists() || fileCreateTempFile.delete()) {
                                                return;
                                            }
                                            OLog.w(TAG, "persistObject temp file delete fail", new Object[0]);
                                            return;
                                        } catch (Throwable th10) {
                                            OLog.e(TAG, str2, th10, new Object[0]);
                                            return;
                                        }
                                    } catch (Throwable th11) {
                                        th = th11;
                                        str3 = "persistObject temp file delete cause exception";
                                    }
                                    closeable = fileOutputStream2;
                                    objectOutputStream = objectOutputStream2;
                                } catch (Throwable th12) {
                                    th = th12;
                                    fileCreateTempFile = fileCreateTempFile;
                                    str3 = "persistObject temp file delete cause exception";
                                    closeable = fileOutputStream2;
                                    objectOutputStream = null;
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                fileCreateTempFile = fileCreateTempFile;
                                str3 = "persistObject temp file delete cause exception";
                                objectOutputStream = null;
                                closeable = null;
                            }
                        } catch (Throwable th14) {
                            th = th14;
                            str3 = "persistObject temp file delete cause exception";
                            objectOutputStream = null;
                            fileCreateTempFile = null;
                            closeable = null;
                        }
                        OLog.e(TAG, "persistObject", th, new Object[0]);
                        if (fileLock != null) {
                            fileLock.release();
                        }
                        OrangeUtils.close(fileOutputStream);
                        OrangeUtils.close(channel);
                        OrangeUtils.close(objectOutputStream);
                        OrangeUtils.close(closeable);
                        if (fileCreateTempFile != null) {
                            if (fileCreateTempFile.exists() && !fileCreateTempFile.delete()) {
                                OLog.w(TAG, "persistObject temp file delete fail", new Object[0]);
                            }
                        }
                        OrangeMonitor.commitCount(OConstant.MONITOR_PRIVATE_MODULE, OConstant.POINT_PERSIST_FAIL_COUNTS, str, 1.0d);
                        OrangeMonitor.commitFileStatMonitor(str, false, true, 1, System.currentTimeMillis() - jCurrentTimeMillis);
                        return;
                    } catch (Throwable th15) {
                        if (fileLock != null) {
                            try {
                                fileLock.release();
                            } catch (Throwable th16) {
                                OLog.e(TAG, "persistObjectLocked release lock failed", th16.toString());
                            }
                        }
                        OrangeUtils.close(fileOutputStream);
                        OrangeUtils.close(channel);
                        OrangeUtils.close(objectOutputStream);
                        OrangeUtils.close(closeable);
                        if (fileCreateTempFile == null) {
                            throw th15;
                        }
                        try {
                            if (!fileCreateTempFile.exists() || fileCreateTempFile.delete()) {
                                throw th15;
                            }
                            OLog.w(TAG, "persistObject temp file delete fail", new Object[0]);
                            throw th15;
                        } catch (Throwable th17) {
                            OLog.e(TAG, str3, th17, new Object[0]);
                            throw th15;
                        }
                    }
                    fileLock = fileLockLock;
                } catch (Throwable th18) {
                    th = th18;
                    str3 = "persistObject temp file delete cause exception";
                    objectOutputStream = null;
                    fileCreateTempFile = null;
                    closeable = null;
                }
            } catch (Throwable th19) {
                th = th19;
                objectOutputStream = null;
                fileCreateTempFile = null;
                channel = null;
                closeable = channel;
            }
        } catch (Throwable th20) {
            th = th20;
            objectOutputStream = null;
            fileCreateTempFile = null;
            fileOutputStream = null;
            channel = null;
        }
    }

    /* JADX WARN: Not initialized variable reg: 14, insn: 0x009f: MOVE (r12 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]) (LINE:160), block:B:31:0x009f */
    public static <T extends CheckDO> T restoreObject(String str) throws Throwable {
        FileInputStream fileInputStream;
        ObjectInputStream objectInputStream;
        Closeable closeable;
        if (GlobalOrange.processIsolated) {
            return (T) restoreObjectLocked(str);
        }
        if (OLog.isPrintLog(1)) {
            OLog.d(TAG, "restoreObject", "filename", str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Closeable closeable2 = null;
        try {
            try {
                File file = new File(targetDir, str);
                if (!file.exists()) {
                    if (OLog.isPrintLog(3)) {
                        OLog.w(TAG, "restoreObject not exists", "filename", str);
                    }
                    OrangeUtils.close(null);
                    OrangeUtils.close(null);
                    return null;
                }
                fileInputStream = new FileInputStream(file);
                try {
                    objectInputStream = new ObjectInputStream(new BufferedInputStream(fileInputStream));
                    try {
                        T t = (T) objectInputStream.readObject();
                        if (!t.checkValid()) {
                            throw new RuntimeException("check not vaild:" + str);
                        }
                        if (!OrangeMonitor.mPerformanceInfoRecordDone) {
                            restoreCount.incrementAndGet();
                            restoreTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
                            ioTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
                            OrangeMonitor.commitFileStatMonitor(str, true, false, 0, System.currentTimeMillis() - jCurrentTimeMillis);
                        }
                        OrangeUtils.close(objectInputStream);
                        OrangeUtils.close(fileInputStream);
                        return t;
                    } catch (Exception e) {
                        e = e;
                        OLog.e(TAG, "restoreObject", e, new Object[0]);
                        OrangeUtils.close(objectInputStream);
                        OrangeUtils.close(fileInputStream);
                        OrangeMonitor.commitCount(OConstant.MONITOR_PRIVATE_MODULE, OConstant.POINT_RESTORE_FAIL_COUNTS, str, 1.0d);
                        OrangeMonitor.commitFileStatMonitor(str, false, false, 0, System.currentTimeMillis() - jCurrentTimeMillis);
                        return null;
                    }
                } catch (Exception e2) {
                    e = e2;
                    objectInputStream = null;
                } catch (Throwable th) {
                    th = th;
                    OrangeUtils.close(closeable2);
                    OrangeUtils.close(fileInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                closeable2 = closeable;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
            objectInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r18v14 */
    /* JADX WARN: Type inference failed for: r18v15 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public static <T extends CheckDO> T restoreObjectLocked(String str) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        FileChannel channel;
        Object obj;
        ?? r18;
        FileLock fileLockLock;
        ?? r19;
        ?? r3;
        ObjectInputStream objectInputStream;
        if (OLog.isPrintLog(1)) {
            OLog.d(TAG, "restoreObjectLocked", "filename", str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        FileLock fileLock = null;
        try {
            File file = new File(targetDir, str);
            if (!file.exists()) {
                if (OLog.isPrintLog(3)) {
                    OLog.w(TAG, "restoreObject not exists", "filename", str);
                }
                OrangeUtils.close(null);
                OrangeUtils.close(null);
                OrangeUtils.close(null);
                return null;
            }
            fileInputStream = new FileInputStream(file);
            try {
                channel = fileInputStream.getChannel();
                ?? r110 = 9223372036854775807;
                try {
                    fileLockLock = channel.lock(0L, Long.MAX_VALUE, true);
                    try {
                        ObjectInputStream objectInputStream2 = new ObjectInputStream(new BufferedInputStream(fileInputStream));
                        try {
                            T t = (T) objectInputStream2.readObject();
                            try {
                                if (!t.checkValid()) {
                                    throw new RuntimeException("check not vaild:" + str);
                                }
                                if (OrangeMonitor.mPerformanceInfoRecordDone) {
                                    objectInputStream = objectInputStream2;
                                } else {
                                    restoreCount.incrementAndGet();
                                    restoreTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
                                    ioTime.addAndGet(System.currentTimeMillis() - jCurrentTimeMillis);
                                    objectInputStream = objectInputStream2;
                                    OrangeMonitor.commitFileStatMonitor(str, true, true, 0, System.currentTimeMillis() - jCurrentTimeMillis);
                                }
                                if (fileLockLock != null) {
                                    try {
                                        fileLockLock.release();
                                    } catch (Throwable th2) {
                                        OLog.e(TAG, "persistObjectLocked release lock failed", th2.toString());
                                    }
                                }
                                OrangeUtils.close(channel);
                                OrangeUtils.close(objectInputStream);
                                OrangeUtils.close(fileInputStream);
                                return t;
                            } catch (Exception e) {
                                e = e;
                                r3 = 9223372036854775807;
                            } catch (Throwable th3) {
                                th = th3;
                                th = th;
                                r19 = r110;
                                fileLock = fileLockLock;
                                r18 = r19;
                                if (fileLock != null) {
                                    try {
                                        fileLock.release();
                                    } catch (Throwable th4) {
                                        OLog.e(TAG, "persistObjectLocked release lock failed", th4.toString());
                                    }
                                }
                                OrangeUtils.close(channel);
                                OrangeUtils.close(r18);
                                OrangeUtils.close(fileInputStream);
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            r3 = objectInputStream2;
                        } catch (Throwable th5) {
                            th = th5;
                            r110 = objectInputStream2;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        r3 = 0;
                    } catch (Throwable th6) {
                        th = th6;
                        r19 = 0;
                    }
                } catch (Exception e4) {
                    e = e4;
                    r3 = 0;
                    fileLockLock = null;
                } catch (Throwable th7) {
                    th = th7;
                    r18 = 0;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    OrangeUtils.close(channel);
                    OrangeUtils.close(r18);
                    OrangeUtils.close(fileInputStream);
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                obj = null;
                channel = null;
                fileLockLock = channel;
                r3 = obj;
            } catch (Throwable th8) {
                th = th8;
                channel = null;
                r18 = channel;
                if (fileLock != null) {
                    fileLock.release();
                }
                OrangeUtils.close(channel);
                OrangeUtils.close(r18);
                OrangeUtils.close(fileInputStream);
                throw th;
            }
            try {
                OLog.e(TAG, "restoreObject", e, new Object[0]);
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (Throwable th9) {
                        OLog.e(TAG, "persistObjectLocked release lock failed", th9.toString());
                    }
                }
                OrangeUtils.close(channel);
                OrangeUtils.close(r3);
                OrangeUtils.close(fileInputStream);
                OrangeMonitor.commitCount(OConstant.MONITOR_PRIVATE_MODULE, OConstant.POINT_RESTORE_FAIL_COUNTS, str, 1.0d);
                OrangeMonitor.commitFileStatMonitor(str, false, true, 0, System.currentTimeMillis() - jCurrentTimeMillis);
                return null;
            } catch (Throwable th10) {
                th = th10;
                r19 = r3;
                fileLock = fileLockLock;
                r18 = r19;
                if (fileLock != null) {
                    fileLock.release();
                }
                OrangeUtils.close(channel);
                OrangeUtils.close(r18);
                OrangeUtils.close(fileInputStream);
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            obj = null;
            fileInputStream = null;
            channel = null;
        } catch (Throwable th11) {
            th = th11;
            fileInputStream = null;
            channel = null;
        }
    }
}
