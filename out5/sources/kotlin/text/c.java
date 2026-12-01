package kotlin.text;

import kotlin.PublishedApi;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class c {
    @PublishedApi
    public static void a(int i) {
        if (2 > i || i >= 37) {
            StringBuilder sbA = androidx.core.app.q.a(i, "radix ", " was not in valid range ");
            sbA.append(new IntRange(2, 36));
            throw new IllegalArgumentException(sbA.toString());
        }
    }

    public static boolean b(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }
}
