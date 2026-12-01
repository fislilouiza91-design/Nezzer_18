package com.alibaba.ut.abtest.push.util;

import android.annotation.SuppressLint;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class StatFsHelper {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static StatFsHelper f14951h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f14952i = TimeUnit.MINUTES.toMillis(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile File f14954b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile File f14956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile long f14957e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile StatFs f14953a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile StatFs f14955c = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f14959g = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ReentrantLock f14958f = new ReentrantLock();

    public enum StorageType {
        INTERNAL,
        EXTERNAL
    }

    public static StatFs c(StatFs statFs, File file) {
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            if (statFs == null) {
                return new StatFs(file.getAbsolutePath());
            }
            statFs.restat(file.getAbsolutePath());
            return statFs;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @SuppressLint({"DeprecatedMethod"})
    public final long a(StorageType storageType) {
        if (!this.f14959g) {
            this.f14958f.lock();
            try {
                if (!this.f14959g) {
                    this.f14954b = Environment.getDataDirectory();
                    this.f14956d = Environment.getExternalStorageDirectory();
                    b();
                    this.f14959g = true;
                }
                this.f14958f.unlock();
            } catch (Throwable th2) {
                this.f14958f.unlock();
                throw th2;
            }
        }
        if (this.f14958f.tryLock()) {
            try {
                if (SystemClock.uptimeMillis() - this.f14957e > f14952i) {
                    b();
                }
                this.f14958f.unlock();
            } catch (Throwable th3) {
                this.f14958f.unlock();
                throw th3;
            }
        }
        StatFs statFs = storageType == StorageType.INTERNAL ? this.f14953a : this.f14955c;
        if (statFs != null) {
            return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        }
        return 0L;
    }

    public final synchronized void b() {
        this.f14953a = c(this.f14953a, this.f14954b);
        this.f14955c = c(this.f14955c, this.f14956d);
        this.f14957e = SystemClock.uptimeMillis();
    }
}
