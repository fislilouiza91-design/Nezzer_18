package a3;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Comparable<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f55a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f56b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f57c;

    public a(byte[] bArr, int i12) {
        bArr = bArr == null ? new byte[i12] : bArr;
        this.f55a = bArr;
        this.f56b = bArr.length;
        this.f57c = i12;
    }

    public final void a() {
        if (this.f56b == 0) {
            return;
        }
        b bVar = b.a.f62a;
        synchronized (bVar) {
            try {
                int i12 = this.f56b;
                if (i12 >= 524288) {
                    return;
                }
                bVar.f61d += (long) i12;
                bVar.f58a.add(this);
                while (bVar.f61d > PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                    bVar.f61d -= (long) (bVar.f60c.nextBoolean() ? bVar.f58a.pollFirst() : bVar.f58a.pollLast()).f56b;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(a aVar) {
        a aVar2 = aVar;
        int i12 = this.f56b;
        int i13 = aVar2.f56b;
        if (i12 != i13) {
            return i12 - i13;
        }
        if (this.f55a == null) {
            return -1;
        }
        if (aVar2.f55a == null) {
            return 1;
        }
        return hashCode() - aVar2.hashCode();
    }
}
