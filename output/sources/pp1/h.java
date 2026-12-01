package pp1;

import androidx.databinding.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class h<T> extends k.a<k<T>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // androidx.databinding.k.a
    public final void onChanged(k<T> kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1372880782")) {
            iSurgeon.surgeon$dispatch("-1372880782", new Object[]{this, kVar});
        }
    }

    @Override // androidx.databinding.k.a
    public final void onItemRangeMoved(k<T> kVar, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-295544618")) {
            iSurgeon.surgeon$dispatch("-295544618", new Object[]{this, kVar, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
        }
    }
}
