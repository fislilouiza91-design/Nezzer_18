package g40;

import android.view.View;
import androidx.core.view.e1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements e1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // androidx.core.view.e1
    public final void onAnimationCancel(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1475191210")) {
            iSurgeon.surgeon$dispatch("-1475191210", new Object[]{this, view});
        }
    }

    @Override // androidx.core.view.e1
    public final void onAnimationEnd(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1075344921")) {
            iSurgeon.surgeon$dispatch("1075344921", new Object[]{this, view});
        }
    }

    @Override // androidx.core.view.e1
    public final void onAnimationStart(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-278579680")) {
            iSurgeon.surgeon$dispatch("-278579680", new Object[]{this, view});
        } else {
            view.setVisibility(0);
        }
    }
}
