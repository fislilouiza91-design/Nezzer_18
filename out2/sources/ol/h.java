package ol;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    public static final byte[] e = {13, 10};
    public static final byte[] f = "Content-Transfer-Encoding: binary\r\n".getBytes();
    public static final char[] g = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    public final String a;
    public final byte[] b;
    public final byte[] c;
    public final ByteArrayOutputStream d = new ByteArrayOutputStream();

    public h() {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 30; i++) {
            char[] cArr = g;
            sb.append(cArr[random.nextInt(cArr.length)]);
        }
        String string = sb.toString();
        this.a = string;
        this.b = ("--" + string + "\r\n").getBytes();
        this.c = ("--" + string + "--\r\n").getBytes();
    }

    public static void b(String str, StringBuilder sb) {
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                sb.append("%0A");
            } else if (cCharAt == '\r') {
                sb.append("%0D");
            } else if (cCharAt != '\"') {
                sb.append(cCharAt);
            } else {
                sb.append("%22");
            }
        }
        sb.append('\"');
    }

    public final void a(String str, String str2, InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = this.d;
        byteArrayOutputStream.write(this.b);
        StringBuilder sb = new StringBuilder("Content-Disposition: form-data; name=");
        b(str, sb);
        sb.append("; filename=");
        b(str2, sb);
        sb.append("\r\n");
        try {
            byteArrayOutputStream.write(sb.toString().getBytes("UTF-8"));
            byteArrayOutputStream.write(("Content-Type: application/octet-stream\r\n").getBytes());
            byteArrayOutputStream.write(f);
            byte[] bArr = e;
            byteArrayOutputStream.write(bArr);
            byte[] bArr2 = new byte[8192];
            while (true) {
                int i = inputStream.read(bArr2);
                if (i == -1) {
                    byteArrayOutputStream.write(bArr);
                    return;
                }
                byteArrayOutputStream.write(bArr2, 0, i);
            }
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }
}
