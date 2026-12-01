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
    public static File f65688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static FileChannel f65689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static FileLock f65690c;

    public static synchronized boolean a(Context context) {
        FileLock fileLockTryLock;
        if (context == null) {
            return true;
        }
        try {
            if (f65688a == null) {
                f65688a = new File(context.getFilesDir() + File.separator + "Analytics.Lock");
            }
            boolean zExists = f65688a.exists();
            if (!zExists) {
                try {
                    zExists = f65688a.createNewFile();
                } catch (IOException unused) {
                }
            }
            if (!zExists) {
                return true;
            }
            if (f65689b == null) {
                try {
                    f65689b = new RandomAccessFile(f65688a, "rw").getChannel();
                } catch (Exception unused2) {
                    return false;
                }
            }
            try {
                fileLockTryLock = f65689b.tryLock();
                if (fileLockTryLock != null) {
                    f65690c = fileLockTryLock;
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
            FileLock fileLock = f65690c;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (IOException unused) {
                } finally {
                    f65690c = null;
                }
            }
            FileChannel fileChannel = f65689b;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Exception unused2) {
                } finally {
                    f65689b = null;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
