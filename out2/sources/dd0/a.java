package dd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.monitor.blockcanary.LooperMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0098a a = new C0098a();

    @NotNull
    public static final c b = new c();

    /* JADX INFO: renamed from: dd0.a$a, reason: collision with other inner class name */
    public static final class C0098a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        public final void a(@NotNull ed0.d.a.C0109a c0109a) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1985265452")) {
                iSurgeon.surgeon$dispatch("1985265452", new Object[]{this, c0109a});
            } else {
                a.b.a(c0109a);
            }
        }

        @JvmStatic
        public final void b(@NotNull ed0.d.a.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "149450828")) {
                iSurgeon.surgeon$dispatch("149450828", new Object[]{this, bVar});
            } else {
                a.b.b(bVar);
            }
        }

        @JvmStatic
        public final void c(@NotNull ed0.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-142912004")) {
                iSurgeon.surgeon$dispatch("-142912004", new Object[]{this, cVar});
            } else {
                b.a.b(cVar);
                a.b.c();
            }
        }

        @JvmStatic
        public final void d(@NotNull LooperMonitor.SamplerType samplerType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-86046811")) {
                iSurgeon.surgeon$dispatch("-86046811", new Object[]{this, samplerType});
            } else {
                i.f(samplerType, "type");
                LooperMonitor.a.f(samplerType);
            }
        }
    }
}
