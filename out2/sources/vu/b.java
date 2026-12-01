package vu;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements ViewTreeObserver.OnGlobalLayoutListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ int b;

    public b(FrameLayout frameLayout, int i) {
        this.a = frameLayout;
        this.b = i;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-434910421")) {
            iSurgeon.surgeon$dispatch("-434910421", new Object[]{this});
            return;
        }
        FrameLayout frameLayout = this.a;
        frameLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int height = frameLayout.getHeight();
        int i = this.b;
        if (height > i) {
            frameLayout.getLayoutParams().height = i;
            frameLayout.requestLayout();
        }
    }
}
