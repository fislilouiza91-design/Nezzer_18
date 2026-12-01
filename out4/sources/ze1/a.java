package ze1;

import android.util.Base64;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static String a(String str) {
        byte[] bArrDecode = Base64.decode(str.getBytes(StandardCharsets.UTF_8), 0);
        byte[] bytes = "¯B\u0091'«w\u001aÕ³7ÏbÇ\"ÓL".getBytes(StandardCharsets.ISO_8859_1);
        for (int i = 0; i < bArrDecode.length; i++) {
            bArrDecode[i] = (byte) (bArrDecode[i] ^ bytes[i % bytes.length]);
        }
        return new String(bArrDecode, StandardCharsets.UTF_8);
    }
}
