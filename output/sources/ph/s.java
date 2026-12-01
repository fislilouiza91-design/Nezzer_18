package ph;

import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f65707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f65708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap<String, String> f65709c = new HashMap<>();

    public static synchronized boolean a(String str, boolean z12) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (z12) {
            if (str.length() > 1024) {
                return false;
            }
        } else if (str.length() > 256) {
            return false;
        }
        return f65707a + str.length() <= 32768;
    }

    public static synchronized void b() {
        f65709c.clear();
        f65707a = 0;
        f65708b = 0;
    }

    public static synchronized byte[] c(String str) throws IOException {
        return d(str, false);
    }

    public static synchronized byte[] d(String str, boolean z12) throws IOException {
        byte[] byteArray;
        int i12;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (a(str, z12)) {
            try {
                i12 = Integer.parseInt(f65709c.get(str));
            } catch (Exception unused) {
                i12 = -1;
            }
            if (i12 >= 0) {
                byteArrayOutputStream.write(e(1, i12));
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
        } catch (IOException e12) {
            e12.printStackTrace();
        }
        return byteArray;
    }

    public static byte[] e(int i12, int i13) {
        int i14 = 1 << (8 - i12);
        byte b12 = (byte) i14;
        int i15 = i14 - 1;
        if (i13 < i15) {
            return new byte[]{(byte) ((i13 | b12) & CommonSearchBar.STROKE_ALPHA_OPAQUE)};
        }
        byte[] bArr = new byte[5];
        bArr[0] = (byte) ((b12 | i15) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        int i16 = i13 - i15;
        int i17 = 1;
        while (i16 >= 128) {
            bArr[i17] = (byte) (((i16 % 128) | 128) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
            i16 /= 128;
            i17++;
        }
        bArr[i17] = (byte) (i16 & SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR);
        return io.reactivex.internal.util.b.i(0, i17 + 1, bArr);
    }

    public static synchronized void f(String str) {
        f65709c.put(str, "" + f65708b);
        f65707a = f65707a + str.length();
        f65708b = f65708b + 1;
    }
}
