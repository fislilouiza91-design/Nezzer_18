package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.collections.p;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f58028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f58029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f58030d;

    public b(char c12, char c13, int i12) {
        this.f58027a = i12;
        this.f58028b = c13;
        boolean z12 = false;
        if (i12 <= 0 ? i.h(c12, c13) >= 0 : i.h(c12, c13) <= 0) {
            z12 = true;
        }
        this.f58029c = z12;
        this.f58030d = z12 ? c12 : c13;
    }

    @Override // kotlin.collections.p
    public final char c() {
        int i12 = this.f58030d;
        if (i12 != this.f58028b) {
            this.f58030d = this.f58027a + i12;
        } else {
            if (!this.f58029c) {
                throw new NoSuchElementException();
            }
            this.f58029c = false;
        }
        return (char) i12;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f58029c;
    }
}
