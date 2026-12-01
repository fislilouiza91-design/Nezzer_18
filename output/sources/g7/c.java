package g7;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Debug;
import android.os.Process;
import android.util.DisplayMetrics;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile b f53532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile a f53533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile h7.a f53534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile C0555c f53535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile j7.a f53536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile d f53537f;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f53538a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f53539b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f53540c = -1.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f53541d = -1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f53542e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f53543f = -1;
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f53544a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f53545b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f53546c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f53547d = "0";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f53548e = -1;
    }

    /* JADX INFO: renamed from: g7.c$c, reason: collision with other inner class name */
    public class C0555c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f53549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f53550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f53551c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f53552d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f53553e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f53554f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f53555g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f53556h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f53557i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f53558j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f53559k = -1;
    }

    public class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f53561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f53562c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f53560a = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f53563d = -1;
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f53564a;

        static {
            c cVar = new c();
            cVar.f53534c = new h7.a(Process.myPid(), l7.b.f60595b);
            f53564a = cVar;
        }
    }

    public static int a(int[] iArr, int i12) {
        if (-1 == i12) {
            return -1;
        }
        int i13 = 0;
        while (true) {
            if (i13 >= iArr.length) {
                i13 = -1;
                break;
            }
            if (i12 >= iArr[i13]) {
                break;
            }
            i13++;
        }
        return (i13 != -1 || i12 < 0) ? i13 : iArr.length;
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
        float f12;
        FileReader fileReader;
        int i12;
        int i13;
        if (l7.b.f60594a == null) {
            return new a();
        }
        if (this.f53533b == null) {
            float[] fArr = {1.9f, 1.8f, 1.7f, 1.5f, 1.4f, 1.2f, 1.0f, 0.9f, 0.8f};
            float[] fArr2 = {2.4f, 2.2f, 2.0f, 1.8f, 1.5f, 1.3f, 1.2f, 1.0f, 0.9f};
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            float f13 = 0.0f;
            float fRound = Float.MAX_VALUE;
            if (iAvailableProcessors <= 0) {
                f12 = 100.0f;
            } else {
                BufferedReader bufferedReader = null;
                try {
                    float[] fArr3 = new float[iAvailableProcessors];
                    BufferedReader bufferedReader2 = null;
                    float f14 = 0.0f;
                    float f15 = 0.0f;
                    for (int i14 = 0; i14 < iAvailableProcessors; i14++) {
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            f12 = 100.0f;
                            try {
                                sb2.append("/sys/devices/system/cpu/cpu");
                                sb2.append(i14);
                                sb2.append("/cpufreq/cpuinfo_max_freq");
                                File file = new File(sb2.toString());
                                if (file.exists()) {
                                    fileReader = new FileReader(file);
                                    try {
                                        BufferedReader bufferedReader3 = new BufferedReader(fileReader);
                                        try {
                                            String line = bufferedReader3.readLine();
                                            if (line != null) {
                                                float f16 = Long.parseLong(line) / 1000000.0f;
                                                fArr3[i14] = f16;
                                                if (f15 < f16) {
                                                    f15 = f16;
                                                }
                                                if (f14 > f16) {
                                                    f14 = f16;
                                                }
                                                f13 += f16;
                                            }
                                            float f17 = f15;
                                            float f18 = f13;
                                            float f19 = f14;
                                            try {
                                                try {
                                                    fileReader.close();
                                                } catch (IOException e12) {
                                                    e12.printStackTrace();
                                                }
                                                f14 = f19;
                                                f13 = f18;
                                                f15 = f17;
                                                bufferedReader2 = bufferedReader3;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                bufferedReader = bufferedReader3;
                                                f13 = f17;
                                                try {
                                                    th.printStackTrace();
                                                    if (bufferedReader != null) {
                                                        try {
                                                            bufferedReader.close();
                                                        } catch (IOException e13) {
                                                            e13.printStackTrace();
                                                        }
                                                    }
                                                    if (fileReader != null) {
                                                        try {
                                                            fileReader.close();
                                                        } catch (IOException e14) {
                                                            e14.printStackTrace();
                                                        }
                                                    }
                                                    if (iAvailableProcessors < 8) {
                                                        fArr = fArr2;
                                                    }
                                                    i12 = 0;
                                                    while (true) {
                                                        if (i12 >= fArr.length) {
                                                            i12 = 9;
                                                            break;
                                                        }
                                                        if (f13 >= fArr[i12]) {
                                                            break;
                                                        }
                                                        i12++;
                                                    }
                                                    i13 = 10;
                                                    int i15 = 10 - i12;
                                                    if (iAvailableProcessors < 16) {
                                                        if (iAvailableProcessors >= 8) {
                                                            i13 = 9;
                                                        } else {
                                                            i13 = 6;
                                                            if (iAvailableProcessors >= 6) {
                                                                i13 = 8;
                                                            } else if (iAvailableProcessors < 4) {
                                                                if (iAvailableProcessors >= 2) {
                                                                    i13 = 4;
                                                                } else {
                                                                    i13 = 0;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    int i16 = (int) ((i13 * 0.4f) + (i15 * 0.6f));
                                                    if (this.f53534c == null) {
                                                        this.f53534c = new h7.a(Process.myPid(), l7.b.f60595b);
                                                    }
                                                    this.f53533b = new a();
                                                    this.f53533b.f53538a = iAvailableProcessors;
                                                    this.f53533b.f53539b = fRound;
                                                    this.f53533b.getClass();
                                                    this.f53533b.f53542e = a(new int[]{8, 5}, i16);
                                                    a aVar = this.f53533b;
                                                    h7.a aVar2 = this.f53534c;
                                                    ReentrantReadWriteLock reentrantReadWriteLock = aVar2.f54442r;
                                                    reentrantReadWriteLock.readLock().lock();
                                                    float f22 = aVar2.f54439o;
                                                    reentrantReadWriteLock.readLock().unlock();
                                                    aVar.f53540c = f22;
                                                    a aVar3 = this.f53533b;
                                                    h7.a aVar4 = this.f53534c;
                                                    ReentrantReadWriteLock reentrantReadWriteLock2 = aVar4.f54441q;
                                                    reentrantReadWriteLock2.readLock().lock();
                                                    float f23 = aVar4.f54438n;
                                                    reentrantReadWriteLock2.readLock().unlock();
                                                    aVar3.f53541d = f23;
                                                    this.f53533b.f53543f = a(new int[]{90, 60, 20}, (int) (f12 - this.f53533b.f53541d));
                                                    return this.f53533b;
                                                } catch (Throwable th3) {
                                                    if (bufferedReader != null) {
                                                        try {
                                                            bufferedReader.close();
                                                        } catch (IOException e15) {
                                                            e15.printStackTrace();
                                                        }
                                                    }
                                                    if (fileReader == null) {
                                                        throw th3;
                                                    }
                                                    try {
                                                        fileReader.close();
                                                        throw th3;
                                                    } catch (IOException e16) {
                                                        e16.printStackTrace();
                                                        throw th3;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            bufferedReader = bufferedReader3;
                                            f13 = f15;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        f13 = f15;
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
                                        i12 = 0;
                                        while (true) {
                                            if (i12 >= fArr.length) {
                                                i12 = 9;
                                                break;
                                            }
                                            if (f13 >= fArr[i12]) {
                                                break;
                                                break;
                                            }
                                            i12++;
                                        }
                                        i13 = 10;
                                        int i17 = 10 - i12;
                                        if (iAvailableProcessors < 16) {
                                            if (iAvailableProcessors >= 8) {
                                                i13 = 9;
                                            } else {
                                                i13 = 6;
                                                if (iAvailableProcessors >= 6) {
                                                    i13 = 8;
                                                } else if (iAvailableProcessors < 4) {
                                                    if (iAvailableProcessors >= 2) {
                                                        i13 = 4;
                                                    } else {
                                                        i13 = 0;
                                                    }
                                                }
                                            }
                                        }
                                        int i18 = (int) ((i13 * 0.4f) + (i17 * 0.6f));
                                        if (this.f53534c == null) {
                                            this.f53534c = new h7.a(Process.myPid(), l7.b.f60595b);
                                        }
                                        this.f53533b = new a();
                                        this.f53533b.f53538a = iAvailableProcessors;
                                        this.f53533b.f53539b = fRound;
                                        this.f53533b.getClass();
                                        this.f53533b.f53542e = a(new int[]{8, 5}, i18);
                                        a aVar5 = this.f53533b;
                                        h7.a aVar6 = this.f53534c;
                                        ReentrantReadWriteLock reentrantReadWriteLock3 = aVar6.f54442r;
                                        reentrantReadWriteLock3.readLock().lock();
                                        float f24 = aVar6.f54439o;
                                        reentrantReadWriteLock3.readLock().unlock();
                                        aVar5.f53540c = f24;
                                        a aVar7 = this.f53533b;
                                        h7.a aVar8 = this.f53534c;
                                        ReentrantReadWriteLock reentrantReadWriteLock4 = aVar8.f54441q;
                                        reentrantReadWriteLock4.readLock().lock();
                                        float f25 = aVar8.f54438n;
                                        reentrantReadWriteLock4.readLock().unlock();
                                        aVar7.f53541d = f25;
                                        this.f53533b.f53543f = a(new int[]{90, 60, 20}, (int) (f12 - this.f53533b.f53541d));
                                        return this.f53533b;
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                fileReader = null;
                                f13 = f15;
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
                                i12 = 0;
                                while (true) {
                                    if (i12 >= fArr.length) {
                                        i12 = 9;
                                        break;
                                    }
                                    if (f13 >= fArr[i12]) {
                                        break;
                                        break;
                                    }
                                    i12++;
                                }
                                i13 = 10;
                                int i19 = 10 - i12;
                                if (iAvailableProcessors < 16) {
                                    if (iAvailableProcessors >= 8) {
                                        i13 = 9;
                                    } else {
                                        i13 = 6;
                                        if (iAvailableProcessors >= 6) {
                                            i13 = 8;
                                        } else if (iAvailableProcessors < 4) {
                                            if (iAvailableProcessors >= 2) {
                                                i13 = 4;
                                            } else {
                                                i13 = 0;
                                            }
                                        }
                                    }
                                }
                                int i110 = (int) ((i13 * 0.4f) + (i19 * 0.6f));
                                if (this.f53534c == null) {
                                    this.f53534c = new h7.a(Process.myPid(), l7.b.f60595b);
                                }
                                this.f53533b = new a();
                                this.f53533b.f53538a = iAvailableProcessors;
                                this.f53533b.f53539b = fRound;
                                this.f53533b.getClass();
                                this.f53533b.f53542e = a(new int[]{8, 5}, i110);
                                a aVar9 = this.f53533b;
                                h7.a aVar10 = this.f53534c;
                                ReentrantReadWriteLock reentrantReadWriteLock5 = aVar10.f54442r;
                                reentrantReadWriteLock5.readLock().lock();
                                float f26 = aVar10.f54439o;
                                reentrantReadWriteLock5.readLock().unlock();
                                aVar9.f53540c = f26;
                                a aVar11 = this.f53533b;
                                h7.a aVar12 = this.f53534c;
                                ReentrantReadWriteLock reentrantReadWriteLock6 = aVar12.f54441q;
                                reentrantReadWriteLock6.readLock().lock();
                                float f27 = aVar12.f54438n;
                                reentrantReadWriteLock6.readLock().unlock();
                                aVar11.f53541d = f27;
                                this.f53533b.f53543f = a(new int[]{90, 60, 20}, (int) (f12 - this.f53533b.f53541d));
                                return this.f53533b;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            f12 = 100.0f;
                            fileReader = null;
                            f13 = f15;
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
                            i12 = 0;
                            while (true) {
                                if (i12 >= fArr.length) {
                                    i12 = 9;
                                    break;
                                }
                                if (f13 >= fArr[i12]) {
                                    break;
                                    break;
                                }
                                i12++;
                            }
                            i13 = 10;
                            int i111 = 10 - i12;
                            if (iAvailableProcessors < 16) {
                                if (iAvailableProcessors >= 8) {
                                    i13 = 9;
                                } else {
                                    i13 = 6;
                                    if (iAvailableProcessors >= 6) {
                                        i13 = 8;
                                    } else if (iAvailableProcessors < 4) {
                                        if (iAvailableProcessors >= 2) {
                                            i13 = 4;
                                        } else {
                                            i13 = 0;
                                        }
                                    }
                                }
                            }
                            int i112 = (int) ((i13 * 0.4f) + (i111 * 0.6f));
                            if (this.f53534c == null) {
                                this.f53534c = new h7.a(Process.myPid(), l7.b.f60595b);
                            }
                            this.f53533b = new a();
                            this.f53533b.f53538a = iAvailableProcessors;
                            this.f53533b.f53539b = fRound;
                            this.f53533b.getClass();
                            this.f53533b.f53542e = a(new int[]{8, 5}, i112);
                            a aVar13 = this.f53533b;
                            h7.a aVar14 = this.f53534c;
                            ReentrantReadWriteLock reentrantReadWriteLock7 = aVar14.f54442r;
                            reentrantReadWriteLock7.readLock().lock();
                            float f28 = aVar14.f54439o;
                            reentrantReadWriteLock7.readLock().unlock();
                            aVar13.f53540c = f28;
                            a aVar15 = this.f53533b;
                            h7.a aVar16 = this.f53534c;
                            ReentrantReadWriteLock reentrantReadWriteLock8 = aVar16.f54441q;
                            reentrantReadWriteLock8.readLock().lock();
                            float f29 = aVar16.f54438n;
                            reentrantReadWriteLock8.readLock().unlock();
                            aVar15.f53541d = f29;
                            this.f53533b.f53543f = a(new int[]{90, 60, 20}, (int) (f12 - this.f53533b.f53541d));
                            return this.f53533b;
                        }
                    }
                    f12 = 100.0f;
                    fRound = Math.round((f13 * 100.0f) / iAvailableProcessors) / 100;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException e17) {
                            e17.printStackTrace();
                        }
                    }
                    f13 = f15;
                } catch (Throwable th8) {
                    th = th8;
                    f12 = 100.0f;
                    fileReader = null;
                }
            }
            if (iAvailableProcessors < 8) {
                fArr = fArr2;
            }
            i12 = 0;
            while (true) {
                if (i12 >= fArr.length) {
                    i12 = 9;
                    break;
                }
                if (f13 >= fArr[i12]) {
                    break;
                    break;
                }
                i12++;
            }
            i13 = 10;
            int i113 = 10 - i12;
            if (iAvailableProcessors < 16) {
                if (iAvailableProcessors >= 8) {
                    i13 = 9;
                } else {
                    i13 = 6;
                    if (iAvailableProcessors >= 6) {
                        i13 = 8;
                    } else if (iAvailableProcessors < 4) {
                        if (iAvailableProcessors >= 2) {
                            i13 = 4;
                        } else {
                            i13 = 0;
                        }
                    }
                }
            }
            int i114 = (int) ((i13 * 0.4f) + (i113 * 0.6f));
            if (this.f53534c == null) {
                this.f53534c = new h7.a(Process.myPid(), l7.b.f60595b);
            }
            this.f53533b = new a();
            this.f53533b.f53538a = iAvailableProcessors;
            this.f53533b.f53539b = fRound;
            this.f53533b.getClass();
            this.f53533b.f53542e = a(new int[]{8, 5}, i114);
        } else {
            f12 = 100.0f;
        }
        a aVar17 = this.f53533b;
        h7.a aVar18 = this.f53534c;
        ReentrantReadWriteLock reentrantReadWriteLock9 = aVar18.f54442r;
        reentrantReadWriteLock9.readLock().lock();
        float f210 = aVar18.f54439o;
        reentrantReadWriteLock9.readLock().unlock();
        aVar17.f53540c = f210;
        a aVar19 = this.f53533b;
        h7.a aVar110 = this.f53534c;
        ReentrantReadWriteLock reentrantReadWriteLock10 = aVar110.f54441q;
        reentrantReadWriteLock10.readLock().lock();
        float f211 = aVar110.f54438n;
        reentrantReadWriteLock10.readLock().unlock();
        aVar19.f53541d = f211;
        this.f53533b.f53543f = a(new int[]{90, 60, 20}, (int) (f12 - this.f53533b.f53541d));
        return this.f53533b;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0093  */
    public final b c() {
        i7.a aVar;
        float f12;
        int i12;
        if (l7.b.f60594a == null) {
            return new b();
        }
        if (this.f53532a == null) {
            Application application = l7.b.f60594a;
            if (application == null) {
                aVar = null;
            } else {
                i7.a aVar2 = i7.a.f55762d;
                if (aVar2 == null) {
                    DisplayMetrics displayMetrics = application.getResources().getDisplayMetrics();
                    aVar2 = new i7.a();
                    i7.a.f55762d = aVar2;
                    aVar2.f55763a = displayMetrics.density;
                    aVar2.f55765c = displayMetrics.heightPixels;
                    aVar2.f55764b = displayMetrics.widthPixels;
                }
                aVar = aVar2;
            }
            this.f53532a = new b();
            this.f53532a.f53544a = aVar.f55763a;
            this.f53532a.f53546c = aVar.f55765c;
            this.f53532a.f53545b = aVar.f55764b;
            Application application2 = l7.b.f60594a;
            if (application2 == null) {
                f12 = 0.0f;
                i12 = 0;
            } else {
                try {
                    String glEsVersion = ((ActivityManager) application2.getSystemService("activity")).getDeviceConfigurationInfo().getGlEsVersion();
                    f12 = glEsVersion != null ? Float.parseFloat(glEsVersion) : 2.0f;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    f12 = 2.0f;
                }
                double d12 = f12;
                if (d12 > 4.0d) {
                    i12 = 10;
                } else if (d12 >= 4.0d) {
                    i12 = 9;
                } else if (d12 >= 3.2d) {
                    i12 = 8;
                } else if (d12 >= 3.1d) {
                    i12 = 7;
                } else if (d12 >= 3.0d) {
                    i12 = 6;
                } else if (d12 >= 2.0d) {
                    i12 = 3;
                } else {
                    i12 = 8;
                }
            }
            this.f53532a.f53547d = String.valueOf(f12);
            this.f53532a.f53548e = a(new int[]{8, 6}, i12);
        }
        return this.f53532a;
    }

    public final C0555c d() {
        if (l7.b.f60594a == null) {
            return new C0555c();
        }
        if (this.f53535d == null) {
            this.f53535d = new C0555c();
            this.f53536e = new j7.a();
        }
        try {
            this.f53536e.getClass();
            long[] jArrA = j7.a.a();
            this.f53535d.f53549a = jArrA[0];
            this.f53535d.f53550b = jArrA[1];
            this.f53536e.getClass();
            long[] jArr = {Runtime.getRuntime().maxMemory() >> 10, (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) >> 10};
            this.f53535d.f53551c = jArr[0];
            C0555c c0555c = this.f53535d;
            long j12 = jArr[1];
            c0555c.f53552d = j12;
            long j13 = jArr[0];
            int i12 = j13 != 0 ? (int) ((j12 * 100.0d) / j13) : -1;
            this.f53536e.getClass();
            long[] jArr2 = {Debug.getNativeHeapSize() >> 10, (Debug.getNativeHeapAllocatedSize() - Debug.getNativeHeapFreeSize()) >> 10};
            this.f53535d.f53553e = jArr2[0];
            C0555c c0555c2 = this.f53535d;
            long j14 = jArr2[1];
            c0555c2.f53554f = j14;
            long j15 = jArr2[0];
            int i13 = j15 != 0 ? (int) ((j14 * 100.0d) / j15) : -1;
            j7.a aVar = this.f53536e;
            Application application = l7.b.f60594a;
            int iMyPid = Process.myPid();
            aVar.getClass();
            long[] jArrB = j7.a.b(application, iMyPid);
            this.f53535d.f53555g = jArrB[0];
            this.f53535d.f53556h = jArrB[1];
            this.f53535d.f53557i = jArrB[2];
            this.f53535d.f53558j = a(new int[]{5242880, 2621440}, (int) this.f53535d.f53549a);
            this.f53535d.f53559k = Math.round((a(new int[]{70, 50, 30}, 100 - i12) + a(new int[]{60, 40, 20}, 100 - i13)) / 2.0f);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return this.f53535d;
    }

    @Deprecated
    public final d e() {
        if (l7.b.f60594a == null) {
            return new d();
        }
        if (this.f53537f == null) {
            this.f53537f = new d();
            if (this.f53535d == null) {
                d();
            }
            if (this.f53533b == null) {
                b();
            }
            if (this.f53532a == null) {
                c();
            }
            this.f53537f.f53561b = Math.round(((this.f53532a.f53548e * 0.6f) + ((this.f53533b.f53542e * 1.5f) + (this.f53535d.f53558j * 0.9f))) / 3.0f);
            this.f53537f.f53563d = Math.round((this.f53535d.f53559k + this.f53533b.f53543f) / 2.0f);
        } else {
            if (this.f53535d == null) {
                d();
            }
            if (this.f53533b == null) {
                b();
            }
            if (this.f53532a == null) {
                c();
            }
            this.f53537f.f53563d = Math.round(((this.f53533b.f53543f * 1.2f) + (this.f53535d.f53559k * 0.8f)) / 2.0f);
        }
        return this.f53537f;
    }
}
