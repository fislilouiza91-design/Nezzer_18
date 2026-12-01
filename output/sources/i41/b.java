package i41;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.view.im.card.FullStoreInfoCardView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FullStoreInfoCardView f55663a;

    public b(FullStoreInfoCardView fullStoreInfoCardView) {
        this.f55663a = fullStoreInfoCardView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-382721965")) {
            iSurgeon.surgeon$dispatch("-382721965", new Object[]{this});
        } else {
            this.f55663a.f38861r = true;
        }
    }
}
