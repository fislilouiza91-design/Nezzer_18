package tg1;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    @NotNull
    public int[] a;
    public int b;

    @NotNull
    public float[] c;

    /* JADX INFO: renamed from: tg1.a$a, reason: collision with other inner class name */
    public static final class C0128a {
        public static final int a(int[] iArr) {
            if (iArr.length == 0) {
                throw new UnsupportedOperationException("Empty array can't be reduced.");
            }
            int i = iArr[0];
            int i2 = 1;
            int length = iArr.length - 1;
            if (1 <= length) {
                while (true) {
                    i *= iArr[i2];
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            return i;
        }
    }

    public a(@NotNull int[] iArr) {
        this.a = iArr;
        int iA = C0128a.a(iArr);
        this.b = iA;
        this.c = new float[iA];
    }
}
