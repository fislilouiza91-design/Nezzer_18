package te;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class d<T> implements qe.e<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16111a;

    public d(Context context) {
        this.f16111a = context;
    }

    @Override // qe.e
    public void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2026201454")) {
            iSurgeon.surgeon$dispatch("-2026201454", new Object[]{this});
        }
    }

    @Override // qe.e
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1799309163")) {
            iSurgeon.surgeon$dispatch("-1799309163", new Object[]{this});
        }
    }

    @Override // qe.e
    public Context getContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-844545746") ? (Context) iSurgeon.surgeon$dispatch("-844545746", new Object[]{this}) : this.f16111a;
    }
}
