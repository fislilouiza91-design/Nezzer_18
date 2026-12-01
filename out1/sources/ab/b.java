package ab;

import a9.i;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.core.app.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f103a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static HandlerThread f104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static Handler f105c;

    public final void a(@Nullable i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1873340904")) {
            iSurgeon.surgeon$dispatch("-1873340904", new Object[]{this, iVar});
            return;
        }
        c();
        Handler handler = f105c;
        if (handler != null) {
            handler.post(iVar);
        }
    }

    public final void b(long j10, @NotNull Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "611660244")) {
            iSurgeon.surgeon$dispatch("611660244", new Object[]{this, Long.valueOf(j10), runnable});
            return;
        }
        c();
        Handler handler = f105c;
        if (handler != null) {
            handler.postDelayed(runnable, j10);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1730746136")) {
            iSurgeon.surgeon$dispatch("-1730746136", new Object[]{this});
            return;
        }
        HandlerThread handlerThread = f104b;
        if (handlerThread != null) {
            kotlin.jvm.internal.i.c(handlerThread);
            if (handlerThread.isAlive()) {
                return;
            }
        }
        HandlerThread handlerThreadB = a0.b("search_handler_thread");
        f105c = new Handler(handlerThreadB.getLooper());
        f104b = handlerThreadB;
    }
}
