package ol;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f64873e = {Draft_75.CR, 10};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f64874f = "Content-Transfer-Encoding: binary\r\n".getBytes();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final char[] f64875g = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f64877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f64878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ByteArrayOutputStream f64879d = new ByteArrayOutputStream();

    public h() {
        StringBuilder sb2 = new StringBuilder();
        Random random = new Random();
        for (int i12 = 0; i12 < 30; i12++) {
            char[] cArr = f64875g;
            sb2.append(cArr[random.nextInt(cArr.length)]);
        }
        String string = sb2.toString();
        this.f64876a = string;
        this.f64877b = ("--" + string + "\r\n").getBytes();
        this.f64878c = ("--" + string + "--\r\n").getBytes();
    }

    public static void b(String str, StringBuilder sb2) {
        sb2.append('\"');
        int length = str.length();
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == '\n') {
                sb2.append("%0A");
            } else if (cCharAt == '\r') {
                sb2.append("%0D");
            } else if (cCharAt != '\"') {
                sb2.append(cCharAt);
            } else {
                sb2.append("%22");
            }
        }
        sb2.append('\"');
    }

    public final void a(String str, String str2, InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = this.f64879d;
        byteArrayOutputStream.write(this.f64877b);
        StringBuilder sb2 = new StringBuilder("Content-Disposition: form-data; name=");
        b(str, sb2);
        sb2.append("; filename=");
        b(str2, sb2);
        sb2.append("\r\n");
        try {
            byteArrayOutputStream.write(sb2.toString().getBytes("UTF-8"));
            byteArrayOutputStream.write(("Content-Type: application/octet-stream\r\n").getBytes());
            byteArrayOutputStream.write(f64874f);
            byte[] bArr = f64873e;
            byteArrayOutputStream.write(bArr);
            byte[] bArr2 = new byte[8192];
            while (true) {
                int i12 = inputStream.read(bArr2);
                if (i12 == -1) {
                    byteArrayOutputStream.write(bArr);
                    return;
                }
                byteArrayOutputStream.write(bArr2, 0, i12);
            }
        } catch (UnsupportedEncodingException e12) {
            throw new AssertionError(e12);
        }
    }
}
