package kotlin.text;

import kotlin.PublishedApi;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class c {
    @PublishedApi
    public static void a(int i12) {
        if (2 > i12 || i12 >= 37) {
            StringBuilder sbA = androidx.core.app.q.a(i12, "radix ", " was not in valid range ");
            sbA.append(new IntRange(2, 36));
            throw new IllegalArgumentException(sbA.toString());
        }
    }

    public static boolean b(char c12) {
        return Character.isWhitespace(c12) || Character.isSpaceChar(c12);
    }
}
