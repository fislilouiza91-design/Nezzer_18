package com.uc.webview.base.io;

import android.text.TextUtils;
import com.uc.webview.base.Log;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f49189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RandomAccessFile f49191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FileChannel f49192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FileLock f49193f;

    public e(File file, boolean z12, String str) {
        this.f49188a = z12;
        this.f49189b = new File(file.getAbsolutePath() + ".lk");
        this.f49190c = TextUtils.isEmpty(str) ? "FileLocker" : android.taobao.windvane.embed.a.c("FileLocker.", str);
    }

    public final void a() {
        if (this.f49193f != null) {
            if (this.f49188a) {
                return;
            }
            Log.d("FileLocker", "lock already");
            return;
        }
        try {
            this.f49191d = new RandomAccessFile(this.f49189b, "rw");
        } catch (Throwable th2) {
            try {
                Log.w(this.f49190c, "lock raf failed", th2);
                if (this.f49191d == null) {
                    Log.w(this.f49190c, "lock raf null");
                    return;
                }
            } catch (Throwable th3) {
                if (this.f49191d != null) {
                    throw th3;
                }
                Log.w(this.f49190c, "lock raf null");
                return;
            }
        }
        this.f49192e = this.f49191d.getChannel();
        if (!this.f49188a) {
            Log.d(this.f49190c, "locking " + this.f49189b.getPath());
        }
        try {
            this.f49193f = this.f49192e.lock();
            if (this.f49188a) {
                return;
            }
            Log.d(this.f49190c, this.f49189b.getPath() + " locked");
        } catch (Throwable th4) {
            Log.w(this.f49190c, "lock error ", th4);
        }
    }

    public final void b() {
        FileLock fileLock = this.f49193f;
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (Throwable th2) {
                Log.w(this.f49190c, "unlock failed: " + this.f49189b.getPath(), th2);
            }
            this.f49193f = null;
        }
        FileChannel fileChannel = this.f49192e;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (Throwable th3) {
                Log.w(this.f49190c, "close failed", th3);
            }
        }
        this.f49192e = null;
        RandomAccessFile randomAccessFile = this.f49191d;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Throwable th4) {
                Log.w(this.f49190c, "close failed", th4);
            }
        }
        this.f49191d = null;
        if (this.f49188a) {
            return;
        }
        Log.d(this.f49190c, this.f49189b.getPath() + " unlocked");
    }
}
