package gz1;

import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@JvmName(name = "-Util")
public final class b {
    public static final boolean a(@NotNull byte[] a, int i, @NotNull byte[] bArr, int i2, int i3) {
        kotlin.jvm.internal.i.f(a, "a");
        for (int i4 = 0; i4 < i3; i4++) {
            if (a[i4 + i] != bArr[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder sbA = androidx.concurrent.futures.a.a(j, "size=", " offset=");
            sbA.append(j2);
            sbA.append(" byteCount=");
            sbA.append(j3);
            throw new ArrayIndexOutOfBoundsException(sbA.toString());
        }
    }

    public static final int c(int i) {
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    @NotNull
    public static final String d(byte b) {
        char[] cArr = hz1.b.a;
        return new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]});
    }
}
