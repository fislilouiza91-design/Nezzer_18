package gz1;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s {
    @NotNull
    public static final x a(@NotNull b0 buffer) {
        kotlin.jvm.internal.i.f(buffer, "$this$buffer");
        return new x(buffer);
    }

    @NotNull
    public static final y b(@NotNull d0 buffer) {
        kotlin.jvm.internal.i.f(buffer, "$this$buffer");
        return new y(buffer);
    }

    public static final boolean c(@NotNull AssertionError assertionError) {
        Logger logger = t.f54245a;
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? kotlin.text.w.u(message, "getsockname failed", false) : false) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static final d d(@NotNull Socket socket) throws IOException {
        Logger logger = t.f54245a;
        c0 c0Var = new c0(socket);
        OutputStream outputStream = socket.getOutputStream();
        kotlin.jvm.internal.i.e(outputStream, "getOutputStream()");
        return new d(c0Var, new v(outputStream, c0Var));
    }

    @NotNull
    public static final e e(@NotNull Socket socket) throws IOException {
        Logger logger = t.f54245a;
        c0 c0Var = new c0(socket);
        InputStream inputStream = socket.getInputStream();
        kotlin.jvm.internal.i.e(inputStream, "getInputStream()");
        return new e(c0Var, new r(inputStream, c0Var));
    }

    @NotNull
    public static final r f(@NotNull InputStream source) {
        Logger logger = t.f54245a;
        kotlin.jvm.internal.i.f(source, "$this$source");
        return new r(source, new e0());
    }
}
