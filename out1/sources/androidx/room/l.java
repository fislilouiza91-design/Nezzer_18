package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class l implements o2.e, o2.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @VisibleForTesting
    public static final TreeMap<Integer, l> f3332i = new TreeMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f3333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    public final long[] f3334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    public final double[] f3335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @VisibleForTesting
    public final String[] f3336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @VisibleForTesting
    public final byte[][] f3337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f3338f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @VisibleForTesting
    public final int f3339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @VisibleForTesting
    public int f3340h;

    public l(int i10) {
        this.f3339g = i10;
        int i11 = i10 + 1;
        this.f3338f = new int[i11];
        this.f3334b = new long[i11];
        this.f3335c = new double[i11];
        this.f3336d = new String[i11];
        this.f3337e = new byte[i11][];
    }

    public static l i(int i10, String str) {
        TreeMap<Integer, l> treeMap = f3332i;
        synchronized (treeMap) {
            try {
                Map.Entry<Integer, l> entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
                if (entryCeilingEntry == null) {
                    l lVar = new l(i10);
                    lVar.f3333a = str;
                    lVar.f3340h = i10;
                    return lVar;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                l value = entryCeilingEntry.getValue();
                value.f3333a = str;
                value.f3340h = i10;
                return value;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // o2.d
    public final void M(int i10, String str) {
        this.f3338f[i10] = 4;
        this.f3336d[i10] = str;
    }

    @Override // o2.d
    public final void T(int i10, long j10) {
        this.f3338f[i10] = 2;
        this.f3334b[i10] = j10;
    }

    @Override // o2.d
    public final void W(int i10, byte[] bArr) {
        this.f3338f[i10] = 5;
        this.f3337e[i10] = bArr;
    }

    @Override // o2.d
    public final void b0(int i10) {
        this.f3338f[i10] = 1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // o2.e
    public final String f() {
        return this.f3333a;
    }

    @Override // o2.e
    public final void h(o2.d dVar) {
        for (int i10 = 1; i10 <= this.f3340h; i10++) {
            int i11 = this.f3338f[i10];
            if (i11 == 1) {
                dVar.b0(i10);
            } else if (i11 == 2) {
                dVar.T(i10, this.f3334b[i10]);
            } else if (i11 == 3) {
                dVar.p(i10, this.f3335c[i10]);
            } else if (i11 == 4) {
                dVar.M(i10, this.f3336d[i10]);
            } else if (i11 == 5) {
                dVar.W(i10, this.f3337e[i10]);
            }
        }
    }

    public final void k() {
        TreeMap<Integer, l> treeMap = f3332i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f3339g), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator<Integer> it = treeMap.descendingKeySet().iterator();
                while (true) {
                    int i10 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i10;
                }
            }
        }
    }

    @Override // o2.d
    public final void p(int i10, double d10) {
        this.f3338f[i10] = 3;
        this.f3335c[i10] = d10;
    }
}
