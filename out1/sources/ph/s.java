package ph;

import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f15344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f15345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap<String, String> f15346c = new HashMap<>();

    public static synchronized boolean a(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (z10) {
            if (str.length() > 1024) {
                return false;
            }
        } else if (str.length() > 256) {
            return false;
        }
        return f15344a + str.length() <= 32768;
    }

    public static synchronized void b() {
        f15346c.clear();
        f15344a = 0;
        f15345b = 0;
    }

    public static synchronized byte[] c(String str) throws IOException {
        return d(str, false);
    }

    public static synchronized byte[] d(String str, boolean z10) throws IOException {
        byte[] byteArray;
        int i10;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (a(str, z10)) {
            try {
                i10 = Integer.parseInt(f15346c.get(str));
            } catch (Exception unused) {
                i10 = -1;
            }
            if (i10 >= 0) {
                byteArrayOutputStream.write(e(1, i10));
            } else {
                f(str);
                byteArrayOutputStream.write(e(2, str.getBytes().length));
                byteArrayOutputStream.write(str.getBytes());
            }
        } else if (TextUtils.isEmpty(str)) {
            byteArrayOutputStream.write(e(3, 0));
        } else {
            byteArrayOutputStream.write(e(3, str.getBytes().length));
            byteArrayOutputStream.write(str.getBytes());
        }
        byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArray;
    }

    public static byte[] e(int i10, int i11) {
        int i12 = 1 << (8 - i10);
        byte b10 = (byte) i12;
        int i13 = i12 - 1;
        if (i11 < i13) {
            return new byte[]{(byte) ((i11 | b10) & 255)};
        }
        byte[] bArr = new byte[5];
        bArr[0] = (byte) ((b10 | i13) & 255);
        int i14 = i11 - i13;
        int i15 = 1;
        while (i14 >= 128) {
            bArr[i15] = (byte) (((i14 % 128) | 128) & 255);
            i14 /= 128;
            i15++;
        }
        bArr[i15] = (byte) (i14 & 127);
        return io.reactivex.internal.util.b.i(0, i15 + 1, bArr);
    }

    public static synchronized void f(String str) {
        f15346c.put(str, CodeInputView.EMPTY_TEXT + f15345b);
        f15344a = f15344a + str.length();
        f15345b = f15345b + 1;
    }
}
