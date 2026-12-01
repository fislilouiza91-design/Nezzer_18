package am1;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.google.android.gms.internal.fido.zzbc;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Locale;
import kotlinx.coroutines.a2;
import xf1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f653a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static gr0.a.b f654b;

    public static a2 a() {
        return new a2(null);
    }

    public static String b(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b12 : bArr) {
            String hexString = Integer.toHexString(b12 & Draft_75.END_OF_FRAME);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    public static int c(Context context) {
        if (context instanceof Activity) {
            return ((Activity) context).getWindow().getDecorView().getWidth();
        }
        f.f72972a.g("PhotoSearchTake", "contextNotActivity", f.a(new String[0]));
        xf1.e.b("GlobalAdapter", "Context is not activity");
        return f654b.d();
    }

    public static byte[] d(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        try {
            String upperCase = str.toUpperCase(Locale.ENGLISH);
            int length = upperCase.length() / 2;
            byte[] bArr = new byte[length];
            try {
                byte[] bytes = upperCase.getBytes("UTF-8");
                for (int i12 = 0; i12 < length; i12++) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("0x");
                    int i13 = i12 * 2;
                    sb2.append(new String(new byte[]{bytes[i13]}, "UTF-8"));
                    bArr[i12] = (byte) (((byte) (Byte.decode(sb2.toString()).byteValue() << 4)) ^ Byte.decode("0x" + new String(new byte[]{bytes[i13 + 1]}, "UTF-8")).byteValue());
                }
                return bArr;
            } catch (UnsupportedEncodingException | NumberFormatException e12) {
                e12.getMessage();
                return new byte[0];
            }
        } catch (Throwable th2) {
            th2.getMessage();
            return new byte[0];
        }
    }

    public static int e(zzbc zzbcVar) {
        Iterator it = zzbcVar.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }
}
