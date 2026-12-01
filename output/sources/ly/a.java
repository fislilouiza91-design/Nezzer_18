package ly;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public b f61542a;

    public final void a(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-853911132")) {
            iSurgeon.surgeon$dispatch("-853911132", new Object[]{this, bVar});
        } else {
            this.f61542a = bVar;
            d(bVar);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1367250081")) {
            iSurgeon.surgeon$dispatch("1367250081", new Object[]{this});
        } else {
            e();
            this.f61542a = null;
        }
    }

    @Nullable
    public final b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1802611386") ? (b) iSurgeon.surgeon$dispatch("1802611386", new Object[]{this}) : this.f61542a;
    }

    public void d(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1626475794")) {
            iSurgeon.surgeon$dispatch("1626475794", new Object[]{this, bVar});
        }
    }

    public void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379382641")) {
            iSurgeon.surgeon$dispatch("-1379382641", new Object[]{this});
        }
    }

    public void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1485207571")) {
            iSurgeon.surgeon$dispatch("1485207571", new Object[]{this});
        }
    }

    public void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "444580948")) {
            iSurgeon.surgeon$dispatch("444580948", new Object[]{this});
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-610650950")) {
            iSurgeon.surgeon$dispatch("-610650950", new Object[]{this});
        } else {
            f();
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "577330491")) {
            iSurgeon.surgeon$dispatch("577330491", new Object[]{this});
        } else {
            g();
        }
    }
}
