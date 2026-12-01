package aa0;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o implements qr0.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final o a = new o();

    public final void a(@Nullable Application application, @Nullable HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-831810317")) {
            iSurgeon.surgeon$dispatch("-831810317", new Object[]{this, application, map});
            return;
        }
        he.b.b = ((za0.d) za0.k.d(za0.d.class)).s().a();
        he.b.a = 1;
        he.c.f = 3;
        he.b.a();
    }
}
