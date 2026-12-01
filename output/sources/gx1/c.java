package gx1;

import android.content.Context;
import com.taobao.orange.OrangeConfigLocal;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    public final void a(Context context) {
        try {
            OrangeConfigLocal.getInstance().init(context);
            OrangeConfigLocal.getInstance().registerListener(new String[]{"mtopsdk_android_switch"}, new mtopsdk.config.baseswitch.a());
            OrangeConfigLocal.getInstance().registerListener(new String[]{"mtopsdk_upload_switch"}, new mtopsdk.config.upload.b());
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                StringBuilder sb2 = new StringBuilder(64);
                sb2.append("groupNames=[mtopsdk_android_switch,mtopsdk_upload_switch]");
                TBSdkLog.g("mtopsdk.MtopConfigOrangeListenerImpl", null, "[initConfig] initConfig  parameter:" + sb2.toString());
            }
        } catch (Throwable th2) {
            TBSdkLog.i("mtopsdk.MtopConfigOrangeListenerImpl", "[initConfig] init mtop orange config error", th2.toString());
        }
    }
}
