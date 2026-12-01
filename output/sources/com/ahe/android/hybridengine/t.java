package com.ahe.android.hybridengine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f7419a = 0.0f;

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-548859155")) {
            return (String) iSurgeon.surgeon$dispatch("-548859155", new Object[]{this});
        }
        return "\n load=0.0\n parser=0.0\n measure=0.0\n layout=0.0\n flatten=0.0\n render=0.0\n countTime=" + this.f7419a + "\n createViewInfo(createCount 0 reuseCount 0) \n renderViewInfo\n isHitCache=false";
    }
}
