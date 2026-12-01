package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.collections.e0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f extends e0 {
    public final long a;
    public final long b;
    public boolean c;
    public long d;

    public f(long j, long j2, long j3) {
        this.a = j3;
        this.b = j2;
        boolean z = false;
        if (j3 <= 0 ? j >= j2 : j <= j2) {
            z = true;
        }
        this.c = z;
        this.d = z ? j : j2;
    }

    @Override // kotlin.collections.e0
    public final long c() {
        long j = this.d;
        if (j != this.b) {
            this.d = this.a + j;
            return j;
        }
        if (!this.c) {
            throw new NoSuchElementException();
        }
        this.c = false;
        return j;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }
}
