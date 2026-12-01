package tg1;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public int[] f69227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f69228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public float[] f69229c;

    /* JADX INFO: renamed from: tg1.a$a, reason: collision with other inner class name */
    public static final class C0958a {
        public static final int a(int[] iArr) {
            if (iArr.length == 0) {
                throw new UnsupportedOperationException("Empty array can't be reduced.");
            }
            int i12 = iArr[0];
            int i13 = 1;
            int length = iArr.length - 1;
            if (1 <= length) {
                while (true) {
                    i12 *= iArr[i13];
                    if (i13 == length) {
                        break;
                    }
                    i13++;
                }
            }
            return i12;
        }
    }

    public a(@NotNull int[] iArr) {
        this.f69227a = iArr;
        int iA = C0958a.a(iArr);
        this.f69228b = iA;
        this.f69229c = new float[iA];
    }
}
