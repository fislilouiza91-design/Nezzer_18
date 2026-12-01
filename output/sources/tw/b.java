package tw;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b implements qe.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // qe.e
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1790093028")) {
            iSurgeon.surgeon$dispatch("-1790093028", new Object[]{this});
        }
    }

    @Override // qe.e
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1563200737")) {
            iSurgeon.surgeon$dispatch("-1563200737", new Object[]{this});
        }
    }

    @Override // qe.e
    public final Context getContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1037183160")) {
            return (Context) iSurgeon.surgeon$dispatch("1037183160", new Object[]{this});
        }
        return null;
    }
}
