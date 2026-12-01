package jk;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class d<T> extends androidx.viewpager.widget.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // androidx.viewpager.widget.a
    public final int getItemPosition(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1494531664")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1494531664", new Object[]{this, obj})).intValue();
        }
        return -2;
    }
}
