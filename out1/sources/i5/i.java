package i5;

import com.ahe.android.hybridengine.view.AHENativeAutoLoopRecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AHENativeAutoLoopRecyclerView f13922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f13923b;

    public i(AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView, int i10) {
        this.f13922a = aHENativeAutoLoopRecyclerView;
        this.f13923b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1822938745")) {
            iSurgeon.surgeon$dispatch("-1822938745", new Object[]{this});
        } else {
            this.f13922a.scrollToPosition(this.f13923b);
        }
    }
}
