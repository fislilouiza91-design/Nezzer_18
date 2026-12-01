package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.collections.e0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f58035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f58036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f58037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f58038d;

    public f(long j12, long j13, long j14) {
        this.f58035a = j14;
        this.f58036b = j13;
        boolean z12 = false;
        if (j14 <= 0 ? j12 >= j13 : j12 <= j13) {
            z12 = true;
        }
        this.f58037c = z12;
        this.f58038d = z12 ? j12 : j13;
    }

    @Override // kotlin.collections.e0
    public final long c() {
        long j12 = this.f58038d;
        if (j12 != this.f58036b) {
            this.f58038d = this.f58035a + j12;
            return j12;
        }
        if (!this.f58037c) {
            throw new NoSuchElementException();
        }
        this.f58037c = false;
        return j12;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f58037c;
    }
}
