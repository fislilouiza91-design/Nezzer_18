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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f5778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static final Handler f5779b;

    static {
        b bVar = new b("AHEImageAsyncWorkHandler");
        f5778a = bVar;
        bVar.start();
        f5779b = new Handler(bVar.getLooper());
    }

    public final void a(@NotNull ub0.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018055577")) {
            iSurgeon.surgeon$dispatch("-2018055577", new Object[]{this, fVar});
            return;
        }
        Handler handler = f5779b;
        if (handler == null) {
            return;
        }
        handler.post(fVar);
    }
}
