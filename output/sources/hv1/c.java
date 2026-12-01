package hv1;

import kotlin.PublishedApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    @PublishedApi
    public static final int a(int i12, int i13, int i14) {
        if (i14 > 0) {
            if (i12 < i13) {
                int i15 = i13 % i14;
                if (i15 < 0) {
                    i15 += i14;
                }
                int i16 = i12 % i14;
                if (i16 < 0) {
                    i16 += i14;
                }
                int i17 = (i15 - i16) % i14;
                if (i17 < 0) {
                    i17 += i14;
                }
                return i13 - i17;
            }
        } else {
            if (i14 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i12 > i13) {
                int i18 = -i14;
                int i19 = i12 % i18;
                if (i19 < 0) {
                    i19 += i18;
                }
                int i22 = i13 % i18;
                if (i22 < 0) {
                    i22 += i18;
                }
                int i23 = (i19 - i22) % i18;
                if (i23 < 0) {
                    i23 += i18;
                }
                return i23 + i13;
            }
        }
        return i13;
    }
}
