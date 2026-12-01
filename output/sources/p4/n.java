package p4;

import android.text.Editable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Editable f65502d;

    public final Editable f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1632276685") ? (Editable) iSurgeon.surgeon$dispatch("-1632276685", new Object[]{this}) : this.f65502d;
    }

    public final void g(Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313200255")) {
            iSurgeon.surgeon$dispatch("1313200255", new Object[]{this, editable});
        } else {
            this.f65502d = editable;
        }
    }
}
