package gv;

import android.view.FrameMetrics;
import androidx.annotation.RequiresApi;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.middletier.fc.ui.IUIBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@RequiresApi(IUIBridge.UI_INFO_26_ON_STOP)
public class w extends u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // gv.u
    public final long m(@NotNull FrameMetrics frameMetrics) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-394236800")) {
            return ((Long) iSurgeon.surgeon$dispatch("-394236800", new Object[]{this, frameMetrics})).longValue();
        }
        kotlin.jvm.internal.i.f(frameMetrics, "frameMetrics");
        return frameMetrics.getMetric(10);
    }
}
