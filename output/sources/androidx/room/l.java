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
    public static final TreeMap<Integer, l> f3860i = new TreeMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f3861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    public final long[] f3862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    public final double[] f3863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @VisibleForTesting
    public final String[] f3864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @VisibleForTesting
    public final byte[][] f3865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f3866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @VisibleForTesting
    public final int f3867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @VisibleForTesting
    public int f3868h;

    public l(int i12) {
        this.f3867g = i12;
        int i13 = i12 + 1;
        this.f3866f = new int[i13];
        this.f3862b = new long[i13];
        this.f3863c = new double[i13];
        this.f3864d = new String[i13];
        this.f3865e = new byte[i13][];
    }

    public static l i(int i12, String str) {
        TreeMap<Integer, l> treeMap = f3860i;
        synchronized (treeMap) {
            try {
                Map.Entry<Integer, l> entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i12));
                if (entryCeilingEntry == null) {
                    l lVar = new l(i12);
                    lVar.f3861a = str;
                    lVar.f3868h = i12;
                    return lVar;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                l value = entryCeilingEntry.getValue();
                value.f3861a = str;
                value.f3868h = i12;
                return value;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // o2.d
    public final void M(int i12, String str) {
        this.f3866f[i12] = 4;
        this.f3864d[i12] = str;
    }

    @Override // o2.d
    public final void T(int i12, long j12) {
        this.f3866f[i12] = 2;
        this.f3862b[i12] = j12;
    }

    @Override // o2.d
    public final void W(int i12, byte[] bArr) {
        this.f3866f[i12] = 5;
        this.f3865e[i12] = bArr;
    }

    @Override // o2.d
    public final void b0(int i12) {
        this.f3866f[i12] = 1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // o2.e
    public final String f() {
        return this.f3861a;
    }

    @Override // o2.e
    public final void h(o2.d dVar) {
        for (int i12 = 1; i12 <= this.f3868h; i12++) {
            int i13 = this.f3866f[i12];
            if (i13 == 1) {
                dVar.b0(i12);
            } else if (i13 == 2) {
                dVar.T(i12, this.f3862b[i12]);
            } else if (i13 == 3) {
                dVar.p(i12, this.f3863c[i12]);
            } else if (i13 == 4) {
                dVar.M(i12, this.f3864d[i12]);
            } else if (i13 == 5) {
                dVar.W(i12, this.f3865e[i12]);
            }
        }
    }

    public final void k() {
        TreeMap<Integer, l> treeMap = f3860i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f3867g), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator<Integer> it = treeMap.descendingKeySet().iterator();
                while (true) {
                    int i12 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i12;
                }
            }
        }
    }

    @Override // o2.d
    public final void p(int i12, double d12) {
        this.f3866f[i12] = 3;
        this.f3863c[i12] = d12;
    }
}
