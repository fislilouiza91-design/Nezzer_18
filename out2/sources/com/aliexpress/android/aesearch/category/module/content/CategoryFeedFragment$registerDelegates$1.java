package com.aliexpress.android.aesearch.category.module.content;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CategoryFeedFragment$registerDelegates$1 extends FunctionReferenceImpl implements kv1.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public CategoryFeedFragment$registerDelegates$1(Object obj) {
        super(0, obj, CategoryFeedFragment.class, "resolveSelectedTab", "resolveSelectedTab()Ljava/lang/String;", 0);
    }

    @NotNull
    public final String invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-212927857") ? (String) iSurgeon.surgeon$dispatch("-212927857", new Object[]{this}) : ((CategoryFeedFragment) ((CallableReference) this).receiver).h3();
    }
}
