package oh;

import android.content.Context;
import com.alibaba.wireless.security.open.securityguardaccsadapter.usertrack.UserTrackUFWrapper;
import com.ut.device.UTDevice;
import com.ut.mini.extend.UTExtendSwitch;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile m f15152c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15153a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f15154b = false;

    public static m a() {
        m mVar;
        if (f15152c != null) {
            return f15152c;
        }
        synchronized (m.class) {
            try {
                if (f15152c == null) {
                    f15152c = new m();
                }
                mVar = f15152c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mVar;
    }

    public static HashMap d() {
        com.google.android.play.core.appupdate.h hVarB;
        HashMap map = new HashMap();
        fh.c cVar = fh.c.E;
        String str = cVar.f13360c;
        if (str == null || str.isEmpty()) {
            str = fh.a.a().f13351c;
        }
        map.put("x-appkey", str);
        String strB = cVar.b();
        if ((strB == null || strB.isEmpty()) && (hVarB = ih.a.b(cVar.f13359b)) != null) {
            strB = (String) hVarB.c;
        }
        map.put("x-app-ver", strB);
        map.put("x-utdid", UTDevice.getUtdid(cVar.f13359b));
        map.put("x-uid", cVar.f13366i);
        map.put("x-pv", "1");
        map.put("x-ttid", cVar.c());
        return map;
    }

    public final synchronized HashMap<String, String> b() {
        HashMap<String, String> uFWrapper;
        if (!this.f15154b) {
            return null;
        }
        HashMap mapD = d();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                uFWrapper = UserTrackUFWrapper.getUFWrapper();
            } catch (Throwable th2) {
                ph.e.h("UnifiedSecuritySDK2", th2, "getSecurityFactorsImpl");
                uFWrapper = null;
            }
            if (uFWrapper != null && !uFWrapper.isEmpty()) {
                Iterator<Map.Entry<String, String>> it = (uFWrapper.isEmpty() ? new HashMap<>() : uFWrapper).entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (key == null || key.isEmpty() || !key.startsWith("x-")) {
                        it.remove();
                    }
                }
                uFWrapper.putAll(mapD);
                ph.e.f("UnifiedSecuritySDK2", "getSecurityFactorsImpl cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                ph.e.e("UnifiedSecuritySDK2", uFWrapper);
                return uFWrapper;
            }
            return null;
        } catch (Throwable th3) {
            ph.e.h("UnifiedSecuritySDK2", th3, "getSecurityFactorsImpl Throwable");
            return null;
        }
    }

    public final synchronized void c(Context context) {
        if (UTExtendSwitch.bXmodule) {
            if (this.f15153a) {
                return;
            }
            ph.e.f("UnifiedSecuritySDK2", "initSecurity begin");
            try {
                String str = fh.c.E.f13360c;
                if (str == null || str.isEmpty()) {
                    str = fh.a.a().f13351c;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                UserTrackUFWrapper.init(context, str);
                ph.e.f("UnifiedSecuritySDK2", "init cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                this.f15154b = true;
            } catch (Throwable th2) {
                this.f15154b = false;
                ph.e.h("UnifiedSecuritySDK2", th2, "initSecurity Throwable");
            }
            ph.e.f("UnifiedSecuritySDK2", "initSecurity End");
            this.f15153a = true;
        }
    }
}
