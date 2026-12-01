package kotlin;

import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.internal.HidesMembers;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    @SinceKotlin(version = "1.1")
    @HidesMembers
    public static void a(@NotNull Throwable th2, @NotNull Throwable exception) {
        kotlin.jvm.internal.i.f(th2, "<this>");
        kotlin.jvm.internal.i.f(exception, "exception");
        if (th2 != exception) {
            hv1.b.f55325a.addSuppressed(th2, exception);
        }
    }

    @SinceKotlin(version = "1.4")
    @NotNull
    public static String b(@NotNull Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        kotlin.jvm.internal.i.e(string, "toString(...)");
        return string;
    }
}
