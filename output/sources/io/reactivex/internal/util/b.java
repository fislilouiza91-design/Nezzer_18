package io.reactivex.internal.util;

import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static long a(AtomicLong atomicLong, long j12) {
        long j13;
        do {
            j13 = atomicLong.get();
            if (j13 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j13, c(j13, j12)));
        return j13;
    }

    public static long b(AtomicLong atomicLong, long j12) {
        long j13;
        do {
            j13 = atomicLong.get();
            if (j13 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            if (j13 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j13, c(j13, j12)));
        return j13;
    }

    public static long c(long j12, long j13) {
        long j14 = j12 + j13;
        if (j14 < 0) {
            return Long.MAX_VALUE;
        }
        return j14;
    }

    public static int d(int i12, int i13, byte[] bArr) {
        if (bArr != null && i12 >= 0 && i13 >= 0 && bArr.length >= i12 + i13) {
            byte[] bArr2 = new byte[i13];
            for (int i14 = 0; i14 < i13; i14++) {
                bArr2[i14] = bArr[i12];
                i12++;
            }
            if (i13 <= 4) {
                int i15 = 0;
                for (int i16 = 0; i16 < i13; i16++) {
                    i15 |= (bArr2[i16] & Draft_75.END_OF_FRAME) << (((i13 - i16) - 1) * 8);
                }
                return i15;
            }
        }
        return 0;
    }

    public static byte[] e(int i12) {
        return new byte[]{(byte) ((i12 >> 24) & CommonSearchBar.STROKE_ALPHA_OPAQUE), (byte) ((i12 >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE), (byte) ((i12 >> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE), (byte) (i12 & CommonSearchBar.STROKE_ALPHA_OPAQUE)};
    }

    public static long f(long j12, long j13) {
        long j14 = j12 * j13;
        if (((j12 | j13) >>> 31) == 0 || j14 / j12 == j13) {
            return j14;
        }
        return Long.MAX_VALUE;
    }

    public static void g(AtomicLong atomicLong, long j12) {
        long j13;
        long j14;
        do {
            j13 = atomicLong.get();
            if (j13 == Long.MAX_VALUE) {
                return;
            }
            j14 = j13 - j12;
            if (j14 < 0) {
                bv1.a.b(new IllegalStateException(androidx.credentials.e.b(j14, "More produced than requested: ")));
                j14 = 0;
            }
        } while (!atomicLong.compareAndSet(j13, j14));
    }

    public static long h(AtomicLong atomicLong, long j12) {
        long j13;
        long j14;
        do {
            j13 = atomicLong.get();
            if (j13 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            if (j13 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j14 = j13 - j12;
            if (j14 < 0) {
                bv1.a.b(new IllegalStateException(androidx.credentials.e.b(j14, "More produced than requested: ")));
                j14 = 0;
            }
        } while (!atomicLong.compareAndSet(j13, j14));
        return j14;
    }

    public static byte[] i(int i12, int i13, byte[] bArr) {
        int i14;
        if (bArr == null || i12 < 0 || i13 < 0 || bArr.length < (i14 = i12 + i13)) {
            return null;
        }
        byte[] bArr2 = new byte[i13];
        for (int i15 = i12; i15 < i14; i15++) {
            bArr2[i15 - i12] = bArr[i15];
        }
        return bArr2;
    }
}
