package r20;

import android.os.Handler;
import android.os.HandlerThread;
import androidx.core.app.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public HandlerThread a;

    @Nullable
    public Handler b;

    public static void a(Runnable runnable, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "85398338")) {
            iSurgeon.surgeon$dispatch("85398338", new Object[]{str, runnable});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        s20.a aVar = s20.a.a;
        aVar.e(str, "begin");
        runnable.run();
        aVar.e(str, i.l(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "end, cost: "));
    }

    public final void b(@NotNull final Runnable runnable, @NotNull final String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-648050360")) {
            iSurgeon.surgeon$dispatch("-648050360", new Object[]{this, str, runnable});
            return;
        }
        if (this.b == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-324875768")) {
                iSurgeon2.surgeon$dispatch("-324875768", new Object[]{this});
            } else if (this.a == null) {
                HandlerThread handlerThreadB = a0.b("ae-galaxy-cache");
                this.b = new Handler(handlerThreadB.getLooper());
                l lVar = l.a;
                this.a = handlerThreadB;
            }
        }
        Handler handler = this.b;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: r20.a
            @Override // java.lang.Runnable
            public final void run() {
                b.a(runnable, str);
            }
        });
    }
}
