package e0;

import android.app.Application;
import com.taobao.securityjni.GlobalInit;
import com.taobao.securityjni.SecretUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f12970c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SecretUtil f12971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12972b;

    public static synchronized a a() {
        try {
            if (f12970c == null) {
                a aVar = new a();
                aVar.f12972b = false;
                Application application = y.a.f16949n;
                try {
                    GlobalInit.SetGlobalAppKey(y.a.a().f16952b);
                    aVar.f12971a = new SecretUtil(application);
                    GlobalInit.GlobalSecurityInitAsyncSo(application);
                    aVar.f12972b = true;
                } catch (Throwable unused) {
                }
                f12970c = aVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f12970c;
    }
}
