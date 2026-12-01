package com.aliexpress.android.moduleaidetail.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class AIProductDetailFragment$initUltronEventRegistrar$2 extends FunctionReferenceImpl implements kv1.a<Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AIProductDetailFragment$initUltronEventRegistrar$2(Object obj) {
        super(0, obj, AIProductDetailFragment.class, "openZipCodePreposition", "openZipCodePreposition()Z", 0);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Boolean m684invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-526251479") ? (Boolean) iSurgeon.surgeon$dispatch("-526251479", new Object[]{this}) : Boolean.valueOf(AIProductDetailFragment.r3((AIProductDetailFragment) ((CallableReference) this).receiver));
    }
}
