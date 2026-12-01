package o40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final k a = new k();
    public static boolean b;
    public static boolean c;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1182033293")) {
            iSurgeon.surgeon$dispatch("1182033293", new Object[]{this});
        } else {
            gd0.e.a.a().q("Page_Home");
        }
    }

    public final void b(@Nullable ec.l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-203678846")) {
            iSurgeon.surgeon$dispatch("-203678846", new Object[]{this, lVar});
        } else {
            if (c) {
                return;
            }
            c = true;
            gd0.e.a.a().a("Page_Home", lVar);
        }
    }

    public final void c(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1348586217")) {
            iSurgeon.surgeon$dispatch("-1348586217", new Object[]{this, Boolean.valueOf(z)});
        } else {
            if (b) {
                return;
            }
            gd0.e.a.a().p("Page_Home", z);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1508867006")) {
            iSurgeon.surgeon$dispatch("-1508867006", new Object[]{this});
        } else {
            gd0.e.a.a().j("Page_Home");
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "708038535")) {
            iSurgeon.surgeon$dispatch("708038535", new Object[]{this});
            return;
        }
        if (b) {
            return;
        }
        b = true;
        j jVar = j.a;
        boolean zH0 = true ^ jVar.h0();
        gd0.e eVar = gd0.e.a;
        eVar.a().m("Page_Home", jVar.V(), zH0);
        eVar.a().i("Page_Home");
    }
}
