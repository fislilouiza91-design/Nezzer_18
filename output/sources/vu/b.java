package vu;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements ViewTreeObserver.OnGlobalLayoutListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f71739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f71740b;

    public b(FrameLayout frameLayout, int i12) {
        this.f71739a = frameLayout;
        this.f71740b = i12;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-434910421")) {
            iSurgeon.surgeon$dispatch("-434910421", new Object[]{this});
            return;
        }
        FrameLayout frameLayout = this.f71739a;
        frameLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int height = frameLayout.getHeight();
        int i12 = this.f71740b;
        if (height > i12) {
            frameLayout.getLayoutParams().height = i12;
            frameLayout.requestLayout();
        }
    }
}
