package u3;

import anet.channel.util.ALog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            com.google.android.play.core.splitinstall.internal.q.a = Boolean.valueOf(com.google.android.play.core.splitinstall.internal.q.a());
            com.google.android.play.core.splitinstall.internal.q.b = System.currentTimeMillis();
        } catch (Exception e10) {
            ALog.g("awcn.PowerSaveUtils", "Async update power save mode failed", null, e10, new Object[0]);
        }
    }
}
