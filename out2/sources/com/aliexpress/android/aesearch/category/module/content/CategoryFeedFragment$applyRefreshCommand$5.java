package com.aliexpress.android.aesearch.category.module.content;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CategoryFeedFragment$applyRefreshCommand$5 extends FunctionReferenceImpl implements kv1.a<kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public CategoryFeedFragment$applyRefreshCommand$5(Object obj) {
        super(0, obj, CategoryFeedFragment.class, "onConfigRefreshFailed", "onConfigRefreshFailed()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m307invoke();
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m307invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-100542342")) {
            iSurgeon.surgeon$dispatch("-100542342", new Object[]{this});
        } else {
            CategoryFeedFragment.O2((CategoryFeedFragment) ((CallableReference) this).receiver);
        }
    }
}
