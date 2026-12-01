package aa0;

import android.app.Activity;
import android.database.ContentObserver;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.app.BaseApplication;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q0 extends ContentObserver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(WeakReference weakReference, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-584664073")) {
            iSurgeon.surgeon$dispatch("-584664073", new Object[]{weakReference, Boolean.valueOf(z)});
        } else {
            o0.c(o0.a, weakReference, z);
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-405689502")) {
            iSurgeon.surgeon$dispatch("-405689502", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        super.onChange(z);
        o0 o0Var = o0.a;
        final boolean zF = o0Var.f();
        Activity topActivity = BaseApplication.getTopActivity();
        StringBuilder sbA = sf.g.a("MediaStore changed: floatingPanel=", ", top=", zF);
        sbA.append(topActivity != null ? topActivity.getClass().getName() : null);
        com.aliexpress.module.launcher.monitor.util.a.b("ScreenshotUriResolver", sbA.toString(), new Object[0]);
        if (topActivity == null || !(zF || r0.a().contains(topActivity.getClass().getName()))) {
            StringBuilder sb = new StringBuilder("not target page, skip. top=");
            sb.append(topActivity != null ? topActivity.getClass().getName() : null);
            com.aliexpress.module.launcher.monitor.util.a.b("ScreenshotUriResolver", sb.toString(), new Object[0]);
        } else {
            if (topActivity.isFinishing() || topActivity.isDestroyed() || !o0.d(o0Var)) {
                return;
            }
            final WeakReference weakReference = new WeakReference(topActivity);
            ((com.alibaba.arch.e) hh0.a.d.a()).b.execute(new Runnable() { // from class: aa0.p0
                @Override // java.lang.Runnable
                public final void run() {
                    q0.a(weakReference, zF);
                }
            });
        }
    }
}
