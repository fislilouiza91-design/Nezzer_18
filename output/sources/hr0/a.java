package hr0;

import android.view.View;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.res.AEPopLayerPureViewCallback;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements AEPopLayerPureViewCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f55225a;

    public a(FrameLayout frameLayout) {
        this.f55225a = frameLayout;
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.res.AEPopLayerPureViewCallback
    public final void onPopLayerPureViewCreateFailed(@NotNull String errorMsg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-607918343")) {
            iSurgeon.surgeon$dispatch("-607918343", new Object[]{this, errorMsg});
            return;
        }
        i.f(errorMsg, "errorMsg");
        FrameLayout frameLayout = this.f55225a;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.res.AEPopLayerPureViewCallback
    public final void onPopLayerPureViewCreated(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "845361496")) {
            iSurgeon.surgeon$dispatch("845361496", new Object[]{this, view});
            return;
        }
        i.f(view, "view");
        FrameLayout frameLayout = this.f55225a;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        if (frameLayout != null) {
            frameLayout.addView(view);
        }
    }
}
