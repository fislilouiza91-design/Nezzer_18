package fv1;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class a {
    public static <T extends Comparable<?>> int a(@Nullable T t7, @Nullable T t12) {
        if (t7 == t12) {
            return 0;
        }
        if (t7 == null) {
            return -1;
        }
        if (t12 == null) {
            return 1;
        }
        return t7.compareTo(t12);
    }
}
