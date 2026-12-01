package com.huawei.hms.utils;

import android.content.Context;
import com.huawei.hms.support.log.HMSLog;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class FileUtil {
    public static final String LOCAL_REPORT_FILE = "hms/HwMobileServiceReport.txt";
    public static final String LOCAL_REPORT_FILE_CONFIG = "hms/config.txt";
    public static final long LOCAL_REPORT_FILE_MAX_SIZE = 10240;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f47696a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ScheduledExecutorService f47697b = Executors.newSingleThreadScheduledExecutor();

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ File f47698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f47699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f47700c;

        public a(File file, long j12, String str) {
            this.f47698a = file;
            this.f47699b = j12;
            this.f47700c = str;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            File file = this.f47698a;
            if (file == null) {
                HMSLog.e("FileUtil", "In writeFile Failed to get local file.");
                return;
            }
            File parentFile = file.getParentFile();
            if (parentFile == null || !(parentFile.mkdirs() || parentFile.isDirectory())) {
                HMSLog.e("FileUtil", "In writeFile, Failed to create directory.");
                return;
            }
            RandomAccessFile randomAccessFile = null;
            try {
                try {
                    long length = this.f47698a.length();
                    if (length > this.f47699b) {
                        String canonicalPath = this.f47698a.getCanonicalPath();
                        if (!this.f47698a.delete()) {
                            HMSLog.e("FileUtil", "last file delete failed.");
                        }
                        randomAccessFile = new RandomAccessFile(new File(canonicalPath), "rw");
                    } else {
                        RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.f47698a, "rw");
                        try {
                            randomAccessFile2.seek(length);
                            randomAccessFile = randomAccessFile2;
                        } catch (IOException e12) {
                            e = e12;
                            randomAccessFile = randomAccessFile2;
                            HMSLog.e("FileUtil", "writeFile exception:", e);
                        } catch (Throwable th2) {
                            th = th2;
                            randomAccessFile = randomAccessFile2;
                            IOUtils.closeQuietly(randomAccessFile);
                            throw th;
                        }
                    }
                    randomAccessFile.writeBytes(this.f47700c + System.getProperty("line.separator"));
                } catch (IOException e13) {
                    e = e13;
                }
                IOUtils.closeQuietly(randomAccessFile);
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public static boolean verifyHash(String str, File file) throws Throwable {
        byte[] bArrDigest = SHA256.digest(file);
        return bArrDigest != null && HEX.encodeHexString(bArrDigest, true).equalsIgnoreCase(str);
    }

    public static void writeFile(File file, String str, long j12) {
        f47697b.execute(new a(file, j12, str));
    }

    public static void writeFileReport(Context context, File file, File file2, String str, long j12, int i12) {
        if (file != null && file.isFile() && file.exists()) {
            if (!f47696a) {
                if (file2 != null && file2.exists() && !file2.delete()) {
                    HMSLog.e("FileUtil", "file delete failed.");
                }
                f47696a = true;
            }
            writeFile(file2, str + "|" + j12 + "|" + i12, LOCAL_REPORT_FILE_MAX_SIZE);
        }
    }
}
