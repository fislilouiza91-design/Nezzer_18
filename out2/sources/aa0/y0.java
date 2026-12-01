package aa0;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitNetwork;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class y0 implements qr0.q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final y0 a = new y0();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    public final void init(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705776391")) {
            iSurgeon.surgeon$dispatch("-705776391", new Object[]{this, application});
        } else if (b.compareAndSet(false, true)) {
            j51.a.f(application, InitNetwork.INSTANCE.a());
        }
    }
}
