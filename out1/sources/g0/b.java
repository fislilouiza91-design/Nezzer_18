package g0;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.mtop.IssrRequestCallback;
import k0.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class b implements IssrRequestCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final g f13418a;

    public b(g gVar) {
        this.f13418a = gVar;
    }

    @Nullable
    public final g a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1151538719") ? (g) iSurgeon.surgeon$dispatch("1151538719", new Object[]{this}) : this.f13418a;
    }
}
