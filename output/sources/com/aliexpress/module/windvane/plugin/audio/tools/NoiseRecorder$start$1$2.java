package com.aliexpress.module.windvane.plugin.audio.tools;

import com.alibaba.surgeon.bridge.ISurgeon;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "<anonymous>", "()V"}, k = 3, mv = {1, 5, 1})
public final class NoiseRecorder$start$1$2 extends Lambda implements kv1.a<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ a $this_runCatching;

    public NoiseRecorder$start$1$2(a aVar) {
        super(0);
    }

    @Override // kv1.a
    public /* bridge */ /* synthetic */ l invoke() {
        invoke2();
        return l.f58020a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        throw null;
     */
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke2() {
        /*
            r4 = this;
            com.alibaba.surgeon.bridge.ISurgeon r0 = com.aliexpress.module.windvane.plugin.audio.tools.NoiseRecorder$start$1$2.$surgeonFlag
            java.lang.String r1 = "-351608336"
            boolean r2 = com.alibaba.surgeon.instrument.InstrumentAPI.support(r0, r1)
            if (r2 == 0) goto L14
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r4
            r0.surgeon$dispatch(r1, r2)
            return
        L14:
            r0 = 0
            java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L19
            throw r0     // Catch: java.lang.Throwable -> L19
        L19:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.windvane.plugin.audio.tools.NoiseRecorder$start$1$2.invoke2():void");
    }
}
