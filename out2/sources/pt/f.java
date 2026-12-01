package pt;

import androidx.lifecycle.e0;
import com.alibaba.arch.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements e.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ e0<h> a;

    public f(e0 e0Var) {
        this.a = e0Var;
    }

    @Override // pt.e.a
    public final void a(@Nullable String str, @Nullable Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1473885042")) {
            iSurgeon.surgeon$dispatch("1473885042", new Object[]{this, str, th});
            return;
        }
        h hVar = h.d;
        Exception runtimeException = th instanceof Exception ? (Exception) th : null;
        if (runtimeException == null) {
            runtimeException = new RuntimeException(th);
        }
        this.a.m(h.a.a(str, runtimeException));
    }

    @Override // pt.e.a
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "951556544")) {
            iSurgeon.surgeon$dispatch("951556544", new Object[]{this});
        } else {
            this.a.m(h.d);
        }
    }
}
