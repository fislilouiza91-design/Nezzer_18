package ks;

import android.os.Handler;
import android.os.HandlerThread;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import java.util.Stack;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final Stack<Runnable> a = new Stack<>();
    public final Handler b;

    public a() {
        HandlerThread handlerThread = new HandlerThread("PageFlashNetDataThread", 10);
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
    }

    public final synchronized void a(@NotNull Runnable runnable) {
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "98369199")) {
            iSurgeon.surgeon$dispatch("98369199", new Object[]{this, runnable});
            return;
        }
        String config = OrangeConfig.getInstance().getConfig("page_flash_switchs", "executorMaxStackSize", "5");
        if (this.a.size() >= ((config == null || (numH = s.h(config)) == null) ? 5 : numH.intValue())) {
            this.a.remove(0);
        }
        this.a.push(runnable);
        b();
    }

    public final synchronized void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "752117610")) {
            iSurgeon.surgeon$dispatch("752117610", new Object[]{this});
            return;
        }
        if (!this.a.isEmpty()) {
            Runnable runnablePop = this.a.pop();
            Handler handler = this.b;
            if (handler == null) {
                i.o("handler");
                throw null;
            }
            handler.post(runnablePop);
        }
    }
}
