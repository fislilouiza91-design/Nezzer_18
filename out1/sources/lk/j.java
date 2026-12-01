package lk;

import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j extends k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public j(@NonNull View view) {
        super(view, view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
    }

    @Override // com.alibaba.global.payment.ui.edge.RelativeEdge
    public final void b(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1494072992")) {
            iSurgeon.surgeon$dispatch("1494072992", new Object[]{this, view});
        } else {
            view.setPaddingRelative(this.f11226c, this.f11227d, this.f11228e, this.f11229f);
        }
    }

    public final j e(int i10, @NonNull o1.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "171084231")) {
            return (j) iSurgeon.surgeon$dispatch("171084231", new Object[]{this, bVar, Integer.valueOf(i10)});
        }
        c(i10, bVar);
        return this;
    }
}
