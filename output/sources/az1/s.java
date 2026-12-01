package az1;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f5514b = new int[10];

    public final int a() {
        if ((this.f5513a & 128) != 0) {
            return this.f5514b[7];
        }
        return 65535;
    }

    public final void b(@NotNull s other) {
        kotlin.jvm.internal.i.f(other, "other");
        for (int i12 = 0; i12 < 10; i12++) {
            if (((1 << i12) & other.f5513a) != 0) {
                c(i12, other.f5514b[i12]);
            }
        }
    }

    @NotNull
    public final void c(int i12, int i13) {
        if (i12 >= 0) {
            int[] iArr = this.f5514b;
            if (i12 >= iArr.length) {
                return;
            }
            this.f5513a = (1 << i12) | this.f5513a;
            iArr[i12] = i13;
        }
    }
}
