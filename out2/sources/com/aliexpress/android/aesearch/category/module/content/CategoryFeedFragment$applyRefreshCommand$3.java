package com.aliexpress.android.aesearch.category.module.content;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CategoryFeedFragment$applyRefreshCommand$3 extends FunctionReferenceImpl implements kv1.l<hx.b, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public CategoryFeedFragment$applyRefreshCommand$3(Object obj) {
        super(1, obj, CategoryFeedFragment.class, "onConfigRefreshed", "onConfigRefreshed(Lcom/aliexpress/android/aesearch/category/types/CategoryConfigData;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((hx.b) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull hx.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-305604632")) {
            iSurgeon.surgeon$dispatch("-305604632", new Object[]{this, bVar});
        } else {
            kotlin.jvm.internal.i.f(bVar, "p0");
            CategoryFeedFragment.P2((CategoryFeedFragment) ((CallableReference) this).receiver, bVar);
        }
    }
}
