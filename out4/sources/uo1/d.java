package uo1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d<T> extends f<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void m(T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-712086510")) {
            iSurgeon.surgeon$dispatch("-712086510", new Object[]{this, t});
        } else {
            super/*androidx.lifecycle.LiveData*/.m(t);
            n();
        }
    }
}
