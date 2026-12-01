package tj;

import com.alibaba.global.payment.ui.viewmodel.p0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f16193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f16194b;

    public i(k kVar, p0 p0Var) {
        this.f16193a = kVar;
        this.f16194b = p0Var;
    }

    public final void a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "849467624")) {
            iSurgeon.surgeon$dispatch("849467624", new Object[]{this, str});
            return;
        }
        k kVar = this.f16193a;
        if (kVar != null) {
            kVar.e();
        }
        this.f16194b.b();
    }

    public final void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1391081163")) {
            iSurgeon.surgeon$dispatch("-1391081163", new Object[]{this, str});
            return;
        }
        k kVar = this.f16193a;
        if (kVar != null) {
            kVar.f();
        }
        this.f16194b.c(str);
    }
}
