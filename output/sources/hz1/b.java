package hz1;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final char[] f55493a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final int a(char c12) {
        if ('0' <= c12 && '9' >= c12) {
            return c12 - '0';
        }
        if ('a' <= c12 && 'f' >= c12) {
            return c12 - 'W';
        }
        if ('A' <= c12 && 'F' >= c12) {
            return c12 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c12);
    }
}
