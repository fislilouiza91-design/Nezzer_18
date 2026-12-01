package com.uc.webview.base.io;

import android.text.TextUtils;
import com.uc.webview.base.Log;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {
    public final boolean a;
    public final File b;
    public final String c;
    public RandomAccessFile d;
    public FileChannel e;
    public FileLock f;

    public e(File file, boolean z, String str) {
        this.a = z;
        this.b = new File(file.getAbsolutePath() + ".lk");
        this.c = TextUtils.isEmpty(str) ? "FileLocker" : android.taobao.windvane.embed.a.c("FileLocker.", str);
    }

    public final void a() {
        if (this.f != null) {
            if (this.a) {
                return;
            }
            Log.d("FileLocker", "lock already");
            return;
        }
        try {
            this.d = new RandomAccessFile(this.b, "rw");
        } catch (Throwable th) {
            try {
                Log.w(this.c, "lock raf failed", th);
                if (this.d == null) {
                    Log.w(this.c, "lock raf null");
                    return;
                }
            } catch (Throwable th2) {
                if (this.d != null) {
                    throw th2;
                }
                Log.w(this.c, "lock raf null");
                return;
            }
        }
        this.e = this.d.getChannel();
        if (!this.a) {
            Log.d(this.c, "locking " + this.b.getPath());
        }
        try {
            this.f = this.e.lock();
            if (this.a) {
                return;
            }
            Log.d(this.c, this.b.getPath() + " locked");
        } catch (Throwable th3) {
            Log.w(this.c, "lock error ", th3);
        }
    }

    public final void b() {
        FileLock fileLock = this.f;
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (Throwable th) {
                Log.w(this.c, "unlock failed: " + this.b.getPath(), th);
            }
            this.f = null;
        }
        FileChannel fileChannel = this.e;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (Throwable th2) {
                Log.w(this.c, "close failed", th2);
            }
        }
        this.e = null;
        RandomAccessFile randomAccessFile = this.d;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Throwable th3) {
                Log.w(this.c, "close failed", th3);
            }
        }
        this.d = null;
        if (this.a) {
            return;
        }
        Log.d(this.c, this.b.getPath() + " unlocked");
    }
}
