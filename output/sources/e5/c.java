package e5;

import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.widget.AHEOptimizeWrapperWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AHEOptimizeWrapperWidgetNode f51914e;

    public final AHEWidgetNode i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1128192153") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1128192153", new Object[]{this}) : this.f51914e;
    }

    public final void j(@NonNull AHEOptimizeWrapperWidgetNode aHEOptimizeWrapperWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "865839599")) {
            iSurgeon.surgeon$dispatch("865839599", new Object[]{this, aHEOptimizeWrapperWidgetNode});
        } else {
            this.f51914e = aHEOptimizeWrapperWidgetNode;
        }
    }
}
