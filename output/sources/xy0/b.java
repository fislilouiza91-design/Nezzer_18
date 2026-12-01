package xy0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.settings.privacy.service.IIsEuListener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f73477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IIsEuListener f73478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f73479c;

    public b(View view, IIsEuListener iIsEuListener, boolean z12) {
        this.f73477a = z12;
        this.f73478b = iIsEuListener;
        this.f73479c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2016119253")) {
            iSurgeon.surgeon$dispatch("2016119253", new Object[]{this});
            return;
        }
        boolean z12 = this.f73477a;
        View view = this.f73479c;
        IIsEuListener iIsEuListener = this.f73478b;
        if (z12) {
            iIsEuListener.isEu();
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        iIsEuListener.notEu();
        if (view != null) {
            view.setVisibility(8);
        }
    }
}
