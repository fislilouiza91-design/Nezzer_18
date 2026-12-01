package gz1;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface i extends b0, WritableByteChannel {
    @NotNull
    i D(@NotNull byte[] bArr) throws IOException;

    @NotNull
    i J(long j) throws IOException;

    long K(@NotNull d0 d0Var) throws IOException;

    @NotNull
    i Q(int i) throws IOException;

    @NotNull
    i X(int i, @NotNull byte[] bArr) throws IOException;

    @NotNull
    g c();

    @NotNull
    i d0(@NotNull ByteString byteString) throws IOException;

    @NotNull
    i u(@NotNull String str) throws IOException;
}
