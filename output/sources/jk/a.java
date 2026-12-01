package jk;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a<T> extends b<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f57071a;

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "184234087")) {
            return ((Integer) iSurgeon.surgeon$dispatch("184234087", new Object[]{this})).intValue();
        }
        ArrayList arrayList = this.f57071a;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final T b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1487247645")) {
            return (T) iSurgeon.surgeon$dispatch("-1487247645", new Object[]{this, Integer.valueOf(i12)});
        }
        ArrayList arrayList = this.f57071a;
        if (arrayList != null) {
            return (T) arrayList.get(i12);
        }
        return null;
    }

    public final void c(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1041948623")) {
            iSurgeon.surgeon$dispatch("-1041948623", new Object[]{this, arrayList});
        } else {
            this.f57071a = arrayList;
        }
    }
}
