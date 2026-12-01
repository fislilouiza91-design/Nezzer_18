package hz1;

import kotlin.jvm.internal.i;
import okio.SegmentedByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    /* JADX WARN: Code duplicated, block: B:11:0x002c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    public static final int a(@NotNull SegmentedByteString segmentedByteString, int i12) {
        int i13;
        int[] binarySearch = segmentedByteString.getDirectory();
        int i14 = i12 + 1;
        int length = segmentedByteString.getSegments().length;
        i.f(binarySearch, "$this$binarySearch");
        int i15 = length - 1;
        int i16 = 0;
        while (i16 <= i15) {
            i13 = (i16 + i15) >>> 1;
            int i17 = binarySearch[i13];
            if (i17 < i14) {
                i16 = i13 + 1;
            } else {
                if (i17 <= i14) {
                    if (i13 >= 0) {
                        return i13;
                    }
                    return ~i13;
                }
                i15 = i13 - 1;
            }
        }
        i13 = (-i16) - 1;
        if (i13 >= 0) {
            return i13;
        }
        return ~i13;
    }
}
