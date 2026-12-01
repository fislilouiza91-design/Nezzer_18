package kotlinx.coroutines.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d0 {
    public static final long a(@NotNull String str, long j12, long j13, long j14) {
        String property;
        int i12 = e0.f60052a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j12;
        }
        Long lI = kotlin.text.s.i(property);
        if (lI == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lI.longValue();
        if (j13 <= jLongValue && jLongValue <= j14) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j13 + ".." + j14 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int b(int i12, int i13, String str) {
        return (int) a(str, i12, 1, (i13 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }
}
