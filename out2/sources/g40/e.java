package g40;

import android.view.View;
import androidx.core.view.e1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements e1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ g a;

    public e(g gVar) {
        this.a = gVar;
    }

    public final void onAnimationCancel(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1599264457")) {
            iSurgeon.surgeon$dispatch("-1599264457", new Object[]{this, view});
        }
    }

    public final void onAnimationEnd(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1998028504")) {
            iSurgeon.surgeon$dispatch("1998028504", new Object[]{this, view});
        } else {
            this.a.f(view);
        }
    }

    public final void onAnimationStart(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1657080607")) {
            iSurgeon.surgeon$dispatch("1657080607", new Object[]{this, view});
        }
    }
}
