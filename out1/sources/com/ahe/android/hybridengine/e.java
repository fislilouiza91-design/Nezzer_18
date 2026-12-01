package com.ahe.android.hybridengine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static float a(AHERuntimeContext aHERuntimeContext, float f10) {
        f fVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-198801060")) {
            return ((Float) iSurgeon.surgeon$dispatch("-198801060", new Object[]{aHERuntimeContext, Float.valueOf(f10)})).floatValue();
        }
        if (c()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1393334796")) {
                return ((Float) iSurgeon2.surgeon$dispatch("1393334796", new Object[]{aHERuntimeContext, Float.valueOf(f10)})).floatValue();
            }
            AHEEngineConfig aHEEngineConfigP = aHERuntimeContext.p();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-667400617")) {
                fVarB = (f) iSurgeon3.surgeon$dispatch("-667400617", new Object[]{aHEEngineConfigP});
            } else {
                fVarB = aHEEngineConfigP == null ? null : aHEEngineConfigP.b();
            }
            if (fVarB != null) {
                return fVarB.a(Float.valueOf(f10)).floatValue();
            }
        }
        return f10;
    }

    public static float b(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-158168936") ? ((Float) iSurgeon.surgeon$dispatch("-158168936", new Object[]{Float.valueOf(f10)})).floatValue() : f10;
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1435011585")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1435011585", new Object[0])).booleanValue();
        }
        return false;
    }
}
