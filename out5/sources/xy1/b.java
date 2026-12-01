package xy1;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static final void a(a aVar, d dVar, String str) {
        e.j.getClass();
        e.i.fine(dVar.f + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + aVar.c);
    }

    @NotNull
    public static final String b(long j) {
        String strD;
        if (j <= -999500000) {
            strD = a50.a.d(new StringBuilder(), (j - ((long) 500000000)) / ((long) 1000000000), " s ");
        } else if (j <= -999500) {
            strD = a50.a.d(new StringBuilder(), (j - ((long) 500000)) / ((long) 1000000), " ms");
        } else if (j <= 0) {
            strD = a50.a.d(new StringBuilder(), (j - ((long) 500)) / ((long) 1000), " µs");
        } else if (j < 999500) {
            strD = a50.a.d(new StringBuilder(), (j + ((long) 500)) / ((long) 1000), " µs");
        } else {
            strD = j < ((long) 999500000) ? a50.a.d(new StringBuilder(), (j + ((long) 500000)) / ((long) 1000000), " ms") : a50.a.d(new StringBuilder(), (j + ((long) 500000000)) / ((long) 1000000000), " s ");
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{strD}, 1));
    }
}
