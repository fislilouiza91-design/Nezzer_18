package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.collections.d0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f58032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f58033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f58034d;

    public d(int i12, int i13, int i14) {
        this.f58031a = i14;
        this.f58032b = i13;
        boolean z12 = false;
        if (i14 <= 0 ? i12 >= i13 : i12 <= i13) {
            z12 = true;
        }
        this.f58033c = z12;
        this.f58034d = z12 ? i12 : i13;
    }

    @Override // kotlin.collections.d0
    public final int c() {
        int i12 = this.f58034d;
        if (i12 != this.f58032b) {
            this.f58034d = this.f58031a + i12;
            return i12;
        }
        if (!this.f58033c) {
            throw new NoSuchElementException();
        }
        this.f58033c = false;
        return i12;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f58033c;
    }
}
