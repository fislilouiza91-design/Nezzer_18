package aa0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.safemode.startup.StartupContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n implements qr0.j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final n a = new n();

    @Nullable
    public static ba0.a b;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "625112465")) {
            iSurgeon.surgeon$dispatch("625112465", new Object[]{this});
            return;
        }
        ba0.a aVar = b;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1144347612")) {
            iSurgeon.surgeon$dispatch("-1144347612", new Object[]{this});
            return;
        }
        ba0.a aVar = b;
        if (aVar != null) {
            aVar.c();
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1771420159")) {
            iSurgeon.surgeon$dispatch("-1771420159", new Object[]{this});
            return;
        }
        ba0.a aVar = b;
        if (aVar != null) {
            aVar.b();
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "534426436")) {
            iSurgeon.surgeon$dispatch("534426436", new Object[]{this});
            return;
        }
        ba0.a aVar = b;
        if (aVar != null) {
            aVar.d();
        }
    }

    public final void e(@Nullable StartupContext startupContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524805625")) {
            iSurgeon.surgeon$dispatch("1524805625", new Object[]{this, startupContext});
        } else {
            b = ba0.m.a.a(startupContext);
        }
    }
}
