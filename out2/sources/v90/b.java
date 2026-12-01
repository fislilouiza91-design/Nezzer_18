package v90;

import android.app.Activity;
import android.os.Handler;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @Nullable
    public static WeakReference<Activity> b;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1796038912")) {
            iSurgeon.surgeon$dispatch("1796038912", new Object[]{this});
            return;
        }
        WeakReference<Activity> weakReference = b;
        if (weakReference != null) {
            i.c(weakReference);
            if (weakReference.get() != null) {
                WeakReference<Activity> weakReference2 = b;
                i.c(weakReference2);
                AEBasicActivity aEBasicActivity = (Activity) weakReference2.get();
                if (aEBasicActivity instanceof AEBasicActivity) {
                    ke.i.D(aEBasicActivity.getPage(), "Home");
                }
            }
        }
    }

    public final void b(@NotNull BaseInitApplication baseInitApplication, @NotNull Handler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "771766577")) {
            iSurgeon.surgeon$dispatch("771766577", new Object[]{this, baseInitApplication, handler});
            return;
        }
        i.f(baseInitApplication, "context");
        i.f(handler, "mainHandler");
        baseInitApplication.registerActivityUserCallbacks(new a(handler));
    }
}
