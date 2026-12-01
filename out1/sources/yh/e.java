package yh;

import android.text.TextUtils;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.alibaba.android.prefetchx.core.jsmodule.d f17339a;

    public e(com.alibaba.android.prefetchx.core.jsmodule.d dVar) {
        this.f17339a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        com.alibaba.android.prefetchx.core.jsmodule.d dVar = this.f17339a;
        dVar.f9207e.getClass();
        Map configs = OrangeConfig.getInstance().getConfigs("prefetchx_jsmodule_content");
        if (configs != null) {
            String str = (String) configs.get("configV2");
            String str2 = (String) configs.get("version");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if ((str2 != null && str2.contains("x")) || uh.d.b()) {
                uh.a.b.c(uh.d.c("refresh config manually. divided into ", Integer.valueOf(Math.max(1, dVar.f9207e.c())), " thread to load. version is ", str2, ", content is ", str), new Throwable[0]);
            }
            com.alibaba.android.prefetchx.core.jsmodule.d.a(dVar, str, false);
        }
    }
}
