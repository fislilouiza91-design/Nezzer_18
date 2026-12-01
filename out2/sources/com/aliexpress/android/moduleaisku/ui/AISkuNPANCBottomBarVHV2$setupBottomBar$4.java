package com.aliexpress.android.moduleaisku.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class AISkuNPANCBottomBarVHV2$setupBottomBar$4 extends FunctionReferenceImpl implements kv1.a<kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AISkuNPANCBottomBarVHV2$setupBottomBar$4(Object obj) {
        super(0, obj, AISkuNPANCBottomBarVHV2.class, "showFindSimilarLayer", "showFindSimilarLayer()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m785invoke();
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m785invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1281210205")) {
            iSurgeon.surgeon$dispatch("1281210205", new Object[]{this});
        } else {
            AISkuNPANCBottomBarVHV2.s0((AISkuNPANCBottomBarVHV2) ((CallableReference) this).receiver);
        }
    }
}
