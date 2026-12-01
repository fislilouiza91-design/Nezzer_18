package tj;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f69342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f69343b;

    public h(a aVar, j jVar) {
        this.f69342a = aVar;
        this.f69343b = jVar;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1707895016")) {
            iSurgeon.surgeon$dispatch("-1707895016", new Object[]{this});
        } else {
            this.f69342a.d();
            this.f69343b.f69348d.m(Boolean.FALSE);
        }
    }

    public final void b(@Nullable Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "80842112")) {
            iSurgeon.surgeon$dispatch("80842112", new Object[]{this, exc});
        } else {
            this.f69342a.e();
            this.f69343b.f69348d.m(Boolean.FALSE);
        }
    }

    public final void c(Object obj) {
        Boolean bool = (Boolean) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "572383103")) {
            iSurgeon.surgeon$dispatch("572383103", new Object[]{this, bool});
            return;
        }
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            a aVar = this.f69342a;
            if (zBooleanValue) {
                aVar.c();
            } else {
                aVar.f();
            }
            this.f69343b.f69348d.m(bool);
        }
    }
}
