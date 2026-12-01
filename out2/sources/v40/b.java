package v40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import tg0.e;
import x40.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a = d.a.m();

    @NotNull
    public String b;
    public a c;

    public b() {
        String strG = e.q().g();
        i.e(strG, "getInstance().countryCode");
        this.b = strG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1314878386")) {
            iSurgeon.surgeon$dispatch("-1314878386", new Object[]{this});
        } else {
            this.c = new a();
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1105744258")) {
            iSurgeon.surgeon$dispatch("1105744258", new Object[]{this});
            return;
        }
        if (this.a) {
            a aVar = this.c;
            if (aVar != null) {
                aVar.a(this.b);
            } else {
                i.o("mDisplayTrack");
                throw null;
            }
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1952481070")) {
            iSurgeon.surgeon$dispatch("1952481070", new Object[]{this});
            return;
        }
        if (this.a) {
            a aVar = this.c;
            if (aVar != null) {
                aVar.a(this.b);
            } else {
                i.o("mDisplayTrack");
                throw null;
            }
        }
    }

    public final void c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1495028184")) {
            iSurgeon.surgeon$dispatch("1495028184", new Object[]{this, str});
            return;
        }
        if (i.a(this.b, str)) {
            return;
        }
        a();
        this.b = str;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1314878386")) {
            iSurgeon2.surgeon$dispatch("-1314878386", new Object[]{this});
        } else {
            this.c = new a();
        }
    }
}
