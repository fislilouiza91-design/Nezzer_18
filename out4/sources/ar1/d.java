package ar1;

import android.app.Application;
import com.alibaba.emas.publish.EmasPublishCallback;
import com.alibaba.emas.publish.EmasPublishRequest;
import com.alibaba.emas.publish.EmasPublishService;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.base.AccsAbstractDataListener;
import com.taobao.orange.OrangeConfig;
import dr1.h;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    public static boolean f = false;
    public Boolean a;
    public Boolean b;
    public Boolean c;
    public Boolean d;
    public Boolean e;

    public static void f(String str, EmasPublishCallback emasPublishCallback) {
        EmasPublishRequest emasPublishRequest = new EmasPublishRequest();
        emasPublishRequest.bizName = "main";
        emasPublishRequest.currentVersion = str;
        emasPublishRequest.callback = emasPublishCallback;
        emasPublishRequest.args = new HashMap();
        emasPublishRequest.args.put("cpuArch", String.valueOf(or1.a.a()));
        EmasPublishService.getInstance().registEmasPublish(emasPublishRequest);
    }

    public final void a(String str, String str2, String str3) {
        if (this.e == null) {
            try {
                Class.forName(AppMonitor.class.getName());
                this.e = Boolean.TRUE;
            } catch (Throwable unused) {
                this.e = Boolean.FALSE;
            }
        }
        if (this.e.booleanValue()) {
            AppMonitor.Alarm.commitSuccess(str, str2, str3);
        }
    }

    public final String b(String str, String str2, String str3) {
        if (this.b == null) {
            try {
                Class.forName(OrangeConfig.class.getName());
                this.b = Boolean.TRUE;
            } catch (Throwable unused) {
                this.b = Boolean.FALSE;
            }
        }
        return this.b.booleanValue() ? OrangeConfig.getInstance().getConfig(str, str2, str3) : str3;
    }

    public final boolean c() {
        if (this.d == null) {
            try {
                Class.forName(AccsAbstractDataListener.class.getName());
                this.d = Boolean.TRUE;
            } catch (Throwable unused) {
                this.d = Boolean.FALSE;
            }
        }
        return this.d.booleanValue();
    }

    public final boolean d() {
        if (this.a == null) {
            try {
                Class.forName(EmasPublishService.class.getName());
                this.a = Boolean.TRUE;
            } catch (Throwable unused) {
                this.a = Boolean.FALSE;
            }
        }
        return this.a.booleanValue();
    }

    public final boolean e() {
        String str = h.a;
        return b("android_emas_publish", "open_update_mtop", "true").equals("false");
    }

    public final synchronized void g(Application application, er1.a aVar) {
        if (c()) {
            if (f) {
                return;
            }
            f = true;
            ACCSManager.registerDataListener(application, "mtl", aVar);
        }
    }
}
