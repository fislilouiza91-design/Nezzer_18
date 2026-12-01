package gs;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.sre.white.WhiteDetectConfig;
import com.aliexpress.framework.base.AEBasicActivity;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final l a = new l();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    public static final boolean a(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "602679790")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("602679790", new Object[]{a, activity})).booleanValue();
        }
        if (activity instanceof AEBasicActivity) {
            String simpleName = activity.getClass().getSimpleName();
            if (!TextUtils.isEmpty(simpleName)) {
                boolean zD = WhiteDetectConfig.d.D(simpleName);
                com.aliexpress.adc.utils.d.a.g("enableDetectByPage = " + zD + ", name = " + simpleName + ' ');
                return zD;
            }
        }
        return false;
    }

    public static final boolean b(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-388935093")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-388935093", new Object[]{a, activity})).booleanValue();
        }
        if (activity instanceof AEBasicActivity) {
            String simpleName = activity.getClass().getSimpleName();
            if (!TextUtils.isEmpty(simpleName)) {
                boolean zI = WhiteDetectConfig.d.I(simpleName);
                com.aliexpress.adc.utils.d.a.g("enableObserveActivity = " + zI + ", name = " + simpleName + ' ');
                return zI;
            }
        }
        return false;
    }

    public final void c(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "851404171")) {
            iSurgeon.surgeon$dispatch("851404171", new Object[]{this, application});
            return;
        }
        kotlin.jvm.internal.i.f(application, "context");
        if (b.compareAndSet(false, true)) {
            com.aliexpress.adc.utils.d.a.g("WhiteScreenDetectManager start init");
            if (WhiteDetectConfig.d.H(application)) {
                Context applicationContext = application.getApplicationContext();
                Application application2 = applicationContext instanceof Application ? (Application) applicationContext : null;
                if (application2 != null) {
                    application2.registerActivityLifecycleCallbacks(new k());
                }
            }
        }
    }
}
