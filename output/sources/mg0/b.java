package mg0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // mg0.c
    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-726709803")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-726709803", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // mg0.c
    public final void b(View view, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1938677951")) {
            iSurgeon.surgeon$dispatch("1938677951", new Object[]{this, view, str});
        }
    }
}
