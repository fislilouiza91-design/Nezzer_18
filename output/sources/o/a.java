package o;

import ag0.i;
import aq0.a0;
import com.alipay.apmobilesecuritysdk.face.APExpansion;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static APExpansion.AnonymousClass2 f63583a;

    /* JADX INFO: renamed from: o.a$a, reason: collision with other inner class name */
    public interface InterfaceC0805a {
        void on(String str, String str2, String str3, Map<String, String> map);
    }

    public static void a(String str, String str2, String str3) {
        b.b("SEC_SDK-event", 1, a0.b(i.c("event: ", str, AVFSCacheConstants.COMMA_SEP, str2, AVFSCacheConstants.COMMA_SEP), str3, AVFSCacheConstants.COMMA_SEP), true);
        APExpansion.AnonymousClass2 anonymousClass2 = f63583a;
        if (anonymousClass2 != null) {
            anonymousClass2.on(str, str2, str3, null);
        }
    }
}
