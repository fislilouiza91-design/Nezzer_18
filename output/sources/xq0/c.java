package xq0;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class c implements qe.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // qe.e
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1519301745")) {
            iSurgeon.surgeon$dispatch("1519301745", new Object[]{this});
        }
    }

    @Override // qe.e
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1746194036")) {
            iSurgeon.surgeon$dispatch("1746194036", new Object[]{this});
        }
    }

    @Override // qe.e
    public Context getContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1521229171")) {
            return (Context) iSurgeon.surgeon$dispatch("-1521229171", new Object[]{this});
        }
        return null;
    }
}
