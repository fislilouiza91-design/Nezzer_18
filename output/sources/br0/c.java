package br0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c implements xf1.a.InterfaceC1060a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // xf1.a.InterfaceC1060a
    public final String a(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1341820410") ? (String) iSurgeon.surgeon$dispatch("1341820410", new Object[]{this, str, str2}) : str2;
    }
}
