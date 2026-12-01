package com.aliexpress.anc.core.container.vm;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
public final /* synthetic */ class AbstractANCViewModel$spRepository$1 extends FunctionReferenceImpl implements kv1.a<Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AbstractANCViewModel$spRepository$1(Object obj) {
        super(0, obj, m.class, "enableSnapShot", "enableSnapShot()Z", 0);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Boolean m85invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1767690813") ? (Boolean) iSurgeon.surgeon$dispatch("-1767690813", new Object[]{this}) : Boolean.valueOf(m.P0((m) ((CallableReference) this).receiver));
    }
}
