package g7;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Debug;
import android.os.Process;
import android.util.DisplayMetrics;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile b f13545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile a f13546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile h7.a f13547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile C0125c f13548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile j7.a f13549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile d f13550f;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13551a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f13552b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f13553c = -1.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f13554d = -1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f13555e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f13556f = -1;
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f13557a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f13558b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13559c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f13560d = SplashScreen.track.spmD;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f13561e = -1;
    }

    /* JADX INFO: renamed from: g7.c$c, reason: collision with other inner class name */
    public class C0125c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f13562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f13563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f13564c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f13565d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f13566e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f13567f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f13568g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f13569h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f13570i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f13571j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f13572k = -1;
    }

    public class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f13574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13575c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13573a = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f13576d = -1;
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f13577a;

        static {
            c cVar = new c();
            cVar.f13547c = new h7.a(Process.myPid(), l7.b.f14582b);
            f13577a = cVar;
        }
    }

    public static int a(int[] iArr, int i10) {
        if (-1 == i10) {
            return -1;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= iArr.length) {
                i11 = -1;
                break;
            }
            if (i10 >= iArr[i11]) {
                break;
            }
            i11++;
        }
        return (i11 != -1 || i10 < 0) ? i11 : iArr.length;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0124  */
    /* JADX WARN: Code duplicated, block: B:118:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x00f4 A[EDGE_INSN: B:143:0x00f4->B:83:0x00f4 BREAK  A[LOOP:0: B:76:0x00e5->B:81:0x00ef], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ef A[LOOP:0: B:76:0x00e5->B:81:0x00ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:86:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:88:0x0102  */
    /* JADX WARN: Code duplicated, block: B:90:0x0105  */
    /* JADX WARN: Code duplicated, block: B:91:0x0108  */
    /* JADX WARN: Code duplicated, block: B:94:0x010c  */
    /* JADX WARN: Code duplicated, block: B:96:0x010f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0111  */
    public final a b() {
        float f10;
        FileReader fileReader;
        int i10;
        int i11;
        if (l7.b.f14581a == null) {
            return new a();
        }
        if (this.f13546b == null) {
            float[] fArr = {1.9f, 1.8f, 1.7f, 1.5f, 1.4f, 1.2f, 1.0f, 0.9f, 0.8f};
            float[] fArr2 = {2.4f, 2.2f, 2.0f, 1.8f, 1.5f, 1.3f, 1.2f, 1.0f, 0.9f};
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            float f11 = 0.0f;
            float fRound = Float.MAX_VALUE;
            if (iAvailableProcessors <= 0) {
                f10 = 100.0f;
            } else {
                BufferedReader bufferedReader = null;
                try {
                    float[] fArr3 = new float[iAvailableProcessors];
                    BufferedReader bufferedReader2 = null;
                    float f12 = 0.0f;
                    float f13 = 0.0f;
                    for (int i12 = 0; i12 < iAvailableProcessors; i12++) {
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            f10 = 100.0f;
                            try {
                                sb2.append("/sys/devices/system/cpu/cpu");
                                sb2.append(i12);
                                sb2.append("/cpufreq/cpuinfo_max_freq");
                                File file = new File(sb2.toString());
                                if (file.exists()) {
                                    fileReader = new FileReader(file);
                                    try {
                                        BufferedReader bufferedReader3 = new BufferedReader(fileReader);
                                        try {
                                            String line = bufferedReader3.readLine();
                                            if (line != null) {
                                                float f14 = Long.parseLong(line) / 1000000.0f;
                                                fArr3[i12] = f14;
                                                if (f13 < f14) {
                                                    f13 = f14;
                                                }
                                                if (f12 > f14) {
                                                    f12 = f14;
                                                }
                                                f11 += f14;
                                            }
                                            float f15 = f13;
                                            float f16 = f11;
                                            float f17 = f12;
                                            try {
                                                try {
                                                    fileReader.close();
                                                } catch (IOException e10) {
                                                    e10.printStackTrace();
                                                }
                                                f12 = f17;
                                                f11 = f16;
                                                f13 = f15;
                                                bufferedReader2 = bufferedReader3;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                bufferedReader = bufferedReader3;
                                                f11 = f15;
                                                try {
                                                    th.printStackTrace();
                                                    if (bufferedReader != null) {
                                                        try {
                                                            bufferedReader.close();
                                                        } catch (IOException e11) {
                                                            e11.printStackTrace();
                                                        }
                                                    }
                                                    if (fileReader != null) {
                                                        try {
                                                            fileReader.close();
                                                        } catch (IOException e12) {
                                                            e12.printStackTrace();
                                                        }
                                                    }
                                                    if (iAvailableProcessors < 8) {
                                                        fArr = fArr2;
                                                    }
                                                    i10 = 0;
                                                    while (true) {
                                                        if (i10 >= fArr.length) {
                                                            i10 = 9;
                                                            break;
                                                        }
                                                        if (f11 >= fArr[i10]) {
                                                            break;
                                                        }
                                                        i10++;
                                                    }
                                                    i11 = 10;
                                                    int i13 = 10 - i10;
                                                    if (iAvailableProcessors < 16) {
                                                        if (iAvailableProcessors >= 8) {
                                                            i11 = 9;
                                                        } else {
                                                            i11 = 6;
                                                            if (iAvailableProcessors >= 6) {
                                                                i11 = 8;
                                                            } else if (iAvailableProcessors < 4) {
                                                                if (iAvailableProcessors >= 2) {
                                                                    i11 = 4;
                                                                } else {
                                                                    i11 = 0;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    int i14 = (int) ((i11 * 0.4f) + (i13 * 0.6f));
                                                    if (this.f13547c == null) {
                                                        this.f13547c = new h7.a(Process.myPid(), l7.b.f14582b);
                                                    }
                                                    this.f13546b = new a();
                                                    this.f13546b.f13551a = iAvailableProcessors;
                                                    this.f13546b.f13552b = fRound;
                                                    this.f13546b.getClass();
                                                    this.f13546b.f13555e = a(new int[]{8, 5}, i14);
                                                    a aVar = this.f13546b;
                                                    h7.a aVar2 = this.f13547c;
                                                    ReentrantReadWriteLock reentrantReadWriteLock = aVar2.f13706r;
                                                    reentrantReadWriteLock.readLock().lock();
                                                    float f18 = aVar2.f13703o;
                                                    reentrantReadWriteLock.readLock().unlock();
                                                    aVar.f13553c = f18;
                                                    a aVar3 = this.f13546b;
                                                    h7.a aVar4 = this.f13547c;
                                                    ReentrantReadWriteLock reentrantReadWriteLock2 = aVar4.f13705q;
                                                    reentrantReadWriteLock2.readLock().lock();
                                                    float f19 = aVar4.f13702n;
                                                    reentrantReadWriteLock2.readLock().unlock();
                                                    aVar3.f13554d = f19;
                                                    this.f13546b.f13556f = a(new int[]{90, 60, 20}, (int) (f10 - this.f13546b.f13554d));
                                                    return this.f13546b;
                                                } catch (Throwable th3) {
                                                    if (bufferedReader != null) {
                                                        try {
                                                            bufferedReader.close();
                                                        } catch (IOException e13) {
                                                            e13.printStackTrace();
                                                        }
                                                    }
                                                    if (fileReader == null) {
                                                        throw th3;
                                                    }
                                                    try {
                                                        fileReader.close();
                                                        throw th3;
                                                    } catch (IOException e14) {
                                                        e14.printStackTrace();
                                                        throw th3;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            bufferedReader = bufferedReader3;
                                            f11 = f13;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        f11 = f13;
                                        bufferedReader = bufferedReader2;
                                        th.printStackTrace();
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        if (fileReader != null) {
                                            fileReader.close();
                                        }
                                        if (iAvailableProcessors < 8) {
                                            fArr = fArr2;
                                        }
                                        i10 = 0;
                                        while (true) {
                                            if (i10 >= fArr.length) {
                                                i10 = 9;
                                                break;
                                            }
                                            if (f11 >= fArr[i10]) {
                                                break;
                                                break;
                                            }
                                            i10++;
                                        }
                                        i11 = 10;
                                        int i15 = 10 - i10;
                                        if (iAvailableProcessors < 16) {
                                            if (iAvailableProcessors >= 8) {
                                                i11 = 9;
                                            } else {
                                                i11 = 6;
                                                if (iAvailableProcessors >= 6) {
                                                    i11 = 8;
                                                } else if (iAvailableProcessors < 4) {
                                                    if (iAvailableProcessors >= 2) {
                                                        i11 = 4;
                                                    } else {
                                                        i11 = 0;
                                                    }
                                                }
                                            }
                                        }
                                        int i16 = (int) ((i11 * 0.4f) + (i15 * 0.6f));
                                        if (this.f13547c == null) {
                                            this.f13547c = new h7.a(Process.myPid(), l7.b.f14582b);
                                        }
                                        this.f13546b = new a();
                                        this.f13546b.f13551a = iAvailableProcessors;
                                        this.f13546b.f13552b = fRound;
                                        this.f13546b.getClass();
                                        this.f13546b.f13555e = a(new int[]{8, 5}, i16);
                                        a aVar5 = this.f13546b;
                                        h7.a aVar6 = this.f13547c;
                                        ReentrantReadWriteLock reentrantReadWriteLock3 = aVar6.f13706r;
                                        reentrantReadWriteLock3.readLock().lock();
                                        float f110 = aVar6.f13703o;
                                        reentrantReadWriteLock3.readLock().unlock();
                                        aVar5.f13553c = f110;
                                        a aVar7 = this.f13546b;
                                        h7.a aVar8 = this.f13547c;
                                        ReentrantReadWriteLock reentrantReadWriteLock4 = aVar8.f13705q;
                                        reentrantReadWriteLock4.readLock().lock();
                                        float f111 = aVar8.f13702n;
                                        reentrantReadWriteLock4.readLock().unlock();
                                        aVar7.f13554d = f111;
                                        this.f13546b.f13556f = a(new int[]{90, 60, 20}, (int) (f10 - this.f13546b.f13554d));
                                        return this.f13546b;
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                fileReader = null;
                                f11 = f13;
                                bufferedReader = bufferedReader2;
                                th.printStackTrace();
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (fileReader != null) {
                                    fileReader.close();
                                }
                                if (iAvailableProcessors < 8) {
                                    fArr = fArr2;
                                }
                                i10 = 0;
                                while (true) {
                                    if (i10 >= fArr.length) {
                                        i10 = 9;
                                        break;
                                    }
                                    if (f11 >= fArr[i10]) {
                                        break;
                                        break;
                                    }
                                    i10++;
                                }
                                i11 = 10;
                                int i17 = 10 - i10;
                                if (iAvailableProcessors < 16) {
                                    if (iAvailableProcessors >= 8) {
                                        i11 = 9;
                                    } else {
                                        i11 = 6;
                                        if (iAvailableProcessors >= 6) {
                                            i11 = 8;
                                        } else if (iAvailableProcessors < 4) {
                                            if (iAvailableProcessors >= 2) {
                                                i11 = 4;
                                            } else {
                                                i11 = 0;
                                            }
                                        }
                                    }
                                }
                                int i18 = (int) ((i11 * 0.4f) + (i17 * 0.6f));
                                if (this.f13547c == null) {
                                    this.f13547c = new h7.a(Process.myPid(), l7.b.f14582b);
                                }
                                this.f13546b = new a();
                                this.f13546b.f13551a = iAvailableProcessors;
                                this.f13546b.f13552b = fRound;
                                this.f13546b.getClass();
                                this.f13546b.f13555e = a(new int[]{8, 5}, i18);
                                a aVar9 = this.f13546b;
                                h7.a aVar10 = this.f13547c;
                                ReentrantReadWriteLock reentrantReadWriteLock5 = aVar10.f13706r;
                                reentrantReadWriteLock5.readLock().lock();
                                float f112 = aVar10.f13703o;
                                reentrantReadWriteLock5.readLock().unlock();
                                aVar9.f13553c = f112;
                                a aVar11 = this.f13546b;
                                h7.a aVar12 = this.f13547c;
                                ReentrantReadWriteLock reentrantReadWriteLock6 = aVar12.f13705q;
                                reentrantReadWriteLock6.readLock().lock();
                                float f113 = aVar12.f13702n;
                                reentrantReadWriteLock6.readLock().unlock();
                                aVar11.f13554d = f113;
                                this.f13546b.f13556f = a(new int[]{90, 60, 20}, (int) (f10 - this.f13546b.f13554d));
                                return this.f13546b;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            f10 = 100.0f;
                            fileReader = null;
                            f11 = f13;
                            bufferedReader = bufferedReader2;
                            th.printStackTrace();
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (fileReader != null) {
                                fileReader.close();
                            }
                            if (iAvailableProcessors < 8) {
                                fArr = fArr2;
                            }
                            i10 = 0;
                            while (true) {
                                if (i10 >= fArr.length) {
                                    i10 = 9;
                                    break;
                                }
                                if (f11 >= fArr[i10]) {
                                    break;
                                    break;
                                }
                                i10++;
                            }
                            i11 = 10;
                            int i19 = 10 - i10;
                            if (iAvailableProcessors < 16) {
                                if (iAvailableProcessors >= 8) {
                                    i11 = 9;
                                } else {
                                    i11 = 6;
                                    if (iAvailableProcessors >= 6) {
                                        i11 = 8;
                                    } else if (iAvailableProcessors < 4) {
                                        if (iAvailableProcessors >= 2) {
                                            i11 = 4;
                                        } else {
                                            i11 = 0;
                                        }
                                    }
                                }
                            }
                            int i110 = (int) ((i11 * 0.4f) + (i19 * 0.6f));
                            if (this.f13547c == null) {
                                this.f13547c = new h7.a(Process.myPid(), l7.b.f14582b);
                            }
                            this.f13546b = new a();
                            this.f13546b.f13551a = iAvailableProcessors;
                            this.f13546b.f13552b = fRound;
                            this.f13546b.getClass();
                            this.f13546b.f13555e = a(new int[]{8, 5}, i110);
                            a aVar13 = this.f13546b;
                            h7.a aVar14 = this.f13547c;
                            ReentrantReadWriteLock reentrantReadWriteLock7 = aVar14.f13706r;
                            reentrantReadWriteLock7.readLock().lock();
                            float f114 = aVar14.f13703o;
                            reentrantReadWriteLock7.readLock().unlock();
                            aVar13.f13553c = f114;
                            a aVar15 = this.f13546b;
                            h7.a aVar16 = this.f13547c;
                            ReentrantReadWriteLock reentrantReadWriteLock8 = aVar16.f13705q;
                            reentrantReadWriteLock8.readLock().lock();
                            float f115 = aVar16.f13702n;
                            reentrantReadWriteLock8.readLock().unlock();
                            aVar15.f13554d = f115;
                            this.f13546b.f13556f = a(new int[]{90, 60, 20}, (int) (f10 - this.f13546b.f13554d));
                            return this.f13546b;
                        }
                    }
                    f10 = 100.0f;
                    fRound = Math.round((f11 * 100.0f) / iAvailableProcessors) / 100;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException e15) {
                            e15.printStackTrace();
                        }
                    }
                    f11 = f13;
                } catch (Throwable th8) {
                    th = th8;
                    f10 = 100.0f;
                    fileReader = null;
                }
            }
            if (iAvailableProcessors < 8) {
                fArr = fArr2;
            }
            i10 = 0;
            while (true) {
                if (i10 >= fArr.length) {
                    i10 = 9;
                    break;
                }
                if (f11 >= fArr[i10]) {
                    break;
                    break;
                }
                i10++;
            }
            i11 = 10;
            int i111 = 10 - i10;
            if (iAvailableProcessors < 16) {
                if (iAvailableProcessors >= 8) {
                    i11 = 9;
                } else {
                    i11 = 6;
                    if (iAvailableProcessors >= 6) {
                        i11 = 8;
                    } else if (iAvailableProcessors < 4) {
                        if (iAvailableProcessors >= 2) {
                            i11 = 4;
                        } else {
                            i11 = 0;
                        }
                    }
                }
            }
            int i112 = (int) ((i11 * 0.4f) + (i111 * 0.6f));
            if (this.f13547c == null) {
                this.f13547c = new h7.a(Process.myPid(), l7.b.f14582b);
            }
            this.f13546b = new a();
            this.f13546b.f13551a = iAvailableProcessors;
            this.f13546b.f13552b = fRound;
            this.f13546b.getClass();
            this.f13546b.f13555e = a(new int[]{8, 5}, i112);
        } else {
            f10 = 100.0f;
        }
        a aVar17 = this.f13546b;
        h7.a aVar18 = this.f13547c;
        ReentrantReadWriteLock reentrantReadWriteLock9 = aVar18.f13706r;
        reentrantReadWriteLock9.readLock().lock();
        float f116 = aVar18.f13703o;
        reentrantReadWriteLock9.readLock().unlock();
        aVar17.f13553c = f116;
        a aVar19 = this.f13546b;
        h7.a aVar110 = this.f13547c;
        ReentrantReadWriteLock reentrantReadWriteLock10 = aVar110.f13705q;
        reentrantReadWriteLock10.readLock().lock();
        float f117 = aVar110.f13702n;
        reentrantReadWriteLock10.readLock().unlock();
        aVar19.f13554d = f117;
        this.f13546b.f13556f = a(new int[]{90, 60, 20}, (int) (f10 - this.f13546b.f13554d));
        return this.f13546b;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0093  */
    public final b c() {
        i7.a aVar;
        float f10;
        int i10;
        if (l7.b.f14581a == null) {
            return new b();
        }
        if (this.f13545a == null) {
            Application application = l7.b.f14581a;
            if (application == null) {
                aVar = null;
            } else {
                i7.a aVar2 = i7.a.f13989d;
                if (aVar2 == null) {
                    DisplayMetrics displayMetrics = application.getResources().getDisplayMetrics();
                    aVar2 = new i7.a();
                    i7.a.f13989d = aVar2;
                    aVar2.f13990a = displayMetrics.density;
                    aVar2.f13992c = displayMetrics.heightPixels;
                    aVar2.f13991b = displayMetrics.widthPixels;
                }
                aVar = aVar2;
            }
            this.f13545a = new b();
            this.f13545a.f13557a = aVar.f13990a;
            this.f13545a.f13559c = aVar.f13992c;
            this.f13545a.f13558b = aVar.f13991b;
            Application application2 = l7.b.f14581a;
            if (application2 == null) {
                f10 = 0.0f;
                i10 = 0;
            } else {
                try {
                    String glEsVersion = ((ActivityManager) application2.getSystemService("activity")).getDeviceConfigurationInfo().getGlEsVersion();
                    f10 = glEsVersion != null ? Float.parseFloat(glEsVersion) : 2.0f;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    f10 = 2.0f;
                }
                double d10 = f10;
                if (d10 > 4.0d) {
                    i10 = 10;
                } else if (d10 >= 4.0d) {
                    i10 = 9;
                } else if (d10 >= 3.2d) {
                    i10 = 8;
                } else if (d10 >= 3.1d) {
                    i10 = 7;
                } else if (d10 >= 3.0d) {
                    i10 = 6;
                } else if (d10 >= 2.0d) {
                    i10 = 3;
                } else {
                    i10 = 8;
                }
            }
            this.f13545a.f13560d = String.valueOf(f10);
            this.f13545a.f13561e = a(new int[]{8, 6}, i10);
        }
        return this.f13545a;
    }

    public final C0125c d() {
        if (l7.b.f14581a == null) {
            return new C0125c();
        }
        if (this.f13548d == null) {
            this.f13548d = new C0125c();
            this.f13549e = new j7.a();
        }
        try {
            this.f13549e.getClass();
            long[] jArrA = j7.a.a();
            this.f13548d.f13562a = jArrA[0];
            this.f13548d.f13563b = jArrA[1];
            this.f13549e.getClass();
            long[] jArr = {Runtime.getRuntime().maxMemory() >> 10, (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) >> 10};
            this.f13548d.f13564c = jArr[0];
            C0125c c0125c = this.f13548d;
            long j10 = jArr[1];
            c0125c.f13565d = j10;
            long j11 = jArr[0];
            int i10 = j11 != 0 ? (int) ((j10 * 100.0d) / j11) : -1;
            this.f13549e.getClass();
            long[] jArr2 = {Debug.getNativeHeapSize() >> 10, (Debug.getNativeHeapAllocatedSize() - Debug.getNativeHeapFreeSize()) >> 10};
            this.f13548d.f13566e = jArr2[0];
            C0125c c0125c2 = this.f13548d;
            long j12 = jArr2[1];
            c0125c2.f13567f = j12;
            long j13 = jArr2[0];
            int i11 = j13 != 0 ? (int) ((j12 * 100.0d) / j13) : -1;
            j7.a aVar = this.f13549e;
            Application application = l7.b.f14581a;
            int iMyPid = Process.myPid();
            aVar.getClass();
            long[] jArrB = j7.a.b(application, iMyPid);
            this.f13548d.f13568g = jArrB[0];
            this.f13548d.f13569h = jArrB[1];
            this.f13548d.f13570i = jArrB[2];
            this.f13548d.f13571j = a(new int[]{5242880, 2621440}, (int) this.f13548d.f13562a);
            this.f13548d.f13572k = Math.round((a(new int[]{70, 50, 30}, 100 - i10) + a(new int[]{60, 40, 20}, 100 - i11)) / 2.0f);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return this.f13548d;
    }

    @Deprecated
    public final d e() {
        if (l7.b.f14581a == null) {
            return new d();
        }
        if (this.f13550f == null) {
            this.f13550f = new d();
            if (this.f13548d == null) {
                d();
            }
            if (this.f13546b == null) {
                b();
            }
            if (this.f13545a == null) {
                c();
            }
            this.f13550f.f13574b = Math.round(((this.f13545a.f13561e * 0.6f) + ((this.f13546b.f13555e * 1.5f) + (this.f13548d.f13571j * 0.9f))) / 3.0f);
            this.f13550f.f13576d = Math.round((this.f13548d.f13572k + this.f13546b.f13556f) / 2.0f);
        } else {
            if (this.f13548d == null) {
                d();
            }
            if (this.f13546b == null) {
                b();
            }
            if (this.f13545a == null) {
                c();
            }
            this.f13550f.f13576d = Math.round(((this.f13546b.f13556f * 1.2f) + (this.f13548d.f13572k * 0.8f)) / 2.0f);
        }
        return this.f13550f;
    }
}
