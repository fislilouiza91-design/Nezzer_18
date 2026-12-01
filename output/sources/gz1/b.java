package gz1;

import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@JvmName(name = "-Util")
public final class b {
    public static final boolean a(@NotNull byte[] a12, int i12, @NotNull byte[] bArr, int i13, int i14) {
        kotlin.jvm.internal.i.f(a12, "a");
        for (int i15 = 0; i15 < i14; i15++) {
            if (a12[i15 + i12] != bArr[i15 + i13]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j12, long j13, long j14) {
        if ((j13 | j14) < 0 || j13 > j12 || j12 - j13 < j14) {
            StringBuilder sbA = androidx.concurrent.futures.a.a(j12, "size=", " offset=");
            sbA.append(j13);
            sbA.append(" byteCount=");
            sbA.append(j14);
            throw new ArrayIndexOutOfBoundsException(sbA.toString());
        }
    }

    public static final int c(int i12) {
        return ((i12 & CommonSearchBar.STROKE_ALPHA_OPAQUE) << 24) | (((-16777216) & i12) >>> 24) | ((16711680 & i12) >>> 8) | ((65280 & i12) << 8);
    }

    @NotNull
    public static final String d(byte b12) {
        char[] cArr = hz1.b.f55493a;
        return new String(new char[]{cArr[(b12 >> 4) & 15], cArr[b12 & 15]});
    }
}
