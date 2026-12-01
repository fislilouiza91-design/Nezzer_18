package pp1;

import androidx.databinding.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class h<T> extends k.a<k<T>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void onChanged(k<T> kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1372880782")) {
            iSurgeon.surgeon$dispatch("-1372880782", new Object[]{this, kVar});
        }
    }

    public final void onItemRangeMoved(k<T> kVar, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-295544618")) {
            iSurgeon.surgeon$dispatch("-295544618", new Object[]{this, kVar, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }
}
