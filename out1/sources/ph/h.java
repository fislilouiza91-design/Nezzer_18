package ph;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static File f15325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static FileChannel f15326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static FileLock f15327c;

    public static synchronized boolean a(Context context) {
        FileLock fileLockTryLock;
        if (context == null) {
            return true;
        }
        try {
            if (f15325a == null) {
                f15325a = new File(context.getFilesDir() + File.separator + "Analytics.Lock");
            }
            boolean zExists = f15325a.exists();
            if (!zExists) {
                try {
                    zExists = f15325a.createNewFile();
                } catch (IOException unused) {
                }
            }
            if (!zExists) {
                return true;
            }
            if (f15326b == null) {
                try {
                    f15326b = new RandomAccessFile(f15325a, "rw").getChannel();
                } catch (Exception unused2) {
                    return false;
                }
            }
            try {
                fileLockTryLock = f15326b.tryLock();
                if (fileLockTryLock != null) {
                    f15327c = fileLockTryLock;
                    return true;
                }
            } catch (Throwable unused3) {
                fileLockTryLock = null;
            }
            Objects.toString(fileLockTryLock);
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized void b() {
        try {
            FileLock fileLock = f15327c;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (IOException unused) {
                } finally {
                    f15327c = null;
                }
            }
            FileChannel fileChannel = f15326b;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Exception unused2) {
                } finally {
                    f15326b = null;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
