package ec;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public abstract f a(e eVar);

    public final Context b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "933412692")) {
            return (Context) iSurgeon.surgeon$dispatch("933412692", new Object[]{this});
        }
        return null;
    }
}
