package gz1;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface j extends d0, ReadableByteChannel {
    @NotNull
    byte[] O() throws IOException;

    int P(@NotNull u uVar) throws IOException;

    long V(@NotNull g gVar) throws IOException;

    @NotNull
    String Z(@NotNull Charset charset) throws IOException;

    @NotNull
    g c();

    @NotNull
    InputStream i0();

    @NotNull
    y peek();

    boolean request(long j) throws IOException;
}
