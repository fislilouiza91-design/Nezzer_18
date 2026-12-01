package v90;

import android.app.Activity;
import android.os.Handler;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.app.BaseApplication;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements BaseApplication.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Handler a;

    public a(Handler handler) {
        this.a = handler;
    }

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1865512875")) {
            iSurgeon.surgeon$dispatch("1865512875", new Object[0]);
        } else {
            b.b = null;
        }
    }

    public final void a(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1413335078")) {
            iSurgeon.surgeon$dispatch("-1413335078", new Object[]{this, activity});
            return;
        }
        i.f(activity, "activity");
        b.b = new WeakReference<>(activity);
        this.a.postDelayed(new com.aliexpress.app.init.tasks.f(1), 800L);
    }

    public final void b(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1030831642")) {
            iSurgeon.surgeon$dispatch("-1030831642", new Object[]{this, activity});
        } else {
            i.f(activity, "activity");
        }
    }
}
