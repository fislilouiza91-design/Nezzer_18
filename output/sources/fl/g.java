package fl;

import android.content.Context;
import com.google.android.play.core.splitinstall.internal.i0;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f52884a = new a();

    public static boolean a(Context context, String str, String str2, String str3, int i12) {
        byte[] bArr;
        byte[] bArrA;
        try {
            if (i0.d(str3)) {
                return false;
            }
            HashMap map = new HashMap(1);
            map.put(String.valueOf(i12), str3);
            try {
                bArrA = el.a.a(context, str, map);
            } catch (Exception e12) {
                bArr = null;
                try {
                    e12.printStackTrace();
                    bArrA = null;
                } catch (Exception e13) {
                    e13.toString();
                }
            }
            bArr = bArrA;
            return bArr != null && el.d.b(str2, bArr).f52284a == 0;
        } catch (Throwable unused) {
            return false;
        }
    }
}
