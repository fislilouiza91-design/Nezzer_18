package kotlin.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@JvmName(name = "ByteStreamsKt")
public final class a {
    public static final long a(@NotNull InputStream inputStream, @NotNull OutputStream outputStream, int i12) throws IOException {
        byte[] bArr = new byte[i12];
        int i13 = inputStream.read(bArr);
        long j12 = 0;
        while (i13 >= 0) {
            outputStream.write(bArr, 0, i13);
            j12 += (long) i13;
            i13 = inputStream.read(bArr);
        }
        return j12;
    }
}
