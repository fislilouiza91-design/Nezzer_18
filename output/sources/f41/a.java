package f41;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends qp1.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1838846626") ? ((Long) iSurgeon.surgeon$dispatch("-1838846626", new Object[]{this, Integer.valueOf(i12)})).longValue() : i12;
    }
}
