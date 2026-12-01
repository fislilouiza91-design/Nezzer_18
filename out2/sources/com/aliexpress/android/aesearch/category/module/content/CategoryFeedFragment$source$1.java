package com.aliexpress.android.aesearch.category.module.content;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CategoryFeedFragment$source$1 extends FunctionReferenceImpl implements kv1.a<kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public CategoryFeedFragment$source$1(Object obj) {
        super(0, obj, CategoryFeedFragment.class, "onLoadMore", "onLoadMore()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m322invoke();
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m322invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "82144487")) {
            iSurgeon.surgeon$dispatch("82144487", new Object[]{this});
        } else {
            ((CategoryFeedFragment) ((CallableReference) this).receiver).e3();
        }
    }
}
