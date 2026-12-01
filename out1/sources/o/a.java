package o;

import ag0.i;
import aq0.a0;
import com.alipay.apmobilesecuritysdk.face.APExpansion;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static APExpansion.2 f14911a;

    /* JADX INFO: renamed from: o.a$a, reason: collision with other inner class name */
    public interface InterfaceC0168a {
        void on(String str, String str2, String str3, Map<String, String> map);
    }

    public static void a(String str, String str2, String str3) {
        b.b("SEC_SDK-event", 1, a0.b(i.c("event: ", str, ", ", str2, ", "), str3, ", "), true);
        APExpansion.2 r1 = f14911a;
        if (r1 != null) {
            r1.on(str, str2, str3, null);
        }
    }
}
