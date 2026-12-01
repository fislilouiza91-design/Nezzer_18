package okhttp3;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface f extends Cloneable {

    public interface a {
        @NotNull
        okhttp3.internal.connection.e a(@NotNull y yVar);
    }

    void C(@NotNull g gVar);

    void cancel();

    @NotNull
    d0 execute() throws IOException;

    @NotNull
    y h();

    boolean isCanceled();
}
