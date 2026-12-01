package aa0;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.downgrade.AEDowngrade;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements qr0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    public final void init(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2123999946")) {
            iSurgeon.surgeon$dispatch("2123999946", new Object[]{this, application});
            return;
        }
        if (b.compareAndSet(false, true)) {
            HashMap map = new HashMap();
            map.put("packageName", wa0.b.a());
            map.put("process", com.aliexpress.service.utils.u.c(application));
            map.put("appVersion", com.aliexpress.service.utils.a.k(com.aidc.immortal.a.a));
            AEDowngrade.INSTANCE.a().init(application, map, y51.c.b().a().isDebug());
        }
    }
}
