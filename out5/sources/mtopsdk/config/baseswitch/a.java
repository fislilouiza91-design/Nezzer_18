package mtopsdk.config.baseswitch;

import gx1.d;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.util.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a extends d {

    /* JADX INFO: renamed from: mtopsdk.config.baseswitch.a$a, reason: collision with other inner class name */
    public class RunnableC0126a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            try {
                mtopsdk.common.util.d.b().f();
                if (SwitchConfigManager.a == null) {
                    synchronized (SwitchConfigManager.class) {
                        try {
                            if (SwitchConfigManager.a == null) {
                                SwitchConfigManager.a = new SwitchConfigManager();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                SwitchConfigManager.a.getClass();
                SwitchConfigManager.e();
                SwitchConfigManager.c();
                SwitchConfigManager.d();
                SwitchConfigManager.f();
                SwitchConfigManager.a();
                SwitchConfigManager.b();
            } catch (Exception e) {
                TBSdkLog.e("mtopsdk.SwitchConfigListener", null, "[onConfigUpdate] parse SdkSwitchConfigBroadcast error.", e);
            }
        }
    }

    @Override // com.taobao.orange.OrangeConfigListenerV1
    public final void onConfigUpdate(String str, boolean z) {
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.InfoEnable;
        if (TBSdkLog.h(logEnable)) {
            StringBuilder sb = new StringBuilder(64);
            sb.append("[onConfigUpdate] groupName=");
            sb.append(str);
            sb.append(",fromCache=");
            sb.append(z);
            TBSdkLog.g("mtopsdk.SwitchConfigListener", null, sb.toString());
        }
        e.h(new RunnableC0126a());
        if (TBSdkLog.h(logEnable)) {
            TBSdkLog.g("mtopsdk.SwitchConfigListener", null, "[onConfigUpdate]submit parseSdkSwitchConfigBroadcast task to ThreadPool");
        }
    }
}
