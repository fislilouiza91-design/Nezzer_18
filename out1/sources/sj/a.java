package sj;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "856458486")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("856458486", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1666978943")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1666978943", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
