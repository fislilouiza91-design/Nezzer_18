package com.alibaba.aliexpress.gundam.ocean.mtop;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-836801228")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-836801228", new Object[0])).intValue();
        }
        return 401;
    }

    public static boolean b(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "568056543")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("568056543", new Object[]{Integer.valueOf(i10)})).booleanValue();
        }
        return i10 == 401;
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "555787682")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("555787682", new Object[0])).booleanValue();
        }
        ic.a.InterfaceC0139a interfaceC0139aF = ic.a.c().f();
        if (interfaceC0139aF != null) {
            return interfaceC0139aF.a();
        }
        return false;
    }
}
