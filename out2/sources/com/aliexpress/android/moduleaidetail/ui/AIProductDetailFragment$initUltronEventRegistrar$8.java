package com.aliexpress.android.moduleaidetail.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class AIProductDetailFragment$initUltronEventRegistrar$8 extends FunctionReferenceImpl implements kv1.a<kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AIProductDetailFragment$initUltronEventRegistrar$8(Object obj) {
        super(0, obj, AIProductDetailFragment.class, "showFeedbackTipDialog", "showFeedbackTipDialog()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m687invoke();
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m687invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2105152538")) {
            iSurgeon.surgeon$dispatch("-2105152538", new Object[]{this});
        } else {
            AIProductDetailFragment.s3((AIProductDetailFragment) ((CallableReference) this).receiver);
        }
    }
}
