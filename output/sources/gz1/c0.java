package gz1;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c0 extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Socket f54210k;

    public c0(@NotNull Socket socket) {
        this.f54210k = socket;
    }

    @Override // gz1.c
    public final void j() {
        Socket socket = this.f54210k;
        try {
            socket.close();
        } catch (AssertionError e12) {
            if (!s.c(e12)) {
                throw e12;
            }
            t.f54245a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e12);
        } catch (Exception e13) {
            t.f54245a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e13);
        }
    }

    @NotNull
    public final IOException k(@Nullable IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
