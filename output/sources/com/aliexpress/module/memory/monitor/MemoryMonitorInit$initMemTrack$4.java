package com.aliexpress.module.memory.monitor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hs0.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kv1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "<anonymous>", "()V"}, k = 3, mv = {1, 5, 1})
public final class MemoryMonitorInit$initMemTrack$4 extends Lambda implements a<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final MemoryMonitorInit$initMemTrack$4 INSTANCE = new MemoryMonitorInit$initMemTrack$4();

    public MemoryMonitorInit$initMemTrack$4() {
        super(0);
    }

    @Override // kv1.a
    public /* bridge */ /* synthetic */ l invoke() {
        invoke2();
        return l.f58020a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-160079379")) {
            iSurgeon.surgeon$dispatch("-160079379", new Object[]{this});
        } else {
            d.f55248a.e();
        }
    }
}
