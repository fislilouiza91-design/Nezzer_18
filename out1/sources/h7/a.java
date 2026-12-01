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
    public static final int[] f13687y = {32, 544, 32, 32, 32, 32, 32, 32, 32, 8224, 32, 8224, 32, 8224, 8224};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f13688z = {288, 8224, 8224, 8224, 8224, 8224, 8224, 8224};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f13689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f13690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f13691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f13692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f13693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f13694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f13695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f13696h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13697i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Method f13700l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f13701m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Handler f13704p;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long[] f13698j = new long[4];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long[] f13699k = new long[7];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f13702n = -1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f13703o = -1.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ReentrantReadWriteLock f13705q = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ReentrantReadWriteLock f13706r = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f13707s = 7000;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f13708t = 2000;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile boolean f13709u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile boolean f13710v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public volatile double f13711w = 0.0d;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public volatile double f13712x = 0.0d;

    public a(int i10, Handler handler) {
        if (handler != null) {
            this.f13704p = handler;
        } else {
            this.f13704p = new Handler(a0.b("CpuTracker").getLooper());
        }
        try {
            this.f13701m = "/proc/" + i10 + "/stat";
            Method method = Process.class.getMethod("readProcFile", String.class, int[].class, String[].class, long[].class, float[].class);
            this.f13700l = method;
            method.setAccessible(true);
            if (Build.VERSION.SDK_INT < 26) {
                this.f13704p.post(this);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void a(RandomAccessFile randomAccessFile) {
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }

    public final void b(long j10) {
        if (Build.VERSION.SDK_INT < 26) {
            this.f13704p.removeCallbacks(this);
            if (j10 <= 0) {
                this.f13709u = false;
                return;
            }
            this.f13707s = j10;
            this.f13704p.postDelayed(this, j10);
            this.f13709u = true;
        }
    }

    public final void c() {
        RandomAccessFile randomAccessFile;
        this.f13705q.writeLock().lock();
        RandomAccessFile randomAccessFile2 = null;
        if (this.f13710v) {
            this.f13710v = false;
            try {
                RandomAccessFile randomAccessFile3 = new RandomAccessFile("/proc/stat", "r");
                try {
                    String[] strArrSplit = randomAccessFile3.readLine().split(" ");
                    this.f13712x = Double.parseDouble(strArrSplit[5]);
                    this.f13711w = Double.parseDouble(strArrSplit[2]) + Double.parseDouble(strArrSplit[3]) + Double.parseDouble(strArrSplit[4]) + Double.parseDouble(strArrSplit[6]) + Double.parseDouble(strArrSplit[8]) + Double.parseDouble(strArrSplit[7]);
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
                    double d10 = Double.parseDouble(strArrSplit2[5]);
                    double d11 = Double.parseDouble(strArrSplit2[2]) + Double.parseDouble(strArrSplit2[3]) + Double.parseDouble(strArrSplit2[4]) + Double.parseDouble(strArrSplit2[6]) + Double.parseDouble(strArrSplit2[8]) + Double.parseDouble(strArrSplit2[7]);
                    double d12 = d11 + d10;
                    double d13 = 0.0d;
                    if (0.0d != d12 - (this.f13711w + this.f13712x)) {
                        randomAccessFile = randomAccessFile4;
                        try {
                            double dDoubleValue = new BigDecimal(Double.toString((d11 - this.f13711w) * 100.0d)).divide(new BigDecimal(Double.toString(d12 - (this.f13711w + this.f13712x))), 2, 1).doubleValue();
                            if (dDoubleValue < 0.0d) {
                                d13 = 0.0d;
                            } else {
                                d13 = dDoubleValue > 100.0d ? 100.0d : dDoubleValue;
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
                    this.f13711w = d11;
                    this.f13712x = d10;
                    this.f13702n = (float) d13;
                    a(randomAccessFile);
                } catch (Throwable th7) {
                    th = th7;
                    randomAccessFile = randomAccessFile4;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        }
        this.f13705q.writeLock().unlock();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [long[]] */
    /* JADX WARN: Type inference failed for: r8v1 */
    public final void d() throws Throwable {
        ReentrantReadWriteLock reentrantReadWriteLock;
        Object obj = this.f13701m;
        ReentrantReadWriteLock reentrantReadWriteLock2 = this.f13699k;
        long[] jArr = this.f13698j;
        Method method = this.f13700l;
        if (method == null || obj == null) {
            Objects.toString(method);
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock3 = this.f13706r;
        reentrantReadWriteLock3.writeLock().lock();
        try {
            try {
                if (((Boolean) method.invoke(null, obj, f13687y, null, jArr, null)).booleanValue() && ((Boolean) method.invoke(null, "/proc/stat", f13688z, 0, reentrantReadWriteLock2, 0)).booleanValue()) {
                    int i10 = (int) (jArr[2] - this.f13695g);
                    int i11 = (int) (jArr[3] - this.f13696h);
                    long j10 = reentrantReadWriteLock2[0] + reentrantReadWriteLock2[1];
                    long j11 = reentrantReadWriteLock2[2];
                    long j12 = reentrantReadWriteLock2[3];
                    long j13 = reentrantReadWriteLock2[4];
                    long j14 = reentrantReadWriteLock2[5];
                    long j15 = reentrantReadWriteLock2[6];
                    int i12 = (int) (j10 - this.f13689a);
                    int i13 = (int) (j11 - this.f13690b);
                    int i14 = (int) (j13 - this.f13691c);
                    int i15 = (int) (j14 - this.f13692d);
                    int i16 = (int) (j15 - this.f13693e);
                    int i17 = (int) (j12 - this.f13694f);
                    if (i17 <= 1) {
                        i17 = this.f13697i;
                    }
                    int i18 = i12 + i13 + i14 + i15 + i16 + i17;
                    if (i18 > 1) {
                        this.f13703o = l7.a.i((i10 + i11) * 100, i18);
                    }
                    reentrantReadWriteLock = reentrantReadWriteLock3;
                    try {
                        this.f13695g = jArr[2];
                        this.f13696h = jArr[3];
                        this.f13689a = j10;
                        this.f13690b = j11;
                        this.f13694f = j12;
                        this.f13691c = j13;
                        this.f13692d = j14;
                        this.f13693e = j15;
                        this.f13697i = i17;
                    } catch (Exception e10) {
                        e = e10;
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
        } catch (Exception e11) {
            e = e11;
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
            if (this.f13710v) {
                this.f13704p.postDelayed(this, this.f13708t);
            } else if (this.f13709u) {
                this.f13704p.postDelayed(this, this.f13707s);
            }
            c();
            d();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
