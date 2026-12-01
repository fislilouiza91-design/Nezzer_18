package bc0;

import android.os.Handler;
import android.os.HandlerThread;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends HandlerThread {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a;

    @Nullable
    public static final Handler b;

    static {
        b bVar = new b("AHEImageAsyncWorkHandler");
        a = bVar;
        bVar.start();
        b = new Handler(bVar.getLooper());
    }

    public final void a(@NotNull ub0.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018055577")) {
            iSurgeon.surgeon$dispatch("-2018055577", new Object[]{this, fVar});
            return;
        }
        Handler handler = b;
        if (handler == null) {
            return;
        }
        handler.post(fVar);
    }
}
