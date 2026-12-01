package ou;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends ri.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "891443075")) {
            iSurgeon.surgeon$dispatch("891443075", new Object[]{this});
            return;
        }
        try {
            super.dismiss();
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(g.a(th2));
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2033959040")) {
            iSurgeon.surgeon$dispatch("-2033959040", new Object[]{this});
            return;
        }
        try {
            super.show();
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(g.a(th2));
        }
    }
}
