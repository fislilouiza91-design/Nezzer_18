package gz1;

import kotlin.jvm.JvmName;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@JvmName(name = "-Base64")
public final class a {

    @NotNull
    public static final byte[] a;

    @NotNull
    public static final byte[] b;

    static {
        ByteString.INSTANCE.getClass();
        a = ByteString.Companion.c("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").getData();
        b = ByteString.Companion.c("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").getData();
    }

    @NotNull
    public static final String a(@NotNull byte[] encodeBase64, @NotNull byte[] map) {
        kotlin.jvm.internal.i.f(encodeBase64, "$this$encodeBase64");
        kotlin.jvm.internal.i.f(map, "map");
        byte[] bArr = new byte[((encodeBase64.length + 2) / 3) * 4];
        int length = encodeBase64.length - (encodeBase64.length % 3);
        int i = 0;
        int i2 = 0;
        while (i < length) {
            byte b2 = encodeBase64[i];
            int i3 = i + 2;
            byte b3 = encodeBase64[i + 1];
            i += 3;
            byte b4 = encodeBase64[i3];
            bArr[i2] = map[(b2 & 255) >> 2];
            bArr[i2 + 1] = map[((b2 & 3) << 4) | ((b3 & 255) >> 4)];
            int i4 = i2 + 3;
            bArr[i2 + 2] = map[((b3 & 15) << 2) | ((b4 & 255) >> 6)];
            i2 += 4;
            bArr[i4] = map[b4 & 63];
        }
        int length2 = encodeBase64.length - length;
        if (length2 == 1) {
            byte b5 = encodeBase64[i];
            bArr[i2] = map[(b5 & 255) >> 2];
            bArr[i2 + 1] = map[(b5 & 3) << 4];
            byte b6 = (byte) 61;
            bArr[i2 + 2] = b6;
            bArr[i2 + 3] = b6;
        } else if (length2 == 2) {
            int i5 = i + 1;
            byte b7 = encodeBase64[i];
            byte b8 = encodeBase64[i5];
            bArr[i2] = map[(b7 & 255) >> 2];
            bArr[i2 + 1] = map[((b7 & 3) << 4) | ((b8 & 255) >> 4)];
            bArr[i2 + 2] = map[(b8 & 15) << 2];
            bArr[i2 + 3] = (byte) 61;
        }
        return new String(bArr, kotlin.text.d.b);
    }
}
