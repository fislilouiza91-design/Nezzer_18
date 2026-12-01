package a3;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Comparable<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f14a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16c;

    public a(byte[] bArr, int i10) {
        bArr = bArr == null ? new byte[i10] : bArr;
        this.f14a = bArr;
        this.f15b = bArr.length;
        this.f16c = i10;
    }

    public final void a() {
        if (this.f15b == 0) {
            return;
        }
        b bVar = b.a.f21a;
        synchronized (bVar) {
            try {
                int i10 = this.f15b;
                if (i10 >= 524288) {
                    return;
                }
                bVar.f20d += (long) i10;
                bVar.f17a.add(this);
                while (bVar.f20d > PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                    bVar.f20d -= (long) (bVar.f19c.nextBoolean() ? bVar.f17a.pollFirst() : bVar.f17a.pollLast()).f15b;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(a aVar) {
        a aVar2 = aVar;
        int i10 = this.f15b;
        int i11 = aVar2.f15b;
        if (i10 != i11) {
            return i10 - i11;
        }
        if (this.f14a == null) {
            return -1;
        }
        if (aVar2.f14a == null) {
            return 1;
        }
        return hashCode() - aVar2.hashCode();
    }
}
