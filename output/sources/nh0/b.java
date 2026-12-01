package nh0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b extends ih0.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f62991a;

    public b(float f12) {
        this.f62991a = f12;
    }

    public final float a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2146796684") ? ((Float) iSurgeon.surgeon$dispatch("2146796684", new Object[]{this})).floatValue() : this.f62991a;
    }
}
