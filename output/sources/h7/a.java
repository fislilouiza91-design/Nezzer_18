package h7;

import android.os.Build;
import android.os.Handler;
import android.os.Process;
import androidx.core.app.a0;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f54423y = {32, 544, 32, 32, 32, 32, 32, 32, 32, 8224, 32, 8224, 32, 8224, 8224};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f54424z = {288, 8224, 8224, 8224, 8224, 8224, 8224, 8224};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f54425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f54426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f54427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f54428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f54429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f54430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f54431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f54432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f54433i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Method f54436l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f54437m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Handler f54440p;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long[] f54434j = new long[4];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long[] f54435k = new long[7];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f54438n = -1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f54439o = -1.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ReentrantReadWriteLock f54441q = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ReentrantReadWriteLock f54442r = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f54443s = 7000;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f54444t = 2000;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile boolean f54445u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile boolean f54446v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public volatile double f54447w = 0.0d;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public volatile double f54448x = 0.0d;

    public a(int i12, Handler handler) {
        if (handler != null) {
            this.f54440p = handler;
        } else {
            this.f54440p = new Handler(a0.b("CpuTracker").getLooper());
        }
        try {
            this.f54437m = "/proc/" + i12 + "/stat";
            Method method = Process.class.getMethod("readProcFile", String.class, int[].class, String[].class, long[].class, float[].class);
            this.f54436l = method;
            method.setAccessible(true);
            if (Build.VERSION.SDK_INT < 26) {
                this.f54440p.post(this);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void a(RandomAccessFile randomAccessFile) {
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        }
    }

    public final void b(long j12) {
        if (Build.VERSION.SDK_INT < 26) {
            this.f54440p.removeCallbacks(this);
            if (j12 <= 0) {
                this.f54445u = false;
                return;
            }
            this.f54443s = j12;
            this.f54440p.postDelayed(this, j12);
            this.f54445u = true;
        }
    }

    public final void c() {
        RandomAccessFile randomAccessFile;
        this.f54441q.writeLock().lock();
        RandomAccessFile randomAccessFile2 = null;
        if (this.f54446v) {
            this.f54446v = false;
            try {
                RandomAccessFile randomAccessFile3 = new RandomAccessFile("/proc/stat", "r");
                try {
                    String[] strArrSplit = randomAccessFile3.readLine().split(" ");
                    this.f54448x = Double.parseDouble(strArrSplit[5]);
                    this.f54447w = Double.parseDouble(strArrSplit[2]) + Double.parseDouble(strArrSplit[3]) + Double.parseDouble(strArrSplit[4]) + Double.parseDouble(strArrSplit[6]) + Double.parseDouble(strArrSplit[8]) + Double.parseDouble(strArrSplit[7]);
                    a(randomAccessFile3);
                } catch (Throwable th2) {
                    th = th2;
                    randomAccessFile2 = randomAccessFile3;
                    try {
                        th.printStackTrace();
                        a(randomAccessFile2);
                    } catch (Throwable th3) {
                        a(randomAccessFile2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            try {
                RandomAccessFile randomAccessFile4 = new RandomAccessFile("/proc/stat", "r");
                try {
                    String[] strArrSplit2 = randomAccessFile4.readLine().split(" ");
                    double d12 = Double.parseDouble(strArrSplit2[5]);
                    double d13 = Double.parseDouble(strArrSplit2[2]) + Double.parseDouble(strArrSplit2[3]) + Double.parseDouble(strArrSplit2[4]) + Double.parseDouble(strArrSplit2[6]) + Double.parseDouble(strArrSplit2[8]) + Double.parseDouble(strArrSplit2[7]);
                    double d14 = d13 + d12;
                    double d15 = 0.0d;
                    if (0.0d != d14 - (this.f54447w + this.f54448x)) {
                        randomAccessFile = randomAccessFile4;
                        try {
                            double dDoubleValue = new BigDecimal(Double.toString((d13 - this.f54447w) * 100.0d)).divide(new BigDecimal(Double.toString(d14 - (this.f54447w + this.f54448x))), 2, 1).doubleValue();
                            if (dDoubleValue < 0.0d) {
                                d15 = 0.0d;
                            } else {
                                d15 = dDoubleValue > 100.0d ? 100.0d : dDoubleValue;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            randomAccessFile2 = randomAccessFile;
                            try {
                                th.printStackTrace();
                                a(randomAccessFile2);
                            } catch (Throwable th6) {
                                a(randomAccessFile2);
                                throw th6;
                            }
                        }
                    } else {
                        randomAccessFile = randomAccessFile4;
                    }
                    this.f54447w = d13;
                    this.f54448x = d12;
                    this.f54438n = (float) d15;
                    a(randomAccessFile);
                } catch (Throwable th7) {
                    th = th7;
                    randomAccessFile = randomAccessFile4;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        }
        this.f54441q.writeLock().unlock();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [long[]] */
    /* JADX WARN: Type inference failed for: r8v1 */
    public final void d() throws Throwable {
        ReentrantReadWriteLock reentrantReadWriteLock;
        Object obj = this.f54437m;
        ReentrantReadWriteLock reentrantReadWriteLock2 = this.f54435k;
        long[] jArr = this.f54434j;
        Method method = this.f54436l;
        if (method == null || obj == null) {
            Objects.toString(method);
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock3 = this.f54442r;
        reentrantReadWriteLock3.writeLock().lock();
        try {
            try {
                if (((Boolean) method.invoke(null, obj, f54423y, null, jArr, null)).booleanValue() && ((Boolean) method.invoke(null, "/proc/stat", f54424z, 0, reentrantReadWriteLock2, 0)).booleanValue()) {
                    int i12 = (int) (jArr[2] - this.f54431g);
                    int i13 = (int) (jArr[3] - this.f54432h);
                    long j12 = reentrantReadWriteLock2[0] + reentrantReadWriteLock2[1];
                    long j13 = reentrantReadWriteLock2[2];
                    long j14 = reentrantReadWriteLock2[3];
                    long j15 = reentrantReadWriteLock2[4];
                    long j16 = reentrantReadWriteLock2[5];
                    long j17 = reentrantReadWriteLock2[6];
                    int i14 = (int) (j12 - this.f54425a);
                    int i15 = (int) (j13 - this.f54426b);
                    int i16 = (int) (j15 - this.f54427c);
                    int i17 = (int) (j16 - this.f54428d);
                    int i18 = (int) (j17 - this.f54429e);
                    int i19 = (int) (j14 - this.f54430f);
                    if (i19 <= 1) {
                        i19 = this.f54433i;
                    }
                    int i22 = i14 + i15 + i16 + i17 + i18 + i19;
                    if (i22 > 1) {
                        this.f54439o = l7.a.i((i12 + i13) * 100, i22);
                    }
                    reentrantReadWriteLock = reentrantReadWriteLock3;
                    try {
                        this.f54431g = jArr[2];
                        this.f54432h = jArr[3];
                        this.f54425a = j12;
                        this.f54426b = j13;
                        this.f54430f = j14;
                        this.f54427c = j15;
                        this.f54428d = j16;
                        this.f54429e = j17;
                        this.f54433i = i19;
                    } catch (Exception e12) {
                        e = e12;
                        e.printStackTrace();
                        reentrantReadWriteLock.writeLock().unlock();
                        return;
                    }
                } else {
                    reentrantReadWriteLock = reentrantReadWriteLock3;
                }
                reentrantReadWriteLock.writeLock().unlock();
            } catch (Throwable th2) {
                th = th2;
                reentrantReadWriteLock2.writeLock().unlock();
                throw th;
            }
        } catch (Exception e13) {
            e = e13;
            reentrantReadWriteLock = reentrantReadWriteLock3;
        } catch (Throwable th3) {
            th = th3;
            reentrantReadWriteLock2 = reentrantReadWriteLock3;
            reentrantReadWriteLock2.writeLock().unlock();
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f54446v) {
                this.f54440p.postDelayed(this, this.f54444t);
            } else if (this.f54445u) {
                this.f54440p.postDelayed(this, this.f54443s);
            }
            c();
            d();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
