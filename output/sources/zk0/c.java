package zk0;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c implements ViewTreeObserver.OnGlobalLayoutListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f75440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f75441b;

    public c(FrameLayout frameLayout, int i12) {
        this.f75440a = frameLayout;
        this.f75441b = i12;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1609387854")) {
            iSurgeon.surgeon$dispatch("-1609387854", new Object[]{this});
            return;
        }
        FrameLayout frameLayout = this.f75440a;
        frameLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int height = frameLayout.getHeight();
        int i12 = this.f75441b;
        if (height > i12) {
            frameLayout.getLayoutParams().height = i12;
            frameLayout.requestLayout();
        }
    }
}
