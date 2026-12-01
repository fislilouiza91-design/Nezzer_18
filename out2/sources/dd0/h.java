package dd0;

import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.monitor.blockcanary.LooperMonitor;
import java.util.Arrays;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public c.a a;
    public long b;

    public final void a() {
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1678992976")) {
            iSurgeon.surgeon$dispatch("-1678992976", new Object[]{this});
            return;
        }
        if (i.a(Looper.myLooper(), Looper.getMainLooper())) {
            throw new RuntimeException("doSample() should not be called in main thread");
        }
        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
        if (g.d(stackTrace)) {
            return;
        }
        int iA = g.a(stackTrace);
        boolean z = iA < 0;
        if (z) {
            String strC = g.c(stackTrace);
            i.e(strC, "stackTrace2StrWithoutLineNumber(stackTrace)");
            byte[] bytes = strC.getBytes(kotlin.text.d.b);
            i.e(bytes, "(this as java.lang.String).getBytes(charset)");
            strA = ph.f.a(bytes);
        } else {
            String strC2 = g.c((StackTraceElement[]) Arrays.copyOfRange(stackTrace, 0, iA + 1));
            i.e(strC2, "stackTrace2StrWithoutLineNumber(realStack)");
            byte[] bytes2 = strC2.getBytes(kotlin.text.d.b);
            i.e(bytes2, "(this as java.lang.String).getBytes(charset)");
            strA = ph.f.a(bytes2);
        }
        d dVar = new d();
        dVar.l(stackTrace);
        dVar.j(z);
        dVar.g(strA);
        dVar.h(System.currentTimeMillis() - this.b);
        dVar.k(LooperMonitor.a.c());
        c.a aVar = this.a;
        if (aVar == null) {
            return;
        }
        aVar.a(dVar);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1552953002")) {
            iSurgeon.surgeon$dispatch("-1552953002", new Object[]{this});
        } else {
            this.b = System.currentTimeMillis();
        }
    }

    public final void c(@NotNull c.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2024692244")) {
            iSurgeon.surgeon$dispatch("2024692244", new Object[]{this, aVar});
        } else {
            this.a = aVar;
        }
    }
}
