package aa0;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.work.Configuration;
import androidx.work.WorkManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a1 implements qr0.r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a1 a = new a1();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    public static void a(Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1619357458")) {
            iSurgeon.surgeon$dispatch("1619357458", new Object[]{th});
            return;
        }
        kotlin.jvm.internal.i.f(th, "t");
        if (!(th instanceof IllegalStateException)) {
            throw th;
        }
        if ("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.".equals(th.getMessage())) {
            System.err.println("WorkManagerInit handleException: " + th.getMessage() + ", cause: " + th.getCause());
        }
    }

    @SuppressLint({"RestrictedApi"})
    public final void init(@Nullable Application application) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2094324006")) {
            iSurgeon.surgeon$dispatch("-2094324006", new Object[]{this, application});
            return;
        }
        if (!b.compareAndSet(false, true) || application == null) {
            return;
        }
        try {
            Configuration.Builder builder = new Configuration.Builder();
            if (StartupAB.G().j0()) {
                builder.setInitializationExceptionHandler(new z0());
            }
            WorkManager.initialize(application, builder.build());
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
        Result.box-impl(obj);
    }
}
