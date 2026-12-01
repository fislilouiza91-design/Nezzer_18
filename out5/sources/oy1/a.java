package oy1;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import anet.channel.session.h;
import com.taobao.android.autosize.TBDeviceUtils;
import mtopsdk.common.util.b;
import tx1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static String a;

    static {
        b.b();
    }

    public static String a(Context context) {
        try {
            String str = Build.VERSION.RELEASE;
            String str2 = Build.MANUFACTURER;
            String str3 = Build.MODEL;
            StringBuilder sb = new StringBuilder(32);
            sb.append("MTOPSDK/3.1.1.7 (Android;");
            sb.append(str);
            sb.append(";");
            sb.append(str2);
            sb.append(";");
            sb.append(str3);
            sb.append(")");
            try {
                c cVar = c.q;
                if (c.r.X) {
                    if (TextUtils.isEmpty(a)) {
                        if (TBDeviceUtils.isFoldDevice(context)) {
                            a = "Fold";
                        } else if (TBDeviceUtils.isTablet(context)) {
                            a = "Pad";
                        } else {
                            a = "Phone";
                        }
                    }
                    sb.append(" ");
                    sb.append("DeviceType");
                    sb.append("(");
                    sb.append(a);
                    sb.append(")");
                }
            } catch (Throwable unused) {
            }
            return sb.toString();
        } catch (Throwable th) {
            h.e(th, new StringBuilder("[getPhoneBaseInfo] error ---"), "mtopsdk.PhoneInfo", (String) null);
            return "";
        }
    }
}
